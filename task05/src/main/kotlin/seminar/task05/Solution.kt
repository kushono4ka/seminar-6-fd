package seminar.task05

data class Student(val name: String, val score: Int)

fun passingNames(students: Sequence<Student>, minScore: Int): Sequence<String> {
    val result = students
        .filter {it.score >= minScore}
        .map {it.name}
    return result
}

fun selectValues(
    source: Sequence<Int>,
    limit: Int,
    predicate: (Int) -> Boolean,
    transform: (Int) -> Int,
): List<Int> {
    require(limit >= 0)
    if (limit == 0) return emptyList()
    val result = source
        .filter(predicate)
        .take(limit)
        .map(transform)
        .toList()
    return result
}
