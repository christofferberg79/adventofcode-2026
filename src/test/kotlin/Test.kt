package cberg.aoc2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Test {
    @Test
    fun day1() {
        assertEquals(186276, Day1(Input("day1_ex1")).part1())
        assertEquals(59343240, Day1(Input("day1")).part1())
        assertEquals(193050, Day1(Input("day1_ex1")).part2())
        assertEquals(305154080, Day1(Input("day1")).part2())
    }

    @Test
    fun day2() {
        assertEquals(16, Day2("obbvb").part1())
        assertEquals(11, Day2("roygbv").part1())
        assertEquals(30, Day2("vbgyor").part1())
        assertEquals(35, Day2("vvvvvv").part1())
        assertEquals(3559, Day2(Input("day2").oneLine()).part1())
        assertEquals(32, Day2("rybryb").part2())
        assertEquals(33, Day2("vrvbvg").part2())
        assertEquals(55, Day2("groovyyoyo").part2())
        assertEquals(103, Day2("roygbvroygbvroygbv").part2())
        assertEquals(5833, Day2(Input("day2").oneLine()).part2())
    }

    @Test
    fun day3() {
        assertEquals(5, Day3(Input("day3_ex1")).part1())
        assertEquals(340, Day3(Input("day3")).part1())
        assertEquals(6, Day3(Input("day3_ex1")).part2())
        assertEquals(5, Day3(Input("day3_ex2")).part2())
        assertEquals(1353, Day3(Input("day3")).part2())
    }

    @Test
    fun day4() {
        assertEquals(16, Day4(Input("day4_ex1")).part1())
        assertEquals(7990, Day4(Input("day4")).part1())
        assertEquals(16, Day4(Input("day4_ex2")).part2())
        assertEquals(1729, Day4(Input("day4")).part2())
    }

    @Test
    fun day5() {
        assertEquals(4268, Day5(Input("day5_ex1")).part1())
        assertEquals(18798, Day5(Input("day5")).part1())
        assertEquals(35332647, Day5(Input("day5_ex1")).part2())
        assertEquals(41088027, Day5(Input("day5")).part2())
    }

    @Test
    fun day6() {
        assertEquals(6, Day6(Input("day6_ex1")).part1())
        assertEquals(1024, Day6(Input("day6")).part1())
        assertEquals("12,22", Day6(Input("day6_ex1")).part2("11,20;10,22;12,20", 7))
        assertEquals("34,52", Day6(Input("day6")).part2("47,30;29,59;56,35", 2026))
    }

    @Test
    fun day7() {
        assertEquals("10185,13797", Day7(Input("day7_ex1")).part1())
        assertEquals("10364,15127", Day7(Input("day7")).part1())
        assertEquals(0, Day7(Input("day7_ex1")).part2())
        assertEquals(0, Day7(Input("day7")).part2())
    }

    @Test
    fun day8() {
        assertEquals("dceacbed", Day8(Input("day8_ex1")).part1())
        assertEquals("rdmrwmhvrwbqhvrd", Day8(Input("day8")).part1())
        assertEquals("edebcaac", Day8(Input("day8_ex1")).part2())
        assertEquals("dmbqrvrdmbqhvwrd", Day8(Input("day8")).part2())
    }

    @Test
    fun day9() {
        assertEquals(50104, Day9(Input("day9_ex0")).part1())
        assertEquals(290521, Day9(Input("day9_ex1")).part1())
        assertEquals(1853455, Day9(Input("day9_ex2")).part1())
        assertEquals(7987168531, Day9(Input("day9")).part1())
        assertEquals(0, Day9(Input("day9_ex1")).part2())
        assertEquals(0, Day9(Input("day9")).part2())
    }

    @Test
    fun day10() {
        assertEquals(48384, Day10(Input("day10_ex1")).part1())
        assertEquals(29684121600, Day10(Input("day10")).part1())
        assertEquals(0, Day10(Input("day10_ex1")).part2())
        assertEquals(0, Day10(Input("day10")).part2())
    }

    @Test
    fun day11() {
        assertEquals(3545, Day11(Input("day11_ex1")).part1())
        assertEquals(22731085, Day11(Input("day11")).part1())
        assertEquals(0, Day11(Input("day11_ex1")).part2())
        assertEquals(0, Day11(Input("day11")).part2())
    }

    @Test
    fun day12() {
        assertEquals(40, Day12(Input("day12_ex1")).part1(0))
        assertEquals(222, Day12(Input("day12_ex1")).part1(1))
        assertEquals(1168, Day12(Input("day12_ex1")).part1(2))
        assertEquals(6006, Day12(Input("day12_ex1")).part1(3))
//        assertEquals(19472200, Day12(Input("day12_ex1")).part1(8))
        assertEquals(1310, Day12(Input("day12")).part1(0))
//        assertEquals(0, Day12(Input("day12")).part1(8))
//        assertEquals(0, Day12(Input("day12_ex1")).part2())
//        assertEquals(0, Day12(Input("day12")).part2())
    }
}