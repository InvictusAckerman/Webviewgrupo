package com.example.variedades;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView  mensaje;
    Button bcambiar, suma, mul, div;
    EditText n1, n2;
    int indice =1 ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mensaje = (TextView) findViewById(R.id.txvmensaje);
        bcambiar = (Button) findViewById(R.id.btnmensaje);
        suma= (Button) findViewById(R.id.btnsuma);
        mul= (Button) findViewById(R.id.btnmultiplicar);
        div= (Button) findViewById(R.id.btndividir);
        n1= (EditText) findViewById(R.id.txt1);
        n2= (EditText) findViewById(R.id.txt2);
        mensaje.setVisibility(TextView.INVISIBLE);
        bcambiar.setVisibility(TextView.INVISIBLE);
        String copia = mensaje.getText().toString();

        bcambiar.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                mensaje.setText(copia + " " + indice);
                indice++;
            }
        });

        suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double suma = Double.parseDouble(n1.getText().toString())+
                              Double.parseDouble(n2.getText().toString());
                Toast.makeText(getApplicationContext(),"La suma es " + suma, Toast.LENGTH_LONG).show();
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double mul = Double.parseDouble(n1.getText().toString())*
                        Double.parseDouble(n2.getText().toString());
                Toast.makeText(getApplicationContext(),"La multiplicacion es " + mul, Toast.LENGTH_LONG).show();
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double div = Double.parseDouble(n1.getText().toString())/
                        Double.parseDouble(n2.getText().toString());
                Toast.makeText(getApplicationContext(),"La division es " + div, Toast.LENGTH_LONG).show();
            }
        });

    }
}