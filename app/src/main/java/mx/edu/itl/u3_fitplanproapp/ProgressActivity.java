/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*                 ProgressActivity muestra el progreso del usuario
:*
:*  Archivo     : AcercaDe.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Aquí se ejecuta la manera de mostrar la información del usuario y app.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;



import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ProgressActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        // Inicializa las preferencias compartidas
        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // Recupera el estado del Switch desde las preferencias compartidas
        boolean isColorChanged = sharedPreferences.getBoolean("isColorChanged", false);

        if (isColorChanged) {
            // Cambia el color de fondo en función del estado del Switch
            findViewById(R.id.etiquetaTitulo3).setBackgroundResource(R.color.colorMorado); // Cambia al color deseado
        } else {
            // Restablece el color de fondo predeterminado
            findViewById(R.id.etiquetaTitulo3).setBackgroundResource(R.color.azul); // Cambia al color deseado
        }

        BarChartView barChartView = findViewById(R.id.barChart);
        int[] data = {10, 20, 15, 30, 25};
        int maxDataValue = 30;
        barChartView.setData(data, maxDataValue);


    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.fabEjercicio2) {
            //
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);

        } else if (v.getId() == R.id.fabInforme2) {

        } else if (v.getId() == R.id.fabPerfil2) {
            //
            Intent intent = new Intent(this, ProfilActivity.class);
            startActivity(intent);
        }
    }
}
