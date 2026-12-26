package com.zeneke;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

/** A scoring category: its name and its points. */
class Fila {

	final View vista;
	final String nombre;
	private final TextView texto;

	Fila(ViewGroup tarjeta, int layout, int idNombre) {
		Context context = tarjeta.getContext();
		vista = LayoutInflater.from(context).inflate(layout, tarjeta, false);
		// The rows repeat their ids, so the activity saves their values
		vista.setSaveFromParentEnabled(false);
		tarjeta.addView(vista);
		nombre = context.getString(idNombre);
		texto = vista.findViewById(R.id.nombre);
		texto.setText(nombre);
	}

	void mostrarPuntos(int puntos) {
		mostrarPuntos(texto, nombre, puntos);
	}

	/** For the rows of R.layout.fila_contador. */
	Contador contador(int min, int max, Runnable alCambiar) {
		vista.findViewById(R.id.menos).setContentDescription(nombre + " \u2212");
		vista.findViewById(R.id.mas).setContentDescription(nombre + " +");
		return new Contador(vista, R.id.menos, R.id.numero, R.id.mas, min, max, alCambiar);
	}

	/** A number with a real minus sign, as wide as the plus. */
	static String numero(int valor) {
		return (valor < 0 ? "\u2212" : "") + Math.abs(valor);
	}

	/** Shows the name and its points in one text, so a large font wraps between them. */
	static void mostrarPuntos(TextView texto, String nombre, int puntos) {
		String signo = puntos > 0 ? "+" : "";
		int color = ContextCompat.getColor(texto.getContext(), puntos < 0 ? R.color.negativo : R.color.verde);
		SpannableStringBuilder todo = new SpannableStringBuilder(nombre).append("  ");
		int inicio = todo.length();
		todo.append(signo).append(numero(puntos));
		todo.setSpan(new ForegroundColorSpan(color), inicio, todo.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
		todo.setSpan(new StyleSpan(Typeface.BOLD), inicio, todo.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
		texto.setText(todo);
	}
}
