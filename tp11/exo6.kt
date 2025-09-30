package tp11

class NegativeNumberException(message: String) : Exception(message)

fun convertToInt(chaine: String): Int? {
    return try {
        val nombre = chaine.toInt()

        if (nombre < 0) {
            throw NegativeNumberException("Erreur: Le nombre converti est négatif ($nombre).")
        }
        nombre
    } catch (e: NumberFormatException) {
        println("Erreur de format : La chaîne '$chaine' n'est pas un entier valide.")
        null
    } catch (e: NegativeNumberException) {
        println(e.message)
        null
    }
}
fun main() {
    val tests = listOf("123", "abc", "-50", "0")

    for (chaine in tests) {
        val resultat = convertToInt(chaine)
        if (resultat != null) {
            println("Conversion de '$chaine' réussie: $resultat")
        }
        println("---")
    }
}