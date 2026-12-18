
open class Person(var name: String, var address: String) {
    override fun toString(): String = "$name($address)"
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    override fun toString(): String = "Student: ${super.toString()}"

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) return 0.0
        var sum = 0
        for (g in grades) sum += g
        return sum.toDouble() / grades.size
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    override fun toString(): String = "Teacher: ${super.toString()}"

    // false if the course already exists
    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) return false
        courses.add(course)
        numCourses++
        return true
    }

    // false if the course doesn't exist
    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) return false
        courses.remove(course)
        numCourses--
        return true
    }
}

fun main() {
    // ----- Student -----
    val student = Student("Ahmed", "Cairo")
    println(student)                       // Student: Ahmed(Cairo)
    student.addCourseGrade("Math", 90)
    student.addCourseGrade("Physics", 80)
    student.addCourseGrade("Kotlin", 100)
    student.printGrades()
    println("Average: ${student.getAverageGrades()}")   // 90.0
    println("Number of courses: ${student.numCourses}") // 3

    println()


    val teacher = Teacher("Mona", "Giza")
    println(teacher)                       // Teacher: Mona(Giza)
    println(teacher.addCourse("Math"))     // true
    println(teacher.addCourse("Math"))     // false (already exists)
    println(teacher.addCourse("Physics"))  // true
    println(teacher.removeCourse("Math"))  // true
    println(teacher.removeCourse("Art"))   // false (doesn't exist)
    println("Number of courses: ${teacher.numCourses}") // 1
}