// NICOLAS RAIAM MELO PEREIRA
import javax.swing.JOptionPane

fun main() {
    val ano: Int = 2024
    val numero: Double = 15.1
    val caractere: Char = 'U'
    val booleano: Boolean = true
    val aspas: Char = '"'
    val apostrofo: Char = '\''

    val resultado = "${aspas}${ano}, ${numero}, ${caractere}, ${booleano}${apostrofo}"

    println("Resultado:\n$aspas$ano, $numero, $caractere, $booleano$apostrofo")

    JOptionPane.showMessageDialog(null, "Resultado:\n$aspas$ano, $numero, $caractere, $booleano$apostrofo")
}
