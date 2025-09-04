package zoologico

abstract class Animal{
    abstract var especie : String
}

interface AccionAnimal{
    fun alimentar()
}

class Leon: Animal(),AccionAnimal{
    override var especie: String ="León"
    override fun alimentar() {
        println("$especie: come carne")
    }
}
class Loro: Animal(),AccionAnimal{
    override var especie: String ="Loro"
    override fun alimentar() {
        println("$especie: come frutas y semillas")
    }
}