package com.zeneke;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/** The points of the best scores in each category, side by side. */
public class ResumenPuntos extends AppCompatActivity
{
    private static final int MAX_JUGADORES = 5;

    // In the same order as puntos()
    private static final int[] CATEGORIAS = {
            R.string.resumen_campos, R.string.resumen_pastos, R.string.resumen_cereales, R.string.resumen_hortalizas,
            R.string.resumen_ovejas, R.string.resumen_jabalis, R.string.resumen_vacas, R.string.resumen_libres,
            R.string.resumen_establos, R.string.resumen_habitaciones, R.string.resumen_personas, R.string.resumen_cartas,
            R.string.resumen_mendigos, R.string.resumen_puntos};

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.resumenpuntos);
        SystemBars.apply(this);
        findViewById(R.id.bcerrar).setOnClickListener(v -> finish());

        ViewGroup categorias = findViewById(R.id.categorias);
        // Same height as the names of the players
        celda(categorias, R.layout.nombre_resumen, "").getLayoutParams().width = ViewGroup.LayoutParams.WRAP_CONTENT;
        for (int categoria : CATEGORIAS)
        {
            TextView celda = celda(categorias, R.layout.celda_resumen, getString(categoria));
            // Keeps the longest name clear of the first player
            celda.setPadding(0, celda.getPaddingTop(), Math.round(4*getResources().getDisplayMetrics().density), celda.getPaddingBottom());
            resaltarTotal(celda, categoria);
        }

        PuntosAgricolaScore r = PuntosAgricola.obtenerRanking(this);
        ViewGroup jugadores = findViewById(R.id.jugadores);
        for (int i=0;i<Math.min(r.numScores, MAX_JUGADORES);i++)
        {
            ViewGroup columna = (ViewGroup)getLayoutInflater().inflate(R.layout.columna_resumen, jugadores, false);
            jugadores.addView(columna);
            String nombre = r.getNombre(i);
            TextView cabecera = celda(columna, R.layout.nombre_resumen, nombre);
            // Room for a short name at any font size. Five of them fit on a 360dp screen
            columna.setMinimumWidth(cabecera.getPaddingLeft()+cabecera.getPaddingRight()
                    +(int)Math.ceil(cabecera.getPaint().measureText("Bruno")));
            CharSequence[] puntos = puntos(r, i);
            for (int c=0;c<CATEGORIAS.length;c++)
            {
                int valor = Integer.parseInt(puntos[c].toString());
                TextView celda = celda(columna, R.layout.celda_resumen, Fila.numero(valor));
                celda.setContentDescription(nombre+", "+getString(CATEGORIAS[c])+": "+Fila.numero(valor));
                resaltarTotal(celda, CATEGORIAS[c]);
                if (valor < 0)
                    celda.setTextColor(ContextCompat.getColor(this, R.color.negativo));
            }
        }
    }

    private TextView celda(ViewGroup columna, int layout, String texto)
    {
        TextView celda = (TextView)getLayoutInflater().inflate(layout, columna, false);
        celda.setText(texto);
        columna.addView(celda);
        return celda;
    }

    private void resaltarTotal(TextView celda, int categoria)
    {
        if (categoria != R.string.resumen_puntos)
            return;
        celda.setTypeface(celda.getTypeface(), Typeface.BOLD);
        celda.setTextColor(ContextCompat.getColor(this, R.color.verde));
    }

    private static CharSequence[] puntos(PuntosAgricolaScore r, int i)
    {
        return new CharSequence[]{
                r.getCampos(i), r.getPastos(i), r.getCereales(i), r.getHortalizas(i),
                r.getOvejas(i), r.getJabalis(i), r.getVacas(i), r.getLibres(i),
                r.getEstablos(i), r.getHabitaciones(i), r.getPersonas(i), r.getCartas(i),
                r.getMendigos(i), r.getPuntos(i)};
    }
}
