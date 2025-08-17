package com.ejercicio.primeractividad.primerejercicio

fun decimalABinario(numeroDecimal: Int): Int {
    // Caso base
    if (numeroDecimal < 2) {
        return numeroDecimal
    } else {
        // Recursión: obtener el cociente (división entre 2) y el residuo (modulo 2)
        return decimalABinario(numeroDecimal / 2) * 10 + (numeroDecimal % 2)
    }
}

fun binarioADecimal(numeroBinario: Int): Int {
    // Caso base
    if (numeroBinario < 2) {
        return numeroBinario
    } else {
        // Recursión: obtener el cociente (división entre 2) y el residuo (modulo 2)
        return binarioADecimal(numeroBinario / 10) * 2 + (numeroBinario % 10)
    }
}

fun main() {
    val numeroDecimal = 50
    var decimalBinarioExample = 0
    decimalBinarioExample = decimalABinario(numeroDecimal)
    println("El numero $numeroDecimal en binario es: $decimalBinarioExample")


    val numeroBinario = 1010
    var binarioDecimalExample = 0
    binarioDecimalExample = binarioADecimal(numeroBinario)
    println("El numero $numeroBinario en decimal es: $binarioDecimalExample")
}
