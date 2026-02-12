fun main() {
    val students = mutableListOf<Student>()
    val courses = mutableListOf<Course>()
    val enrollments = mutableListOf<Enrollment>()

    var running = true
    while (running) {
        displayMenu()
        val choice = readLine()?.trim()
        when (choice) {
            "1" -> registerStudent(students)
            "2" -> createCourse(courses)
            "3" -> enrollStudent(students, courses, enrollments)
            "4" -> viewCourseStudents(courses, enrollments, students)
            "5" -> viewAllStudents(students)
            "6" -> viewAllCourses(courses, enrollments)
            "7" -> { println("Goodbye!"); running = false }
            else -> println("Invalid choice.")
        }
    }
}

fun displayMenu() {
    println("""
    ================================
      COURSE REGISTRATION SYSTEM
    ================================
    1. Register New Student
    2. Create New Course
    3. Enroll Student in Course
    4. View Students in a Course
    5. View All Students
    6. View All Courses
    7. Exit
    ================================
    Enter choice: """.trimIndent())
}

fun registerStudent(students: MutableList<Student>) {
    println("Enter student ID (e.g. ST001):")
    val id = readLine()!!

    println("Enter name:")
    val name = readLine()!!

    println("Enter email (or press Enter to skip):")
    val emailInput = readLine()
    val email = if (emailInput.isNullOrBlank()) null else emailInput

    println("Enter major:")
    val major = readLine()!!

    students.add(Student(id, name, email, major))
    println("✓ Student $name registered!")
}

fun viewAllStudents(students: List<Student>) {
    if (students.isEmpty()) {
        println("No students registered yet.")
        return
    }
    println("\n--- All Students ---")
    students.forEach { student ->
        println("[${student.id}] ${student.name} | ${student.major} | Email: ${student.email ?: "N/A"}")
    }
}

fun createCourse(courses: MutableList<Course>) {
    println("Enter course ID (e.g. CS101):")
    val id = readLine()!!

    println("Enter course name:")
    val name = readLine()!!

    println("Enter number of credits:")
    val credits = readLine()!!.toInt()

    courses.add(Course(id, name, credits))
    println("✓ Course $name created!")
}

fun viewAllCourses(courses: List<Course>, enrollments: List<Enrollment>) {
    if (courses.isEmpty()) {
        println("No courses created yet.")
        return
    }
    println("\n--- All Courses ---")
    courses.forEach { course ->
        val count = enrollments.count { it.courseId == course.courseId }
        println("[${course.courseId}] ${course.courseName} | ${course.credits} credits | $count student(s)")
    }
}

fun enrollStudent(
    students: List<Student>,
    courses: List<Course>,
    enrollments: MutableList<Enrollment>
) {
    println("Enter student ID:")
    val studentId = readLine()!!

    println("Enter course ID:")
    val courseId = readLine()!!

    val student = students.find { it.id == studentId }
    val course = courses.find { it.courseId == courseId }

    if (student == null) { println("Student not found!"); return }
    if (course == null) { println("Course not found!"); return }

    enrollments.add(Enrollment(studentId, courseId))
    println("✓ ${student.name} enrolled in ${course.courseName}!")
}

fun viewCourseStudents(
    courses: List<Course>,
    enrollments: List<Enrollment>,
    students: List<Student>
) {
    println("Enter course ID:")
    val courseId = readLine()!!

    val course = courses.find { it.courseId == courseId }
    if (course == null) { println("Course not found!"); return }

    val enrolled = enrollments.filter { it.courseId == courseId }
    if (enrolled.isEmpty()) { println("No students in this course yet."); return }

    println("\nStudents in ${course.courseName}:")
    enrolled.forEach { enrollment ->
        val student = students.find { it.id == enrollment.studentId }
        println("  - ${student?.name} (${student?.id})")
    }
}