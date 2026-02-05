fun main(){
    fun converterParaFahrenheit(temperaturaCelsius: Float): Float {
        return temperaturaCelsius * 1.8f + 32
    }

    val valorConvertido = converterParaFahrenheit(10f)
    println(valorConvertido)
}