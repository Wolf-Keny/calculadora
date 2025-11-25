package com.ejemplo.calculadora;

//import android.os.Bundle;

//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;

//public class MainActivity extends AppCompatActivity {

   // @Override
   // protected void onCreate(Bundle savedInstanceState) {
      //  super.onCreate(savedInstanceState);
     //   EdgeToEdge.enable(this);
       // setContentView(R.layout.activity_main);
       // ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
        //    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        //    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
         //   return insets;
       // });
   // }
//}


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPantalla;
    private String operador = "";
    private double numero1 = 0;
    private double numero2 = 0;
    private boolean nuevoNumero = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar la pantalla
        etPantalla = findViewById(R.id.etPantalla);
        etPantalla.setText("0");

        // Configurar listeners para los botones numéricos
        configurarBotonesNumericos();

        // Configurar listeners para los botones de operaciones
        configurarBotonesOperaciones();

        // Configurar botones especiales
        configurarBotonesEspeciales();
    }

    private void configurarBotonesNumericos() {
        int[] idsNumeros = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : idsNumeros) {
            Button btn = findViewById(id);
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    agregarNumero(((Button) v).getText().toString());
                }
            });
        }

        // Botón decimal
        Button btnDecimal = findViewById(R.id.btnDecimal);
        btnDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarDecimal();
            }
        });
    }

    private void configurarBotonesOperaciones() {
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSubtract = findViewById(R.id.btnSubtract);
        Button btnMultiply = findViewById(R.id.btnMultiply);
        Button btnDivide = findViewById(R.id.btnDivide);
        Button btnEquals = findViewById(R.id.btnEquals);
        Button btnEquals2 = findViewById(R.id.btnEquals2);

        View.OnClickListener operacionListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String operadorSeleccionado = ((Button) v).getText().toString();
                if (v.getId() == R.id.btnEquals || v.getId() == R.id.btnEquals2) {
                    calcularResultado();
                } else {
                    establecerOperador(operadorSeleccionado);
                }
            }
        };

        btnAdd.setOnClickListener(operacionListener);
        btnSubtract.setOnClickListener(operacionListener);
        btnMultiply.setOnClickListener(operacionListener);
        btnDivide.setOnClickListener(operacionListener);
        btnEquals.setOnClickListener(operacionListener);
        btnEquals2.setOnClickListener(operacionListener);
    }

    private void configurarBotonesEspeciales() {
        // Botón Clear (C)
        Button btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarTodo();
            }
        });

        // Botón Delete (DEL)
        Button btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                borrarUltimo();
            }
        });
    }

    private void agregarNumero(String numero) {
        String textoActual = etPantalla.getText().toString();

        if (nuevoNumero || textoActual.equals("0")) {
            etPantalla.setText(numero);
            nuevoNumero = false;
        } else {
            etPantalla.setText(textoActual + numero);
        }
    }

    private void agregarDecimal() {
        String textoActual = etPantalla.getText().toString();

        if (nuevoNumero) {
            etPantalla.setText("0.");
            nuevoNumero = false;
        } else if (!textoActual.contains(".")) {
            etPantalla.setText(textoActual + ".");
        }
    }

    private void establecerOperador(String op) {
        if (!operador.isEmpty()) {
            calcularResultado();
        }

        numero1 = Double.parseDouble(etPantalla.getText().toString());
        operador = op;
        nuevoNumero = true;
    }

    private void calcularResultado() {
        if (operador.isEmpty()) {
            return;
        }

        try {
            numero2 = Double.parseDouble(etPantalla.getText().toString());
            double resultado = 0;

            switch (operador) {
                case "+":
                    resultado = numero1 + numero2;
                    break;
                case "-":
                    resultado = numero1 - numero2;
                    break;
                case "×":
                    resultado = numero1 * numero2;
                    break;
                case "/":
                    if (numero2 != 0) {
                        resultado = numero1 / numero2;
                    } else {
                        etPantalla.setText("Error");
                        operador = "";
                        nuevoNumero = true;
                        return;
                    }
                    break;
            }

            // Mostrar resultado
            if (resultado == (long) resultado) {
                etPantalla.setText(String.valueOf((long) resultado));
            } else {
                etPantalla.setText(String.valueOf(resultado));
            }

            operador = "";
            nuevoNumero = true;
            numero1 = resultado;

        } catch (NumberFormatException e) {
            etPantalla.setText("Error");
            operador = "";
            nuevoNumero = true;
        }
    }

    private void limpiarTodo() {
        etPantalla.setText("0");
        operador = "";
        numero1 = 0;
        numero2 = 0;
        nuevoNumero = true;
    }

    private void borrarUltimo() {
        String textoActual = etPantalla.getText().toString();

        if (textoActual.length() > 1) {
            etPantalla.setText(textoActual.substring(0, textoActual.length() - 1));
        } else {
            etPantalla.setText("0");
            nuevoNumero = true;
        }
    }
}