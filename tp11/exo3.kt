package tp11

fun main() {
    val listeNombres = listOf(10, 20, 30, 40, 50, 60)

    val calculerSomme = fun(nombres: List<Int>): Int {
        var somme = 0
        for (n in nombres) {
            somme += n
        }
        return somme
    }

    val sommeTotale = calculerSomme(listeNombres)
    println("La liste des nombres est : $listeNombres")
    println("La somme des éléments est : $sommeTotale")
}