import kotlin.js.Date

fun main() {
    console.log("Hello World")
    val userName = "Alice"
    val message = getGreeting(userName)
    console.log(message)
}

fun getGreeting(name: String): String {
    val currentHour = Date().getHours()
    return if (currentHour < 12) "Good morning, ${name}!"
    else if (currentHour < 18) "Good afternoon, ${name}!"
    else "Good evening, ${name}!"
}