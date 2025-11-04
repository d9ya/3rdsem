package com.example.a3rdsem
fun main() {

    val wordMeaning = mapOf(
        "abundant" to "existing in large quantities",
        "benevolent" to "kind and generous",
        "candid" to "honest and straightforward",
        "diligent" to "showing care and effort in work",
        "eloquent" to "fluent and persuasive in speaking and writing"
    )

    print("Enter a word: ")
    val input: String = readln()
        .lowercase()

    println(wordMeaning[input])


}