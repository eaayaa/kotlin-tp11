package tp11

fun main() {
    val nombres = listOf(1, 4, 9, 12, 18, 20, 25, 30, 7)

    val estPair = { n: Int -> n % 2 == 0 }
    val estImpair = { n: Int -> n % 2 != 0 }
    val estSuperieurADix = { n: Int -> n > 10 }

    val pairs = nombres.filter(estPair)
    val impairs = nombres.filter(estImpair)
    val superieursADix = nombres.filter(estSuperieurADix)

    println("Liste originale : $nombres")
    println("Nombres pairs : $pairs")
    println("Nombres impairs : $impairs")
    println("Nombres supérieurs à 10 : $superieursADix")
}