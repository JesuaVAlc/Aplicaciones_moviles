package com.example.menus

import android.graphics.Color
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var textoCambio: TextView
    private lateinit var imagenPochita: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        textoCambio = findViewById(R.id.txt_cambio)
        val btnCambiar: Button = findViewById(R.id.btn_cambiar)
        imagenPochita = findViewById(R.id.img_pochita)

        setSupportActionBar(toolbar)

        // Menu popup
        btnCambiar.setOnClickListener { vista -> mostrarPopupColor(vista) }

        // Mostrar menu contextual
        registerForContextMenu(imagenPochita)
    }

    // funcion para cambiar el color del texto
    private fun mostrarPopupColor(vista: View) {
        val popup = PopupMenu(this, vista)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.li_rojo -> {
                    cambiarColorTexto(Color.RED, "Rojo")
                    true
                }
                R.id.li_verde -> {
                    cambiarColorTexto(Color.GREEN, "Verde")
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun cambiarColorTexto(color: Int, nombreColor: String) {
        textoCambio.setTextColor(color)
        mostrarMensaje("Color: $nombreColor")
    }

    // opciones del menu contextual
    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        if (v?.id == R.id.img_pochita) {
            menuInflater.inflate(R.menu.context_menu, menu)
        }
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.li_girar -> {
                girarImagen()
                true
            }
            R.id.li_agrandar -> {
                agrandarImagen()
                true
            }
            R.id.li_achicar -> {
                achicarImagen()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }

    // funcion para girar la imagen
    private fun girarImagen() {
        imagenPochita.rotation = (imagenPochita.rotation + 45f) % 360f
        mostrarMensaje("Girando imagen")
    }
    // funcion para agrandar la imagen
    private fun agrandarImagen() {
        val nuevaEscala = (imagenPochita.scaleX + 0.2f).coerceAtMost(2.0f)
        imagenPochita.scaleX = nuevaEscala
        imagenPochita.scaleY = nuevaEscala
        mostrarMensaje("Agrando imagen")
    }
    // funcion para achicar la imagen
    private fun achicarImagen() {
        val nuevaEscala = (imagenPochita.scaleX - 0.2f).coerceAtLeast(0.4f)
        imagenPochita.scaleX = nuevaEscala
        imagenPochita.scaleY = nuevaEscala
        mostrarMensaje("Achicando imagen")
    }

    // funcion para mostrar el toolbar
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.li_perfil -> mostrarMensaje("Perfil")
            R.id.li_cita -> mostrarMensaje("Agendar Cita")
            R.id.li_salir -> mostrarMensaje("Salir")
            R.id.li_alerta -> mostrarMensaje("Alerta")
            R.id.li_acerca -> mostrarMensaje("Acerca de")
        }
        return super.onOptionsItemSelected(item)
    }

    private fun mostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}