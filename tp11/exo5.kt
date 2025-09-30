package tp11

fun divide(dividende: Int, diviseur: Int): Double? {
    return try {
        if (diviseur == 0) {
            throw ArithmeticException("Tentative de division par zéro !")
        }
        dividende.toDouble() / diviseur.toDouble()
    } catch (e: ArithmeticException) {
        println("Erreur: ${e.message}")
        null
    }
}

fun main() {
    val resultat1 = divide(10, 2)
    if (resultat1 != null) {
        println("Résultat de 10 / 2 : $resultat1")
    }

    val resultat2 = divide(10, 0)
    if (resultat2 == null) {
        println("Division par zéro gérée.")
    }
}