package org.righteffort

class App {
    val greeting: String
        get() {
            return "Hello Android!"
        }
}

fun main() {
    println(App().greeting)
}