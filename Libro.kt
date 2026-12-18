package ec.edu.istg.dispositivos

import androidx.annotation.DrawableRes

data class Libro(
    val titulo: String,
    val autor: String,
    @DrawableRes val portada: Int
)

object CatalogoLibros {
    val libros = listOf(
        Libro("Cien años de soledad", "Gabriel García Márquez", R.drawable.ic_libro),
        Libro("Don Quijote de la Mancha", "Miguel de Cervantes", R.drawable.ic_libro),
        Libro("El principito", "Antoine de Saint-Exupéry", R.drawable.ic_libro),
        Libro("1984", "George Orwell", R.drawable.ic_libro),
        Libro("Fahrenheit 451", "Ray Bradbury", R.drawable.ic_libro),
        Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", R.drawable.ic_libro)
    )
}