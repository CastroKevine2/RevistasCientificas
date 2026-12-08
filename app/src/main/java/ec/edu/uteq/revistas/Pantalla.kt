package ec.edu.uteq.revistas

import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView

/**
 * Preparador común de listas: activity_lista.xml con encabezado, estado,
 * RecyclerView y cajón lateral (NavigationView).
 */
fun AppCompatActivity.configurarLista(
    titulo: String, adaptador: RecyclerView.Adapter<*>, recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo
    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    // Insets: el contenido queda por debajo de las barras del sistema
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
    configurarCajon()
}

/** Opciones del NavigationView, iguales en las tres pantallas. */
private fun AppCompatActivity.configurarCajon() {
    val cajon = findViewById<DrawerLayout>(R.id.drawer)
    val nav = findViewById<NavigationView>(R.id.nav)

    findViewById<View>(R.id.boton_menu).setOnClickListener {
        cajon.openDrawer(GravityCompat.START)
    }

    nav.setNavigationItemSelectedListener { item ->
        cajon.closeDrawer(GravityCompat.START)
        when (item.itemId) {
            R.id.nav_revistas -> {
                if (this !is RevistasActivity) {
                    startActivity(Intent(this, RevistasActivity::class.java))
                    finish()
                }
            }

            R.id.nav_sitio -> runCatching {
                startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse("https://revistas.uteq.edu.ec/"))
                )
            }

            R.id.nav_acerca -> AlertDialog.Builder(this)
                .setTitle(R.string.acerca_titulo)
                .setMessage(R.string.acerca_mensaje)
                .setPositiveButton("Cerrar", null)
                .show()
        }
        true
    }
}
