package upch.lmejia.verificadorbisiesto

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazamos los elementos de la interfaz
        val btnVerificador = findViewById<Button>(R.id.btnVerificador)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnVerificador.setOnClickListener {

            // Usamos Calendar, que es compatible con todas las versiones de Android
            val calendario = Calendar.getInstance()

            // Extraemos el año actual como un número entero
            val anio = calendario.get(Calendar.YEAR)

            // Vemos si es bisiesto
            val esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)

            // Obtenemos la fecha completa para formatearla
            val fechaActual = calendario.time

            // Formateamos la fecha
            val formatoAntiguo = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale("es", "ES"))
            val fechaFormateada = formatoAntiguo.format(fechaActual)

            // Preparamos el mensaje según el cálculo
            val mensajeBisiesto = if (esBisiesto) {
                "¡Sí! El año $anio es bisiesto."
            } else {
                "No, el año $anio no es bisiesto."
            }

            // Mostramos el resultado en la pantalla
            tvResultado.text = "Fecha actual:\n$fechaFormateada\n\n$mensajeBisiesto"
        }
    }
}