package y2026

import java.io.File

object DayThree2026 {

    fun solution() {
        val file = File("resources/2026/tree_grid.txt")
        val text = file.readLines()
        val startTime = System.nanoTime()
        var total = 0

        val grid = mutableListOf<List<Boolean>>()

        for (line in text) {
            val row = line.map { it == '#' }
            grid.add(row)
        }

        val maxWidth = grid[0].size
        val maxHeight = grid.size

//        for ((y, row) in grid.withIndex()) {
//            if (y == maxHeight - 1) continue
//
//            for ((x, tile) in row.withIndex()) {
//                if (x == maxWidth - 1) continue
//                if (!tile) continue
//                for ((newX, remainingTile) in row.subList(x + 1, maxWidth).withIndex()) {
//                    if (!remainingTile) continue
//                    val yToCheck = y + newX + 1
//                    if (yToCheck >= maxHeight) break
//                    if (grid[yToCheck][x] && grid[yToCheck][newX + x + 1]) total++
//                }
//            }
//        }

        for ((y, row) in grid.withIndex()) {
            if (y == maxHeight - 1) continue

            for ((x, tile) in row.withIndex()) {
                if (x == maxWidth - 1) continue
                if (!tile) continue

                for ((newY, newRow) in grid.withIndex()) {
                    if (newY <= y) continue
                    for ((newX, newTile) in newRow.withIndex()) {
                        if (newX > x) break
                        if (!newTile) continue

                        val xOffset = newX - x
                        val yOffset = newY - y

                        val firstY = y - xOffset
                        val firstX = x + yOffset

                        val secondY = newY - xOffset
                        val secondX = newX + yOffset

                        if (
                            !isValid(maxWidth, maxHeight, firstY, firstX) ||
                            !isValid(maxWidth, maxHeight, secondY, secondX)
                        ) {
                            continue
                        }

                        if (grid[firstY][firstX] && grid[secondY][secondX]) total++
                    }
                }
            }
        }

        val totalNs = System.nanoTime() - startTime
        println("totalNS: $totalNs")
        println("total: $total")
    }

    private fun isValid(maxWidth: Int, maxHeight: Int, newX: Int, newY: Int): Boolean {
        return newX < maxWidth && newX > -1 && newY < maxHeight && newY > -1
    }

}
