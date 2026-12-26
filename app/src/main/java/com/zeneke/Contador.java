package com.zeneke;

import android.app.Activity;
import android.widget.Button;
import android.widget.TextView;

/** A number that is changed with a - and a + button, within limits. */
final class Contador {

	private final Button menos;
	private final Button mas;
	private final TextView texto;
	private final int min;
	private final int max;
	private final Runnable alCambiar;
	private int valor;

	Contador(Activity activity, int idMenos, int idTexto, int idMas, int min, int max, Runnable alCambiar) {
		menos = activity.findViewById(idMenos);
		texto = activity.findViewById(idTexto);
		mas = activity.findViewById(idMas);
		this.min = min;
		this.max = max;
		this.alCambiar = alCambiar;
		menos.setOnClickListener(v -> poner(valor - 1));
		mas.setOnClickListener(v -> poner(valor + 1));
	}

	int valor() {
		return valor;
	}

	void poner(int nuevo) {
		valor = Math.max(min, Math.min(max, nuevo));
		texto.setText(Integer.toString(valor));
		menos.setEnabled(valor > min);
		mas.setEnabled(valor < max);
		alCambiar.run();
	}
}
