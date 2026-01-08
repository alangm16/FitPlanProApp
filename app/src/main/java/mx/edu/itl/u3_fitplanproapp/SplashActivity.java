/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*          SplashActivity muestra la pantalla de carga al entrar a la app
:*
:*  Archivo     : SplashActivity.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Codifica el SplashActivity que nos muestra un video al entrar a la app.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);


        VideoView videoView = findViewById(R.id.videoView);

        // Establecer la ruta del video desde la carpeta "res/raw"
        String path = "android.resource://" + getPackageName() + "/" + R.raw.video_splash;

        // Configurar la URI del video y empezar a reproducirlo
        videoView.setVideoURI(Uri.parse(path));

        // Configurar un MediaController para controlar el video (opcional)
        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        // Añadir una propiedad para redimensionar el video para que ocupe todo el tamaño del VideoView
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mp) {
                mp.setVideoScalingMode(MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT);
            }
        });

        // Iniciar la reproducción del video
        videoView.start();

        // Definir un retraso de 3 segundos (3000 milisegundos) para la transición a la siguiente actividad
        new Handler().postDelayed(() -> {
            // Iniciar la siguiente actividad (reemplaza "MainActivity.class" con el nombre de tu actividad principal)
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);

            // Finalizar la actividad actual
            finish();
        }, 5000); // 5000 milisegundos (5 segundos)
    }
}
