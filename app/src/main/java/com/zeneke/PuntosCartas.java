package com.zeneke;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Points of the cards. Leaving without accepting keeps the previous ones. */
public class PuntosCartas extends AppCompatActivity
{
    private CheckBox hogar;
    private CheckBox cocina;
    private CheckBox pozo;
    private CheckBox hornoPiedra;
    private CheckBox hornoAdobe;
    private CheckBox ebanisteria;
    private CheckBox alfareria;
    private CheckBox cesteria;
    private SeekBar maderas;
    private SeekBar adobes;
    private SeekBar juncos;
    private Fila filaExtra;
    private Contador extra;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.puntoscartas);
        SystemBars.apply(this);

        // The check boxes and the sliders restore themselves when the screen is recreated
        hogar = casilla(R.id.checkBoxHogar, "hogar");
        cocina = casilla(R.id.checkBoxCocina, "cocina");
        pozo = casilla(R.id.checkBoxPozo, "pozo");
        hornoPiedra = casilla(R.id.checkBoxHornoPiedra, "hornoPiedra");
        hornoAdobe = casilla(R.id.checkBoxHornoAdobe, "hornoAdobe");
        ebanisteria = casilla(R.id.checkBoxEbanisteria, "ebanisteria");
        alfareria = casilla(R.id.checkBoxAlfareria, "alfareria");
        cesteria = casilla(R.id.checkBoxCesteria, "cesteria");
        maderas = barra(R.id.seekBarMadera, "maderas");
        adobes = barra(R.id.seekBarAdobe, "adobes");
        juncos = barra(R.id.seekBarJunco, "juncos");

        // Occupations and minor improvements, can be negative
        filaExtra = new Fila(findViewById(R.id.tarjetaExtra), R.layout.fila_contador, R.string.extra);
        extra = filaExtra.contador(-99, 99, this::actualizarPuntos);
        extra.poner(savedInstanceState != null ? savedInstanceState.getInt("extra") : getIntent().getIntExtra("extra", 0));

        findViewById(R.id.bcancelar).setOnClickListener(v -> finish());
        findViewById(R.id.botonCartas).setOnClickListener(v -> aceptar());
    }

    private CheckBox casilla(int id, String clave)
    {
        CheckBox casilla = findViewById(id);
        casilla.setChecked(getIntent().getBooleanExtra(clave, false));
        casilla.setOnCheckedChangeListener((c, marcada) -> actualizarPuntos());
        return casilla;
    }

    private SeekBar barra(int id, String clave)
    {
        SeekBar barra = findViewById(id);
        String valor = getIntent().getStringExtra(clave);
        barra.setProgress(valor == null ? 0 : Integer.parseInt(valor));
        barra.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener()
        {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progreso, boolean fromUser)
            {
                actualizarPuntos();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        return barra;
    }

    private int mostrar(CheckBox casilla, int nombre, int puntos)
    {
        int ganados = casilla.isChecked() ? puntos : 0;
        Fila.mostrarPuntos(casilla, getString(nombre), ganados);
        return ganados;
    }

    /** A workshop: 2 points, and up to 3 more for the materials left. */
    private int mostrarTaller(CheckBox casilla, int nombre, SeekBar barra, int texto, int material, int para1, int para2, int para3)
    {
        int cantidad = barra.getProgress();
        // The last step of the slider also stands for any larger amount
        String numero = cantidad + (cantidad == barra.getMax() ? "+" : "");
        ((TextView)findViewById(texto)).setText(getString(R.string.cantidad, getString(material), numero));
        int bonus = cantidad >= para3 ? 3 : cantidad >= para2 ? 2 : cantidad >= para1 ? 1 : 0;
        return mostrar(casilla, nombre, 2+bonus);
    }

    private int actualizarPuntos()
    {
        // The views report their changes while the screen is still being built
        if (extra == null)
            return 0;
        int puntos = mostrar(hogar, R.string.hogar, 1)
                +mostrar(cocina, R.string.cocina, 1)
                +mostrar(pozo, R.string.pozo, 4)
                +mostrar(hornoAdobe, R.string.hornoAdobe, 2)
                +mostrar(hornoPiedra, R.string.hornoPiedra, 3)
                +mostrarTaller(ebanisteria, R.string.ebanisteria, maderas, R.id.TxtPuntosMadera, R.string.madera, 3, 5, 7)
                +mostrarTaller(alfareria, R.string.alfareria, adobes, R.id.TxtPuntosAdobe, R.string.adobe, 3, 5, 7)
                +mostrarTaller(cesteria, R.string.cesteria, juncos, R.id.TxtPuntosJunco, R.string.juncos, 2, 4, 5)
                +extra.valor();
        filaExtra.mostrarPuntos(extra.valor());
        ((TextView)findViewById(R.id.tcartas)).setText(Fila.numero(puntos));
        return puntos;
    }

    private void aceptar()
    {
        Intent intent = new Intent();
        intent.putExtra("puntos", Integer.toString(actualizarPuntos()));
        intent.putExtra("hogar", hogar.isChecked());
        intent.putExtra("cocina", cocina.isChecked());
        intent.putExtra("pozo", pozo.isChecked());
        intent.putExtra("hornoPiedra", hornoPiedra.isChecked());
        intent.putExtra("hornoAdobe", hornoAdobe.isChecked());
        intent.putExtra("ebanisteria", ebanisteria.isChecked());
        intent.putExtra("alfareria", alfareria.isChecked());
        intent.putExtra("cesteria", cesteria.isChecked());
        intent.putExtra("maderas", Integer.toString(maderas.getProgress()));
        intent.putExtra("adobes", Integer.toString(adobes.getProgress()));
        intent.putExtra("juncos", Integer.toString(juncos.getProgress()));
        intent.putExtra("extra", extra.valor());
        setResult(RESULT_OK, intent);
        finish();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState)
    {
        super.onSaveInstanceState(outState);
        outState.putInt("extra", extra.valor());
    }
}
