package tp11

fun main() {
    val estPair = fun(nombre: Int): Boolean {
        return nombre % 2 == 0
    }

    val nombresATester = listOf(4, 7, 0, -1, 100)

    println("Test de parité des nombres :")
    for (n in nombresATester) {
        val resultat = estPair(n)
        val parite = if (resultat) "pair" else "impair"
        println("Le nombre $n est $parite.")
    }
}