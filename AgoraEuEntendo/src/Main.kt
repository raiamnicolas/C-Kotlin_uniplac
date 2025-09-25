/**
 * Aluno: [Nicolas Raiam]
 */
fun main() {
        print("Digite 1º valor (byte): ")
        val v1 = readln().toByte()
        print("Digite 2º valor (short): ")
        val v2 = readln().toShort()
        print("Digite 3º valor (int): ")
        val v3 = readln().toInt()
        print("Digite 4º valor (long): ")
        val v4 = readln().toLong()
        print("Digite 5º valor (float): ")
        val v5 = readln().toFloat()

        val total: Double = v1 + v2 + v3 + v4 + v5.toDouble()
        val media: Double = total / 5
        val parteInteira: Int = media.toInt()
        val caractere: Char = parteInteira.toChar()

        println("Soma: $total")
        println("Média: $media")
        println("Parte Inteira: $parteInteira")
        println("Caractere: $caractere")


}