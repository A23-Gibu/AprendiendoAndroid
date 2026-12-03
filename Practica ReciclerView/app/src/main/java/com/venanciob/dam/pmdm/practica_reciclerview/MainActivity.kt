package com.venanciob.dam.pmdm.practica_reciclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.venanciob.dam.pmdm.practica_reciclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adaptador: PeliculaAdapter
    private var contadorNuevas = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarRecyclerView()
        configurarBotonAnadir()
    }

    private fun configurarRecyclerView() {
        val listaInicial = generarPeliculasDePrueba()

        adaptador = PeliculaAdapter(
            peliculas = listaInicial,
            onPeliculaClick = { posicion ->
                adaptador.alternarVista(posicion)
            },
            onPeliculaLongClick = { posicion ->
                borrarConDeshacer(posicion)
            }
        )

        with(binding.rvPeliculas) {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = adaptador
            setHasFixedSize(true)
        }
    }

    private fun borrarConDeshacer(posicion: Int) {
        val peliculaBorrada = adaptador.eliminar(posicion)
        Snackbar.make(binding.root, "Eliminada: ${peliculaBorrada.titulo}", Snackbar.LENGTH_LONG)
            .setAction("Deshacer") {
                adaptador.insertar(posicion, peliculaBorrada)
            }
            .show()
    }

    private fun configurarBotonAnadir() {
        binding.fabAnadir.setOnClickListener {
            val nueva = Pelicula(
                titulo = "Película Estreno #$contadorNuevas",
                director = "Director Invitado",
                anio = 2026
            )
            contadorNuevas++
            adaptador.anadir(nueva)
            binding.rvPeliculas.scrollToPosition(0)
        }
    }

    private fun generarPeliculasDePrueba(): MutableList<Pelicula> {
        return (1..25).map { numero ->
            Pelicula(
                titulo = "Película Clásica #$numero",
                director = "Cineasta $numero",
                anio = 1995 + numero,
                vista = (numero % 4 == 0)
            )
        }.toMutableList()
    }
}