package y2019

import java.io.File

object DayOne2019 {

    fun solution() {
        val file = File("resources/2019/masses.txt")
        val text = file.readLines()
        val startTime = System.nanoTime()
        var total = 0

        for (line in text) {
            var fuel = (line.toInt() / 3) - 2

            while (fuel > 8) {
                total += fuel
                fuel = (fuel / 3) - 2
            }
            total += fuel

        }

        val totalNs = System.nanoTime() - startTime
        println("totalNS: $totalNs")
        println("total: $total")
    }
}