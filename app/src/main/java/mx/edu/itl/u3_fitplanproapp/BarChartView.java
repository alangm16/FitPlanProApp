/*------------------------------------------------------------------------------------------
:*                         TECNOLOGICO NACIONAL DE MEXICO
:*                                CAMPUS LA LAGUNA
:*                     INGENIERIA EN SISTEMAS COMPUTACIONALES
:*                             DESARROLLO EN ANDROID "A"
:*
:*                   SEMESTRE: AGO-DIC/2023    HORA: 08-09 HRS
:*
:*                    BarChartView, Clase creada para gráficar
:*
:*  Archivo     : BarChartView.java
:*  Autor       : Alan Yahir Japhet Gómez Mireles     (20130820)
:*  Fecha       : 30/Oct/2023
:*  Compilador  : Android Studio Giraffe | 2022.3.1
:*  Descripción : Esta clase es usada para crear un lienzo que nos ayudará a graficar datos.
:*  Ultima modif:
:*  Fecha       Modificó             Motivo
:*==========================================================================================
:*
:*------------------------------------------------------------------------------------------*/

package mx.edu.itl.u3_fitplanproapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class BarChartView extends View {

    private Paint barPaint;
    private int[] data; // Datos de las barras
    private int maxDataValue;

    public BarChartView(Context context) {
        super(context);
        init();
    }

    public BarChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        barPaint = new Paint();
        barPaint.setColor(0xFF2196F3); // Color de las barras (azul)
    }

    public void setData(int[] data, int maxDataValue) {
        this.data = data;
        this.maxDataValue = maxDataValue;
        invalidate(); // Vuelve a dibujar la vista
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (data != null) {
            int width = getWidth();
            int height = getHeight();
            int barWidth = width / data.length;

            for (int i = 0; i < data.length; i++) {
                float barHeight = (float) data[i] / maxDataValue * height;
                float left = i * barWidth;
                float right = (i + 1) * barWidth;
                float top = height - barHeight;
                float bottom = height;

                canvas.drawRect(left, top, right, bottom, barPaint);
            }
        }
    }
}

