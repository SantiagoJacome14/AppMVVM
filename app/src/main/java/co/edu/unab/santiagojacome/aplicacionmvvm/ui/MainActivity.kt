package co.edu.unab.santiagojacome.aplicacionmvvm

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.SimpleAdapter
import co.edu.unab.santiagojacome.aplicacionmvvm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val listaNotas = mutableListOf<Map<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = SimpleAdapter(
            this,
            listaNotas,
            R.layout.item_nota,
            arrayOf("titulo", "descripcion"),
            intArrayOf(R.id.tvTitulo, R.id.tvDescripcion)
        )

        binding.listNotas.adapter = adapter

        binding.btnAgregar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString()
            val descripcion = binding.etDescripcion.text.toString()

            if (titulo.isNotEmpty()) {
                listaNotas.add(mapOf("titulo" to titulo, "descripcion" to descripcion))
                adapter.notifyDataSetChanged()
                binding.etTitulo.text.clear()
                binding.etDescripcion.text.clear()
            }
        }
    }
}