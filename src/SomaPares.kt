fun main(){
    val numeros = arrayOf(5, 8, 2, 10, 3)
    var soma = 0

    for (numero in numeros){
        if (numero % 2 == 0){
            soma += numero
        }
    }
    println(soma)
}