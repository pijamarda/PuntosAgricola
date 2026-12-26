package com.zeneke;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

public class FrameRanking extends AppCompatActivity {
   
//probando github
/** Called when the activity is first created. */
	public static final int ANCHO=20;
   @Override
   public void onCreate(Bundle savedInstanceState) {
       super.onCreate(savedInstanceState);
       setContentView(R.layout.frameranking);
       SystemBars.apply(this);
       LinearLayout layout = (LinearLayout) findViewById(R.id.ranking);
       TextView t = new TextView(this);
       t.setText(R.string.tituloRanking);
       t.setBackgroundColor(Color.rgb(76, 175, 80)); // Green header
       t.setTextColor(Color.WHITE);
       t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
       t.setPadding(16, 16, 16, 16);
       layout.addView(t);
       PuntosAgricolaScore r = PuntosAgricola.obtenerRanking(this);

       for (int i=0;i<r.numScores;i++)
       {
    	   LinearLayout ll = new LinearLayout(this);
    	   ll.setOrientation(LinearLayout.HORIZONTAL);
    	   ll.setPadding(16, 12, 16, 12);

    	   // Alternate row colors for better readability
    	   if (i % 2 == 0) {
    	       ll.setBackgroundColor(Color.rgb(45, 45, 45)); // Dark gray
    	   } else {
    	       ll.setBackgroundColor(Color.rgb(33, 33, 33)); // Darker gray
    	   }

    	   // Rank number
    	   TextView tRank = new TextView(this);
    	   tRank.setWidth(80);
    	   tRank.setTextColor(Color.rgb(255, 193, 7)); // Amber/Gold
    	   tRank.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
    	   tRank.setText((i + 1) + ".");

    	   // Player name
    	   TextView t1 = new TextView(this);
    	   t1.setWidth(400);
    	   t1.setTextColor(Color.rgb(224, 224, 224)); // Light gray
    	   t1.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
    	   t1.setText(r.getNombre(i));

    	   // Spacer
    	   TextView t2 = new TextView(this);
    	   t2.setWidth(15);
    	   t2.setText("");

    	   // Points
    	   TextView t3 = new TextView(this);
    	   t3.setWidth(150);
    	   t3.setTextColor(Color.rgb(76, 175, 80)); // Green
    	   t3.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
    	   t3.setText(r.getPuntos(i));

    	   ll.addView(tRank);
    	   ll.addView(t1);
    	   ll.addView(t2);
    	   ll.addView(t3);
           layout.addView(ll);
       }
       Button b = new Button(this);
       b.setText(R.string.salir);
       b.setOnClickListener(new OnClickListener() {
	    	@Override
	    	public void onClick(View arg0)
	    	{
	    		finish();	    		
	    	}
	    });
       
       Button bresumen = new Button(this);
       bresumen.setText(R.string.resumen_puntos_texto);
       bresumen.setOnClickListener(new OnClickListener() {
	    	@Override
	    	public void onClick(View arg0)
	    	{
	    		Intent intent = new Intent(FrameRanking.this, ResumenPuntos.class);
	    		startActivity(intent);
	    	}
	    });

       Button breset = new Button(this);
       breset.setText("RESET");
       breset.setBackgroundColor(Color.rgb(244, 67, 54)); // Red background
       breset.setTextColor(Color.WHITE);
       breset.setOnClickListener(new OnClickListener() {
	    	@Override
	    	public void onClick(View arg0)
	    	{
	    		// Show confirmation dialog
	    		AlertDialog.Builder builder = new AlertDialog.Builder(FrameRanking.this);
	    		builder.setTitle("Reset Rankings");
	    		builder.setMessage("Are you sure you want to delete ALL saved scores? This cannot be undone.");

	    		builder.setPositiveButton("Yes, Delete All", new DialogInterface.OnClickListener() {
	    			@Override
	    			public void onClick(DialogInterface dialog, int which) {
	    				// Clear the ranking data
	    				PuntosAgricola.ranking = new PuntosAgricolaScore();

	    				// Delete the file
	    				deleteFile(PuntosAgricola.ARCHIVO_RANKING);

	    				// Restart the activity to show empty list
	    				finish();
	    				startActivity(getIntent());
	    			}
	    		});

	    		builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
	    			@Override
	    			public void onClick(DialogInterface dialog, int which) {
	    				dialog.dismiss();
	    			}
	    		});

	    		builder.show();
	    	}
	    });

       layout.addView(bresumen);
       layout.addView(breset);
       layout.addView(b);
       
       
       
   }
}
