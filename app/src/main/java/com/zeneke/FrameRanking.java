package com.zeneke;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/** The saved scores, from the highest to the lowest. */
public class FrameRanking extends AppCompatActivity
{
    private AlertDialog dialogo;

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.frameranking);
        SystemBars.apply(this);
        findViewById(R.id.bresumen).setOnClickListener(v -> startActivity(new Intent(this, ResumenPuntos.class)));
        findViewById(R.id.bcerrar).setOnClickListener(v -> finish());
        findViewById(R.id.breset).setOnClickListener(v -> confirmarBorrado());
        mostrarRanking();
    }

    private void mostrarRanking()
    {
        PuntosAgricolaScore r = PuntosAgricola.obtenerRanking(this);
        ViewGroup lista = findViewById(R.id.ranking);
        lista.removeAllViews();
        for (int i=0;i<r.numScores;i++)
        {
            View fila = getLayoutInflater().inflate(R.layout.fila_ranking, lista, false);
            ((TextView)fila.findViewById(R.id.posicion)).setText(getString(R.string.posicion, i+1));
            ((TextView)fila.findViewById(R.id.nombre)).setText(r.getNombre(i));
            TextView puntos = fila.findViewById(R.id.puntos);
            int total = Integer.parseInt(r.getPuntos(i));
            puntos.setText(Fila.numero(total));
            puntos.setTextColor(ContextCompat.getColor(this, total < 0 ? R.color.negativo : R.color.verde));
            lista.addView(fila);
        }

        // Without scores there is nothing to summarise or to delete
        int conPuntuaciones = r.numScores > 0 ? View.VISIBLE : View.GONE;
        findViewById(R.id.tarjetaRanking).setVisibility(conPuntuaciones);
        findViewById(R.id.bresumen).setVisibility(conPuntuaciones);
        findViewById(R.id.breset).setVisibility(conPuntuaciones);
        findViewById(R.id.vacio).setVisibility(r.numScores > 0 ? View.GONE : View.VISIBLE);
    }

    private void confirmarBorrado()
    {
        dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.borrarRanking)
                .setMessage(R.string.borrarRankingPregunta)
                .setPositiveButton(R.string.borrarRankingConfirmar, (d, boton) -> {
                    PuntosAgricola.ranking = new PuntosAgricolaScore();
                    deleteFile(PuntosAgricola.ARCHIVO_RANKING);
                    mostrarRanking();
                    findViewById(R.id.desplazable).scrollTo(0, 0);
                })
                .setNegativeButton(R.string.cancelar, null)
                .show();
        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(ContextCompat.getColor(this, R.color.negativo));
    }

    @Override
    protected void onDestroy()
    {
        if (dialogo != null)
            dialogo.dismiss();
        super.onDestroy();
    }
}
