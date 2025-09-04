package zoologico

import kotlin.math.PI

open class Recinto(open var nombre: String = "Recinto genérico", open var largo: Int = 20, open var ancho: Int = 30, open var alto: Int = 10) {

    open var volumen: Int
        get() = largo * ancho * alto
        set(valor) {
            alto = valor / (largo * ancho)
        }

    open val forma = "rectangular"

    fun imprimirTamano() {
        println("Recinto: $nombre")
        println("Forma: $forma")
        println("Dimensiones: ${largo}x$ancho x$alto")
        println("Volumen: $volumen m³")
        println()
    }

    constructor(nombre: String, numeroDeAnimales: Int) : this(nombre) {
        val espacioNecesario = numeroDeAnimales * 10  // cada animal necesita 10 m³
        alto = espacioNecesario / (largo * ancho)
    }
}


class RecintoCilindrico(override var nombre: String, var diametro: Int, override var alto: Int) : Recinto(nombre, ancho = diametro, largo = diametro, alto = alto) {

    override var volumen: Int
        get() = ((PI * (ancho / 2.0) * (largo / 2.0) * alto)).toInt()
        set(valor) {
            alto = (valor / (PI * (ancho / 2.0) * (largo / 2.0))).toInt()
        }

    override val forma = "cilíndrico"
}
