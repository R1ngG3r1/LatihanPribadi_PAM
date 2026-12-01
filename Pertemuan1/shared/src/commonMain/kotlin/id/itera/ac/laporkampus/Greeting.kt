package id.itera.ac.laporkampus

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform}!"
    }
}