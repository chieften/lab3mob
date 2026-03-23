package com.example.laba3mob

import android.content.Context

object TipsInfo {

    fun getTipsList(context: Context): List<Tip> {
        return listOf(
            Tip(1, context.getString(R.string.tip_1_title), context.getString(R.string.tip_1_desc), context.getString(R.string.tip_1_detail), R.drawable.day1),
            Tip(2, context.getString(R.string.tip_2_title), context.getString(R.string.tip_2_desc), context.getString(R.string.tip_2_detail), R.drawable.day2),
            Tip(3, context.getString(R.string.tip_3_title), context.getString(R.string.tip_3_desc), context.getString(R.string.tip_3_detail), R.drawable.day3),
            Tip(4, context.getString(R.string.tip_4_title), context.getString(R.string.tip_4_desc), context.getString(R.string.tip_4_detail), R.drawable.day4),
            Tip(5, context.getString(R.string.tip_5_title), context.getString(R.string.tip_5_desc), context.getString(R.string.tip_5_detail), R.drawable.day5),
            Tip(6, context.getString(R.string.tip_6_title), context.getString(R.string.tip_6_desc), context.getString(R.string.tip_6_detail), R.drawable.day6),
            Tip(7, context.getString(R.string.tip_7_title), context.getString(R.string.tip_7_desc), context.getString(R.string.tip_7_detail), R.drawable.day7),
            Tip(8, context.getString(R.string.tip_8_title), context.getString(R.string.tip_8_desc), context.getString(R.string.tip_8_detail), R.drawable.day8),
            Tip(9, context.getString(R.string.tip_9_title), context.getString(R.string.tip_9_desc), context.getString(R.string.tip_9_detail), R.drawable.day9),
            Tip(10, context.getString(R.string.tip_10_title), context.getString(R.string.tip_10_desc), context.getString(R.string.tip_10_detail), R.drawable.day10),
            Tip(11, context.getString(R.string.tip_11_title), context.getString(R.string.tip_11_desc), context.getString(R.string.tip_11_detail), R.drawable.day11),
            Tip(12, context.getString(R.string.tip_12_title), context.getString(R.string.tip_12_desc), context.getString(R.string.tip_12_detail), R.drawable.day12),
            Tip(13, context.getString(R.string.tip_13_title), context.getString(R.string.tip_13_desc), context.getString(R.string.tip_13_detail), R.drawable.day13),
            Tip(14, context.getString(R.string.tip_14_title), context.getString(R.string.tip_14_desc), context.getString(R.string.tip_14_detail), R.drawable.day14),
            Tip(15, context.getString(R.string.tip_15_title), context.getString(R.string.tip_15_desc), context.getString(R.string.tip_15_detail), R.drawable.day15),
            Tip(16, context.getString(R.string.tip_16_title), context.getString(R.string.tip_16_desc), context.getString(R.string.tip_16_detail), R.drawable.day16),
            Tip(17, context.getString(R.string.tip_17_title), context.getString(R.string.tip_17_desc), context.getString(R.string.tip_17_detail), R.drawable.day17),
            Tip(18, context.getString(R.string.tip_18_title), context.getString(R.string.tip_18_desc), context.getString(R.string.tip_18_detail), R.drawable.day18),
            Tip(19, context.getString(R.string.tip_19_title), context.getString(R.string.tip_19_desc), context.getString(R.string.tip_19_detail), R.drawable.day19),
            Tip(20, context.getString(R.string.tip_20_title), context.getString(R.string.tip_20_desc), context.getString(R.string.tip_20_detail), R.drawable.day20),
            Tip(21, context.getString(R.string.tip_21_title), context.getString(R.string.tip_21_desc), context.getString(R.string.tip_21_detail), R.drawable.day21),
            Tip(22, context.getString(R.string.tip_22_title), context.getString(R.string.tip_22_desc), context.getString(R.string.tip_22_detail), R.drawable.day22),
            Tip(23, context.getString(R.string.tip_23_title), context.getString(R.string.tip_23_desc), context.getString(R.string.tip_23_detail), R.drawable.day23),
            Tip(24, context.getString(R.string.tip_24_title), context.getString(R.string.tip_24_desc), context.getString(R.string.tip_24_detail), R.drawable.day24),
            Tip(25, context.getString(R.string.tip_25_title), context.getString(R.string.tip_25_desc), context.getString(R.string.tip_25_detail), R.drawable.day25),
            Tip(26, context.getString(R.string.tip_26_title), context.getString(R.string.tip_26_desc), context.getString(R.string.tip_26_detail), R.drawable.day26),
            Tip(27, context.getString(R.string.tip_27_title), context.getString(R.string.tip_27_desc), context.getString(R.string.tip_27_detail), R.drawable.day27),
            Tip(28, context.getString(R.string.tip_28_title), context.getString(R.string.tip_28_desc), context.getString(R.string.tip_28_detail), R.drawable.day28),
            Tip(29, context.getString(R.string.tip_29_title), context.getString(R.string.tip_29_desc), context.getString(R.string.tip_29_detail), R.drawable.day29),
            Tip(30, context.getString(R.string.tip_30_title), context.getString(R.string.tip_30_desc), context.getString(R.string.tip_30_detail), R.drawable.day30)
        )
    }
}