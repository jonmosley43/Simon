package com.example.simon

import android.content.Context
import android.content.SharedPreferences
import kotlin.ranges.random

class Game {
    private var bestLevel : Int
    private var count : Int
    private var colors : ArrayList<String>

    init {
        bestLevel = 0
        count = 0
        colors = kotlin.collections.ArrayList<String>()
    }

    constructor(context: Context) {
        var sp: SharedPreferences = context.getSharedPreferences(context.packageName + "_preferences", Context.MODE_PRIVATE)
        setBestLevel(sp.getInt(PREFERENCE_LEVEL, 0))
        addColor()
    }

    fun addColor() {
        val color = (1..4).random()
        if (color == 1) {
            colors.add("Red")
        } else if (color == 2) {
            colors.add("Green")
        } else if (color == 3) {
            colors.add("Yellow")
        } else if (color == 4) {
            colors.add("Blue")
        }
    }

    fun getColors(): String {
        var s = colors[0]
        for (i in 1..colors.size - 1) {
            s += ", " + colors[i]
        }
        return s
    }

    fun push(color: String): Boolean {
        if (color == colors[count]) {
            count++
            return true
        } else {
            count = 0
            return false
        }
    }

    fun clear(): Boolean {
        if (count == colors.size) {
            count = 0
            addColor()
            bestLevel++
            return true
        }
        return false
    }

    fun reset() {
        bestLevel = 0
        count = 0
        bestLevel = 0
        colors.clear()
        addColor()
    }

    fun setBestLevel(level: Int) {
        bestLevel = level
    }

    fun getBestLevel(): String {
        return "Best Level: " + bestLevel.toString()
    }

    fun setPreferences(context: Context) {
        var sp: SharedPreferences = context.getSharedPreferences(context.packageName + "_preferences", Context.MODE_PRIVATE)
        var editor: SharedPreferences.Editor = sp.edit()
        editor.putInt(PREFERENCE_LEVEL, bestLevel)
        editor.commit()
    }

    companion object {
        const val PREFERENCE_LEVEL : String = "best_level"
    }
}