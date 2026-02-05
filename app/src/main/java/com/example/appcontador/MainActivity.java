package com.example.appcontador;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView txtC;
    // Nota: btnI, btnD, btnR no son estrictamente necesarios aquí
    // porque usas el atributo onClick en el XML, pero los dejo para respetar tu estructura.
    private Button btnI, btnD, btnR;

    private int contador = 0;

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

        // Relacionar los componentes entre la vista y la lógica
        txtC = findViewById(R.id.lblCampo);
        btnI = findViewById(R.id.BtnIncrementar);
        btnD = findViewById(R.id.BtnDecrementar);
        btnR = findViewById(R.id.BtnReset);
    }

    /**
     * Método para incrementar el contador
     */
    public void incrementarContador(View vista){
        contador++;
        mostrarContador();
    }

    /**
     * Método para decrementar el contador
     */
    public void decrementarContador(View vista){
        contador--;
        mostrarContador();
    }

    /**
     * Método para reiniciar el contador
     */
    public void ReiniciarContador(View vista){
        contador = 0;
        mostrarContador();
    }

    private void mostrarContador() {

        txtC.setText(String.valueOf(contador));

        // Bloquear botones
        btnI.setEnabled(contador < 10);
        btnD.setEnabled(contador > -10);

        // Color del texto
        if (contador == 10 || contador == -10) {
            txtC.setTextColor(Color.RED);
        } else {
            txtC.setTextColor(Color.BLACK);
        }
    }
}