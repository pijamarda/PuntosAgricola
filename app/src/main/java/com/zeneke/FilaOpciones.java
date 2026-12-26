package com.zeneke;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

/** A category where one of a few options is selected. */
final class FilaOpciones extends Fila {

	private final MaterialButtonToggleGroup grupo;
	private int elegida;

	FilaOpciones(ViewGroup tarjeta, int idNombre, String[] opciones, Runnable alCambiar) {
		super(tarjeta, R.layout.fila_opciones, idNombre);
		grupo = vista.findViewById(R.id.opciones);
		LayoutInflater inflater = LayoutInflater.from(tarjeta.getContext());
		for (String opcion : opciones) {
			MaterialButton boton = (MaterialButton) inflater.inflate(R.layout.boton_opcion, grupo, false);
			boton.setId(View.generateViewId());
			boton.setText(opcion);
			boton.setContentDescription(nombre + " " + opcion);
			grupo.addView(boton);
		}
		elegir(0);
		grupo.addOnButtonCheckedListener((g, id, marcada) -> {
			if (marcada) {
				elegida = g.indexOfChild(g.findViewById(id));
				alCambiar.run();
			}
		});
	}

	int elegida() {
		return elegida;
	}

	void elegir(int posicion) {
		elegida = posicion;
		grupo.check(grupo.getChildAt(posicion).getId());
	}
}
