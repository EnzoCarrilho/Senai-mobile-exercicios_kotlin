fun main(){
    val numeros = arrayOf(10, 8, 2, 3)
    var maiorNumero = numeros[0]

    for (numero in numeros) {

        if (numero > maiorNumero) maiorNumero = numero

    }
    println(maiorNumero)
}