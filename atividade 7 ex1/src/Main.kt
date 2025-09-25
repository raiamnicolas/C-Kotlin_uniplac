fun main(){

    val amigos = Array (5) {""}

    for (i in amigos.indices) {

        print("digite o nome do amigo ${i+1}: " )

        amigos[i] = readln()
    }
    amigos.sort()

    println(amigos.joinToString())

}

//NICOLAS RAIAM