package zoologico

fun crearAnimales() {
    val leon = Leon()
    val loro = Loro()

    println("Animales del zoológico:")
    println(leon.especie)
    println(loro.especie)
    println()

    println("Acciones de los animales al alimentar:")
    leon.alimentar()
    loro.alimentar()
    println()
}

fun main() {
    println("=== Recintos del zoológico ===\n")

    val recinto1 = Recinto("Selva", largo = 30, ancho = 40, alto = 15)
    recinto1.imprimirTamano()

    val recinto2 = Recinto("Sabana", numeroDeAnimales = 8)
    recinto2.imprimirTamano()

    val torre = RecintoCilindrico("Cúpula de aves", diametro = 20, alto = 12)
    torre.imprimirTamano()

    println("=== Animales ===\n")
    crearAnimales()
}
