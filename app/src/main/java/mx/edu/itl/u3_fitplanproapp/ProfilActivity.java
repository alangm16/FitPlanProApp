/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*         ProfilActivity codifica el perfil del usuario y sus configuraciones
:*
:*  Archivo     : ProfilActivity.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Codifica las configuraciones de la app, y muestra información del usuario.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.content.SharedPreferences;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class ProfilActivity extends AppCompatActivity {
    private Switch switchColor;
    private SharedPreferences sharedPreferences;
    private RatingBar ratingBar;

    private RadioButton _rbtn, _rbtn_2, _rbtn_3;

    private RadioButton lastCheckedButton = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        switchColor = findViewById(R.id.switchColor);
        ratingBar = findViewById(R.id.ratingBar);

        _rbtn = findViewById ( R.id.rbtnNotificaciones);
        _rbtn_2 = findViewById ( R.id.rbtnAjustes);
        _rbtn_3 = findViewById ( R.id.rbtnSilenciar);


        // Inicializa las preferencias compartidas
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        // Recupera el estado del Switch desde las preferencias compartidas
        boolean isColorChanged = sharedPreferences.getBoolean("isColorChanged", false);

        // Establece el estado del Switch en función de las preferencias
        switchColor.setChecked(isColorChanged);

        // Configura un listener para el RatingBar
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                // Aquí puedes manejar la calificación que el usuario ha dado.
                // Puedes almacenarla en una base de datos o realizar cualquier otra acción deseada.
            }
        });

        switchColor.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Guarda el estado del Switch en las preferencias compartidas
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isColorChanged", isChecked);
            editor.apply();
        });

        if (isColorChanged) {
            // Cambia el color de fondo en función del estado del Switch
            findViewById(R.id.etiquetaTitulo2).setBackgroundResource(R.color.colorMorado); // Cambia al color deseado

        } else {
            // Restablece el color de fondo predeterminado
            findViewById(R.id.etiquetaTitulo2).setBackgroundResource(R.color.azul); // Cambia al color deseado

        }

        switchColor.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Guarda el estado del Switch en las preferencias compartidas
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("isColorChanged", isChecked);
            editor.apply();

            // Llama a recreate para que se aplique el cambio en el diseño
            recreate();
        });

    }


    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.fabEjercicio3) {
            //
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);

        } else if (v.getId() == R.id.fabInforme3) {
            //
            Intent intent = new Intent(this, ProgressActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.fabPerfil3) {

        } else if (v.getId()==R.id.fabAcercade) {
            Intent intent = new Intent(this, AcercaDe.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btnGuardar){
            String _s = "Ajustes Guardados";
            if ( _rbtn.isChecked() )
                _s = _rbtn.getText().toString();
            else if ( _rbtn_2.isChecked() )
                _s = _rbtn_2.getText().toString();
            else if ( _rbtn_3.isChecked() )
                _s = _rbtn_3.getText().toString();
            Snackbar.make ( v, "Ajustes Guardados ", Snackbar.LENGTH_LONG ).show();
        }
    }
}
