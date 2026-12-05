package aoc.year26

import aoc.KtJoinedDay
import java.lang.Long.parseLong

class Day01 : KtJoinedDay {
    override fun run(
        input: List<String>,
        part1: Boolean,
    ): Long {

        val map = mutableMapOf<Long, Long>()
        input
            .map { parseLong(it) }
            .forEach {
                if (map.containsKey(it)) {
                    map[it] = map[it]!! + 1
                } else {
                    map[it] = 1
                }
            }

        return map.entries
            .sortedBy { it.value }
            .let { if (part1) it.reversed() else it }
            .subList(0, 3)
            .map { it.key }
            .reduce { acc, v -> acc * v }
    }
}
