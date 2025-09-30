package tp11

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

fun main() {
    val add = calculate(10, 5) { x, y -> x + y }
    val sub = calculate(10, 5) { x, y -> x - y }
    val mul = calculate(10, 5) { x, y -> x * y }

    println("Addition : $add")
    println("Soustraction : $sub")
    println("Multiplication : $mul")
}
