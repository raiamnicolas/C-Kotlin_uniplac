/**
 * Nicolas Raiam
 */
fun main() {
    print("Comprimento (cm): ")
    val c = readln().toInt()
    print("Largura (cm): ")
    val l = readln().toInt()
    print("Altura (cm): ")
    val a = readln().toInt()
    print("Peso (kg): ")
    val peso = readln().toFloat()

    val volumeCm3 = c * l * a
    val pesoCubico = volumeCm3 * peso

    println("Volume (cm³): $volumeCm3")
    println("Peso Cúbico: $pesoCubico")

}