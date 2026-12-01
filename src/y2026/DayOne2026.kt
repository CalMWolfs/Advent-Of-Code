package y2026

import java.io.File

object DayOne2026 {

    fun solution() {
        val file = File("resources/2026/containers.txt")
        val text = file.readLines()
        val startTime = System.nanoTime()
        val total: Int

        val frequencies = mutableMapOf<Int, Int>()

        for (line in text) {
            val num = line.toInt()
            frequencies[num] = frequencies.getOrDefault(num, 0) + 1
        }

        val sorted = frequencies.toList().sortedBy { it.second }.map { it.first }
        total = sorted.take(3).fold(1) { acc, i -> acc * i}

        val totalNs = System.nanoTime() - startTime
        println("totalNS: $totalNs")
        println("total: $total")
    }

}