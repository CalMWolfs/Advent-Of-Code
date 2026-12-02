package y2026

import java.io.File

object DayTwo2026 {

    fun solution() {
        val file = File("resources/2026/waypoints.txt")
        val text = file.readText()
        val startTime = System.nanoTime()
        var total = 0
        var offset = 0

        val order = mapOf(
            'r' to 0,
            'o' to 1,
            'y' to 2,
            'g' to 3,
            'b' to 4,
            'v' to 5,
        )

        val counts = mutableMapOf<Char, Int>()

        for (char in text) {
            counts[char] = counts.getOrDefault(char, 0) + 1

//            val ordering = order[char]!!
//            val move = if (ordering == offset) {
//                6
//            } else {
//                (ordering - offset + 6) % 6
//            }
//            total += move
//            offset = (offset + move) % 6
        }

        total = 6
        var toCheckNext = 'r'
        var done = false

        while (!done) {
            total += (counts[toCheckNext]!! - 1) * 6
            counts[toCheckNext] = -1
            var found = false
            var newOffset = offset - 1 + 6
            while (!found) {
                val toCheck = order.keys.toList()[newOffset % 6]
                if ((counts[toCheck] ?: 0) > 0) {
                    found = true
                    total += newOffset - offset
                    toCheckNext = toCheck
                } else {
                    newOffset -= 1
                }
                if (newOffset == 0) {
                    found = true
                    done = true
                }
            }
            offset = newOffset
        }

        val totalNs = System.nanoTime() - startTime
        println("totalNS: $totalNs")
        println("total: $total")
    }

}