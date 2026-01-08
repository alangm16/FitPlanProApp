/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*                 MainActivity es la pantalla principal de la app
:*
:*  Archivo     : MainActivity.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Aquí se muestra la pantalla con las rutinas de ejercicio.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializa las preferencias compartidas
        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // Recupera el estado del Switch desde las preferencias compartidas
        boolean isColorChanged = sharedPreferences.getBoolean("isColorChanged", false);

        if (isColorChanged) {
            // Cambia el color de fondo en función del estado del Switch
            findViewById(R.id.etiquetaTitulo).setBackgroundResource(R.color.colorMorado); // Cambia al color deseado
        } else {
            // Restablece el color de fondo predeterminado
            findViewById(R.id.etiquetaTitulo).setBackgroundResource(R.color.azul); // Cambia al color deseado
        }
    }


    public void btnAccionClick(View v) {
        if (v.getId() == R.id.fabEjercicio) {
            // Terminar la app

        } else if (v.getId() == R.id.fabInforme) {
            // Cambiar el activity de la bandera 2
            Intent intent = new Intent(this, ProgressActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.fabPerfil) {
            // Cambiar el activity de la bandera 2
            Intent intent = new Intent(this, ProfilActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btnSuperior) {
            Toast.makeText(this,"Iniciando Rutina de Tren Superior",Toast.LENGTH_SHORT).show();
        } else if (v.getId() == R.id.btnInferior) {
            Toast.makeText(this,"Iniciando Rutina de Tren Inferior",Toast.LENGTH_SHORT).show();
        }
    }
}
