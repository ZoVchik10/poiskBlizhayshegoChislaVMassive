package com.example.poiskblizhayshegochislavmassive
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.poiskblizhayshegochislavmassive.R
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    companion object {
        private const val ARRAY_SIZE = 1000
        private const val MIN_VALUE = 1
        private const val MAX_VALUE = 10000
    }
    private lateinit var etTargetNumber: EditText
    private lateinit var btnFind: Button
    private lateinit var tvResult: TextView
    private lateinit var numbersArray: IntArray
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        etTargetNumber = findViewById(R.id.etTargetNumber)
        btnFind = findViewById(R.id.btnFind)
        tvResult = findViewById(R.id.tvResult)
        generateAndSortArray()
        btnFind.setOnClickListener {
            performSearch()
        }
    }
    private fun generateAndSortArray() {
        numbersArray = IntArray(ARRAY_SIZE) {
            Random.nextInt(MIN_VALUE, MAX_VALUE + 1)
        }
        numbersArray.sort()
    }
    private fun performSearch() {
        val inputText = etTargetNumber.text.toString()

        if (inputText.isEmpty()) {
            showResult("Ошибка: введите число", isError = true)
            return
        }
        val target = inputText.toIntOrNull()
        if (target == null) {
            showResult("Ошибка: введите корректное целое число", isError = true)
            return
        }
        val closestNumber = findClosestNumber(target)
        showResult("Ближайшее число: $closestNumber", isError = false)
    }
    private fun findClosestNumber(target: Int): Int {
        val searchResult = numbersArray.binarySearch(target)

        if (searchResult >= 0) {
            return numbersArray[searchResult]
        }
        val insertionPoint = -(searchResult + 1)
        val rightCandidate = if (insertionPoint < ARRAY_SIZE) numbersArray[insertionPoint] else null
        val leftCandidate = if (insertionPoint > 0) numbersArray[insertionPoint - 1] else null

        return when {
            rightCandidate == null -> leftCandidate!!
            leftCandidate == null -> rightCandidate!!
            else -> {
                val distRight = Math.abs(rightCandidate - target)
                val distLeft = Math.abs(target - leftCandidate)
                if (distRight < distLeft) rightCandidate else leftCandidate
            }
        }
    }
    private fun showResult(message: String, isError: Boolean) {
        tvResult.text = message
        tvResult.setTextColor(
            if (isError) getColor(android.R.color.holo_red_dark)
            else getColor(android.R.color.holo_green_dark)
        )
    }
}