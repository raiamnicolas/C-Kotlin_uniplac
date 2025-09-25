fun main() {
    print("valor 1: ")
    val vlr1 = readln().toInt()

    print("Valor 2: ")
    val vlr2 = readln().toInt()

    val result = calcula(vlr1,vlr2)
    println(result)

    val r2 = calcula(10.90, 21.87)
}

fun calcula(valor1: Int, valor2: Int ) : Int{
    val resultado = valor1 + valor2
    return resultado
}
fun calcula(valor1: Double, valor2: Double ) : Double{
    val resultado = valor1 + valor2
    return resultado
}