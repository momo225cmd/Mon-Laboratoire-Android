package com.monlaboratoire.android;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView texte = new TextView(this);
        texte.setText("Bienvenue dans Mon Laboratoire Android !");
        texte.setTextSize(22);
        texte.setGravity(Gravity.CENTER);

        setContentView(texte);
    }
}
