fun applyOperation(a: Int, b: Int, op: (Int, Int) -> Int): Int {
    return op(a, b)
}

data class Contoh(
    val a: Int,
    val b: Int,
    val op: (Int, Int) -> Int,
    val simbol: String
)

fun main() {

    val add: (Int, Int) -> Int = { x, y -> x + y }
    val sub: (Int, Int) -> Int = { x, y -> x - y }
    val mul: (Int, Int) -> Int = { x, y -> x * y }
    val div: (Int, Int) -> Int = { x, y ->
        if (y == 0) throw ArithmeticException("devined by zero")
        x / y
    }

    val tests = listOf(
        Contoh(30, 5, add, "+"),
        Contoh(20, 5, sub, "-"),
        Contoh(10, 5, mul, "*"),
        Contoh(5, 5, div, "/"),
        Contoh(50,0, div, "/"),
        Contoh(-10, 2, div, "/")
    )

    for ((a, b, op, simbol) in tests) {
        try {
            val result = applyOperation(a, b, op)
            println("$a $simbol $b = $result")
        } catch (e: ArithmeticException) {
            println("$a $simbol $b = ERROR (${e.message})")
        }
    }
}