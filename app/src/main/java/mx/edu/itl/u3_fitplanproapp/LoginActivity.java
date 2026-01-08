/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*                 LoginActivity para ingresar a la aplicación
:*
:*  Archivo     : LoginActivty.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Clase usada para ingresar y registrarse a la app.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView edtUsu, edtCargado;
    private EditText edtCon;
    Handler handler = new Handler();
    int progreso = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        progressBar = findViewById(R.id.progressBar);
        edtUsu = findViewById(R.id.edtUsuario);
        edtCon = findViewById(R.id.edtContrasena);
        edtCargado = findViewById(R.id.edtProgreso);
    }

    public void btnAceptarClick(View v){
        String usuario = edtUsu.getText().toString();
        String contrasena = edtCon.getText().toString();

        if(usuario.equals("alangm16")) {
            if (contrasena.equals("16092002")) {
                //Iniciamos el hilo con la accion del progress bar
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        while (progreso < 100) {
                            progreso = progreso + 2;
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBar.setProgress(progreso);
                                    if (progreso == 100) {
                                        Toast.makeText(LoginActivity.this, "Inicio de sesion correcta", Toast.LENGTH_LONG).show();
                                        // Iniciar la actividad MainActivity aquí
                                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                        startActivity(intent);
                                    }
                                    edtCargado.setText(progreso + " / " + progressBar.getMax());
                                }
                            });

                            try {
                                //Duerme el hilo por 200 milisegundos
                                Thread.sleep(200);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }

                    }
                }).start();
            }else{
                Toast.makeText(LoginActivity.this, "Credenciales Incorrectas", Toast.LENGTH_LONG).show();
            }
        }else{
            Toast.makeText(LoginActivity.this, "Credenciales Incorrectas", Toast.LENGTH_LONG).show();
        }
    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.btnRegistrarse) {
            //
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);

        }
    }
}
