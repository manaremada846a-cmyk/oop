

import kotlin.math.sqrt

open class GeometricObject(
    var color: String = "white",
    var filled: Boolean = false
) {
    override fun toString(): String {
        return "GeometricObject: color = $color, filled = $filled"
    }
}

class Triangle : GeometricObject {
    var side1: Double = 1.0
    var side2: Double = 1.0
    var side3: Double = 1.0


    constructor() : super()

    // constructor with sides
    constructor(side1: Double, side2: Double, side3: Double) : super() {
        this.side1 = side1
        this.side2 = side2
        this.side3 = side3
    }

    fun getArea(): Double {
        val s = getPerimeter() / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))  // Heron's formula
    }

    fun getPerimeter(): Double = side1 + side2 + side3

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle : GeometricObject {
    var height: Double = 1.0
    var width: Double = 1.0


    constructor() : super()

    // constructor with width, height, color, filled
    constructor(width: Double, height: Double, color: String, filled: Boolean)
            : super(color, filled) {
        this.width = width
        this.height = height
    }

    fun getArea(): Double = width * height

    fun getPerimeter(): Double = 2 * (width + height)

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {
    val t = Triangle(3.0, 4.0, 5.0)
    t.color = "red"
    t.filled = true
    println(t)
    println("Area = ${t.getArea()}")
    println("Perimeter = ${t.getPerimeter()}")

    val r = Rectangle(5.0, 3.0, "blue", true)
    println(r)
    println("Area = ${r.getArea()}")
    println("Perimeter = ${r.getPerimeter()}")
    println("Color = ${r.color}, Filled = ${r.filled}")
}

main()