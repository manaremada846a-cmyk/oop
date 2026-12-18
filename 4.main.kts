abstract class Shape(var color: String) {
    abstract fun getArea(): Double
    abstract override fun toString(): String
}

class Rectangle(var length: Int, var width: Int, color: String) : Shape(color) {
    override fun getArea(): Double = (length * width).toDouble()

    override fun toString(): String =
        "Rectangle(color=$color, length=$length, width=$width, area=${getArea()})"
}

class Triangle(var base: Int, var height: Int, color: String) : Shape(color) {
    override fun getArea(): Double = 0.5 * base * height

    override fun toString(): String =
        "Triangle(color=$color, base=$base, height=$height, area=${getArea()})"
}

fun main() {

    val shapes: List<Shape> = listOf(
        Rectangle(5, 4, "Red"),
        Triangle(6, 3, "Blue")
    )

    for (shape in shapes) {
        println(shape)
        println("Area = ${shape.getArea()}")
    }
}