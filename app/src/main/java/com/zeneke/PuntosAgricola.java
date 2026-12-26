package com.zeneke;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;


public class PuntosAgricola extends AppCompatActivity
{
    public static final String ARCHIVO_RANKING = "ranking";
    public static PuntosAgricolaScore ranking;

    // Points of each option, from the first to the last
    private static final int[] PUNTOS_OPCION = {-1, 1, 2, 3, 4};
    // The farmyard has 15 spaces and starts with 2 rooms
    private static final int MAX_LIBRES = 13;
    private static final int MIN_HABITACIONES = 2;
    private static final int MAX_HABITACIONES = 15;
    private static final int MAX_MENDIGOS = 20;
    private static final int MIN_PERSONAS = 2;

    private FilaOpciones campos;
    private FilaOpciones pastos;
    private FilaOpciones cereales;
    private FilaOpciones hortalizas;
    private FilaOpciones ovejas;
    private FilaOpciones jabalis;
    private FilaOpciones vacas;
    private FilaOpciones establos;
    private FilaOpciones material;
    private FilaOpciones personas;
    // All of the above, in the order in which they are saved
    private FilaOpciones[] filasOpciones;

    private Fila filaLibres;
    private Fila filaHabitaciones;
    private Fila filaMendigos;
    private Contador libres;
    private Contador habitaciones;
    private Contador mendigos;

    // What the cards screen returned: the cards, the materials and their points
    private Bundle cartas = new Bundle();

    private AlertDialog dialogo;
    // The name being typed to save the score, null when that dialog is closed
    private EditText nombreJugador;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        SystemBars.apply(this);
        ranking = leerRanking(this);

        ViewGroup tarjetaCampos = findViewById(R.id.tarjetaCampos);
        campos = new FilaOpciones(tarjetaCampos, R.string.campos, new String[]{"0-1", "2", "3", "4", "5+"}, this::actualizarPuntos);
        pastos = new FilaOpciones(tarjetaCampos, R.string.pastos, new String[]{"0", "1", "2", "3", "4+"}, this::actualizarPuntos);

        ViewGroup tarjetaCosecha = findViewById(R.id.tarjetaCosecha);
        cereales = new FilaOpciones(tarjetaCosecha, R.string.cereales, new String[]{"0", "1-3", "4-5", "6-7", "8+"}, this::actualizarPuntos);
        hortalizas = new FilaOpciones(tarjetaCosecha, R.string.hortalizas, new String[]{"0", "1", "2", "3", "4+"}, this::actualizarPuntos);

        ViewGroup tarjetaAnimales = findViewById(R.id.tarjetaAnimales);
        ovejas = new FilaOpciones(tarjetaAnimales, R.string.ovejas, new String[]{"0", "1-3", "4-5", "6-7", "8+"}, this::actualizarPuntos);
        jabalis = new FilaOpciones(tarjetaAnimales, R.string.jabalis, new String[]{"0", "1-2", "3-4", "5-6", "7+"}, this::actualizarPuntos);
        vacas = new FilaOpciones(tarjetaAnimales, R.string.vacas, new String[]{"0", "1", "2-3", "4-5", "6+"}, this::actualizarPuntos);

        ViewGroup tarjetaGranja = findViewById(R.id.tarjetaGranja);
        filaLibres = new Fila(tarjetaGranja, R.layout.fila_contador, R.string.libres);
        libres = contador(filaLibres, 0, MAX_LIBRES);
        establos = new FilaOpciones(tarjetaGranja, R.string.establos, new String[]{"0", "1", "2", "3", "4"}, this::actualizarPuntos);
        filaHabitaciones = new Fila(tarjetaGranja, R.layout.fila_contador, R.string.habitaciones);
        habitaciones = contador(filaHabitaciones, MIN_HABITACIONES, MAX_HABITACIONES);
        material = new FilaOpciones(tarjetaGranja, R.string.material, getResources().getStringArray(R.array.lista_habitaciones), this::actualizarPuntos);

        ViewGroup tarjetaFamilia = findViewById(R.id.tarjetaFamilia);
        personas = new FilaOpciones(tarjetaFamilia, R.string.personas, new String[]{"2", "3", "4", "5"}, this::actualizarPuntos);
        filaMendigos = new Fila(tarjetaFamilia, R.layout.fila_contador, R.string.mendigos);
        mendigos = contador(filaMendigos, 0, MAX_MENDIGOS);

        filasOpciones = new FilaOpciones[]{campos, pastos, cereales, hortalizas, ovejas, jabalis, vacas, establos, material, personas};
        nuevaPartida();

        findViewById(R.id.branking).setOnClickListener(v -> {
            guardarFichero();
            startActivity(new Intent(this, FrameRanking.class));
        });
        findViewById(R.id.bguardar).setOnClickListener(v -> agregarNombre(""));
        findViewById(R.id.botonCalcularCartas).setOnClickListener(v -> {
            Intent intent = new Intent(this, PuntosCartas.class);
            intent.putExtras(cartas);
            startActivityForResult(intent, 1);
        });
        findViewById(R.id.bnueva).setOnClickListener(v -> confirmarNuevaPartida());
        findViewById(R.id.bcerrar).setOnClickListener(v -> finish());
    }

    private Contador contador(Fila fila, int min, int max)
    {
        fila.vista.findViewById(R.id.menos).setContentDescription(fila.nombre + " \u2212");
        fila.vista.findViewById(R.id.mas).setContentDescription(fila.nombre + " +");
        return new Contador(fila.vista, R.id.menos, R.id.numero, R.id.mas, min, max, this::actualizarPuntos);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK)
            ponerCartas(data.getExtras());
    }

    private void ponerCartas(Bundle nuevas)
    {
        cartas = new Bundle(nuevas);
        actualizarPuntos();
    }

    private void confirmarNuevaPartida()
    {
        dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.nuevaPartida)
                .setMessage(R.string.nuevaPartidaPregunta)
                .setPositiveButton(R.string.nuevaPartida, (d, boton) -> {
                    nuevaPartida();
                    findViewById(R.id.desplazable).scrollTo(0, 0);
                })
                .setNegativeButton(R.string.cancelar, null)
                .show();
    }

    private void nuevaPartida()
    {
        cartas = new Bundle();
        for (FilaOpciones fila : filasOpciones)
            fila.elegir(0);
        libres.poner(0);
        habitaciones.poner(MIN_HABITACIONES);
        mendigos.poner(0);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState)
    {
        super.onSaveInstanceState(outState);
        int[] elegidas = new int[filasOpciones.length];
        for (int i=0;i<elegidas.length;i++)
            elegidas[i] = filasOpciones[i].elegida();
        outState.putIntArray("opciones", elegidas);
        outState.putInt("libres", libres.valor());
        outState.putInt("mendigos", mendigos.valor());
        outState.putInt("habitaciones", habitaciones.valor());
        outState.putBundle("cartas", cartas);
        if (nombreJugador != null)
            outState.putString("nombre", nombreJugador.getText().toString());
    }

    @Override
    protected void onRestoreInstanceState(Bundle state)
    {
        super.onRestoreInstanceState(state);
        int[] elegidas = state.getIntArray("opciones");
        if (elegidas == null || elegidas.length != filasOpciones.length)
            return; // Saved by another version of the app
        for (int i=0;i<elegidas.length;i++)
            filasOpciones[i].elegir(elegidas[i]);
        libres.poner(state.getInt("libres"));
        mendigos.poner(state.getInt("mendigos"));
        habitaciones.poner(state.getInt("habitaciones"));
        ponerCartas(state.getBundle("cartas"));
        String nombre = state.getString("nombre");
        if (nombre != null)
            agregarNombre(nombre);
    }

    @Override
    protected void onDestroy()
    {
        if (dialogo != null)
            dialogo.dismiss();
        super.onDestroy();
    }

    private static int puntosDe(FilaOpciones fila)
    {
        return PUNTOS_OPCION[fila.elegida()];
    }

    private int puntosLibres()
    {
        return -libres.valor();
    }

    private int puntosEstablos()
    {
        return establos.elegida();
    }

    private int puntosHabitaciones()
    {
        // Wood 0, clay 1 and stone 2 points for each room
        return habitaciones.valor()*material.elegida();
    }

    private int puntosPersonas()
    {
        return 3*(MIN_PERSONAS+personas.elegida());
    }

    private int puntosMendigos()
    {
        return -3*mendigos.valor();
    }

    private int puntosCartas()
    {
        return Integer.parseInt(cartas.getString("puntos", "0"));
    }

    private int puntosTotales()
    {
        return puntosDe(campos)+puntosDe(pastos)+puntosDe(cereales)+puntosDe(hortalizas)
                +puntosDe(ovejas)+puntosDe(jabalis)+puntosDe(vacas)
                +puntosLibres()+puntosEstablos()+puntosHabitaciones()
                +puntosPersonas()+puntosMendigos()+puntosCartas();
    }

    private void actualizarPuntos()
    {
        for (FilaOpciones fila : new FilaOpciones[]{campos, pastos, cereales, hortalizas, ovejas, jabalis, vacas})
            fila.mostrarPuntos(puntosDe(fila));
        filaLibres.mostrarPuntos(puntosLibres());
        establos.mostrarPuntos(puntosEstablos());
        filaHabitaciones.mostrarPuntos(puntosHabitaciones());
        personas.mostrarPuntos(puntosPersonas());
        filaMendigos.mostrarPuntos(puntosMendigos());
        Fila.mostrarPuntos(findViewById(R.id.puntosCartas), getString(R.string.resumen_cartas), puntosCartas());
        ((TextView)findViewById(R.id.tpuntos)).setText(Integer.toString(puntosTotales()));
    }

    /** The ranking, read from the file when Android restarts the app on another screen. */
    static PuntosAgricolaScore obtenerRanking(Context context)
    {
    	if (ranking == null)
    		ranking = leerRanking(context);
    	return ranking;
    }

    private static PuntosAgricolaScore leerRanking(Context context)
    {
    	PuntosAgricolaScore ranking = new PuntosAgricolaScore();
    	
    	
		try
		{
			InputStream instream = context.openFileInput(ARCHIVO_RANKING);
			InputStreamReader inputreader = new InputStreamReader(instream);
			BufferedReader buffreader = new BufferedReader(inputreader);
			String linea;

			while ((linea=buffreader.readLine())!=null)
			{
				// Read all score data in order
				String nombre = linea;
				int campos = Integer.parseInt(buffreader.readLine());
				int pastos = Integer.parseInt(buffreader.readLine());
				int cereales = Integer.parseInt(buffreader.readLine());
				int hortalizas = Integer.parseInt(buffreader.readLine());
				int ovejas = Integer.parseInt(buffreader.readLine());
				int jabalis = Integer.parseInt(buffreader.readLine());
				int vacas = Integer.parseInt(buffreader.readLine());
				int libres = Integer.parseInt(buffreader.readLine());
				int establos = Integer.parseInt(buffreader.readLine());
				int habitaciones = Integer.parseInt(buffreader.readLine());
				int personas = Integer.parseInt(buffreader.readLine());
				int cartas = Integer.parseInt(buffreader.readLine());
				int mendigos = Integer.parseInt(buffreader.readLine());
				int puntos = Integer.parseInt(buffreader.readLine());

				ranking.addScore(nombre, campos, pastos, cereales, hortalizas, ovejas, jabalis, vacas,
						libres, establos, habitaciones, personas, cartas, mendigos, puntos);
			}

			instream.close();
		} catch (FileNotFoundException e) {
			// File doesn't exist yet - this is normal for first run
			// No need to print stack trace
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NumberFormatException e) {
			// Corrupted file - reset
			e.printStackTrace();
		}
    	
    	
    	return ranking;
    }
    
    private void agregarNombre(String nombre)
    {
        EditText input = new EditText(this);
        // The file has one line for the name
        input.setSingleLine(true);
        input.setText(nombre);
        input.setSelection(nombre.length());
        nombreJugador = input;
        // Line the field up with the text of the dialog
        FrameLayout marco = new FrameLayout(this);
        int margen = Math.round(20*getResources().getDisplayMetrics().density);
        marco.setPadding(margen, 0, margen, 0);
        marco.addView(input);

        dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.guardarPuntuacion)
                .setMessage(R.string.nombre)
                .setView(marco)
                .setPositiveButton("Ok", (d, boton) -> {
                    ranking.addScore(input.getText().toString(), puntosDe(campos), puntosDe(pastos), puntosDe(cereales),
                            puntosDe(hortalizas), puntosDe(ovejas), puntosDe(jabalis), puntosDe(vacas), puntosLibres(),
                            puntosEstablos(), puntosHabitaciones(), puntosPersonas(), puntosCartas(), puntosMendigos(),
                            puntosTotales());
                    // Save immediately after adding score
                    guardarFichero();
                })
                .setNegativeButton(R.string.cancelar, null)
                .setOnDismissListener(d -> nombreJugador = null)
                .show();
    }

    public void guardarFichero()
    {
		try 
		{
			
			String string = ranking.getCadena();

			FileOutputStream fos = openFileOutput(ARCHIVO_RANKING, Context.MODE_PRIVATE);
			fos.write(string.getBytes());
			fos.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	
    }
    
    

}
