package com.venanciob.dam.pmdm.practica_reciclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.venanciob.dam.pmdm.practica_reciclerview.databinding.ItemPeliculaBinding

class PeliculaAdapter(
    private val peliculas: MutableList<Pelicula>,
    private val onPeliculaClick: (Int) -> Unit,
    private val onPeliculaLongClick: (Int) -> Unit
) : RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder>() {

    inner class PeliculaViewHolder(
        private val binding: ItemPeliculaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) onPeliculaClick(pos)
            }

            binding.root.setOnLongClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) onPeliculaLongClick(pos)
                true
            }
        }

        fun bind(pelicula: Pelicula) {
            binding.tvTitulo.text = pelicula.titulo
            binding.tvDirectorAnio.text = "${pelicula.director} · ${pelicula.anio}"

            if (pelicula.vista) {
                binding.ivVista.setImageResource(android.R.drawable.checkbox_on_background)
                binding.tvTitulo.alpha = 0.5f
            } else {
                binding.ivVista.setImageResource(android.R.drawable.checkbox_off_background)
                binding.tvTitulo.alpha = 1.0f
            }
        }
    }

    override fun getItemCount(): Int = peliculas.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeliculaViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemPeliculaBinding.inflate(inflater, parent, false)
        return PeliculaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PeliculaViewHolder, position: Int) {
        holder.bind(peliculas[position])
    }

    fun alternarVista(posicion: Int) {
        peliculas[posicion].vista = !peliculas[posicion].vista
        notifyItemChanged(posicion)
    }

    fun anadir(pelicula: Pelicula) {
        peliculas.add(0, pelicula)
        notifyItemInserted(0)
    }

    fun eliminar(posicion: Int): Pelicula {
        val borrada = peliculas.removeAt(posicion)
        notifyItemRemoved(posicion)
        return borrada
    }

    fun insertar(posicion: Int, pelicula: Pelicula) {
        peliculas.add(posicion, pelicula)
        notifyItemInserted(posicion)
    }
}