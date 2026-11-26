package assignments

//Takes input of students name
fun main(){
    print("Enter student name: ")
    val studentName = readln()

    //subject scores
    print("Enter Java score: ")
    val javaScore = readln().toDouble()

    print("Enter Python score: ")
    val pythonScore = readln().toDouble()

    print("Enter HTML5 score: ")
    val html5Score = readln().toDouble()

    //Using function to calculate average scores

    val average = calculateAverage(javaScore,pythonScore,html5Score)

    //grades input-Using if
    val grade: String
        if (average >= 90) {
            grade = "A"
        }else if (average >= 75) {
            grade = "B"
        }else if (average >= 50) {
            grade = "C"
        }else {
            grade = "F"
    }
    // printing results
    println()
    println("-----STUDENT REPORT-----")
    println("Student: $studentName")
    println("Average: ${"%.1f".format(average)}")
    println("Grade: $grade")
}
// creating the average function
fun calculateAverage(java: Double, python: Double, html5: Double): Double {
    return (java + python + html5) / 3
}