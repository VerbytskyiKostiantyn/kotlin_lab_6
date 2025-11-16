package com.example.kotlin_lab_6

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet

class MainActivity : AppCompatActivity() {

    private var movedDown = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val relText = findViewById<TextView>(R.id.relText)
        val relBtn = findViewById<Button>(R.id.relBtn)

        relBtn.setOnClickListener {

            val params = relText.layoutParams as RelativeLayout.LayoutParams

            if (!movedDown) {
                params.addRule(RelativeLayout.ALIGN_PARENT_TOP, 0)
                params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, RelativeLayout.TRUE)
                movedDown = true
            } else {
                params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, 0)
                params.addRule(RelativeLayout.ALIGN_PARENT_TOP, RelativeLayout.TRUE)
                movedDown = false
            }

            relText.layoutParams = params
        }

        val task5Layout = findViewById<ConstraintLayout>(R.id.task5Layout)
        val cs = ConstraintSet()
        cs.clone(task5Layout)

        // Ланцюжки
        cs.connect(R.id.chain1, ConstraintSet.TOP, ConstraintSet.PARENT_ID, ConstraintSet.TOP, 16)
        cs.connect(R.id.chain1, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)
        cs.connect(R.id.chain1, ConstraintSet.END, R.id.chain2, ConstraintSet.START)

        cs.connect(R.id.chain2, ConstraintSet.TOP, ConstraintSet.PARENT_ID, ConstraintSet.TOP, 16)
        cs.connect(R.id.chain2, ConstraintSet.START, R.id.chain1, ConstraintSet.END)
        cs.connect(R.id.chain2, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END)

        cs.createHorizontalChain(ConstraintSet.PARENT_ID, ConstraintSet.LEFT, ConstraintSet.PARENT_ID, ConstraintSet.RIGHT,
            intArrayOf(R.id.chain1, R.id.chain2), null, ConstraintSet.CHAIN_SPREAD)

        // Бар'єр
        cs.connect(R.id.barrierText, ConstraintSet.TOP, R.id.chain1, ConstraintSet.BOTTOM, 24)
        cs.connect(R.id.barrierText, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)

        cs.connect(R.id.barrierBtn, ConstraintSet.TOP, R.id.barrierText, ConstraintSet.TOP)
        cs.connect(R.id.barrierBtn, ConstraintSet.START, R.id.barrier, ConstraintSet.END, 16)

        // Група
        cs.connect(R.id.groupItem1, ConstraintSet.TOP, R.id.barrierText, ConstraintSet.BOTTOM, 24)
        cs.connect(R.id.groupItem1, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)
        cs.connect(R.id.groupItem2, ConstraintSet.TOP, R.id.groupItem1, ConstraintSet.BOTTOM, 24)
        cs.connect(R.id.groupItem2, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)

        // Circle
        cs.connect(R.id.centerCircle, ConstraintSet.BOTTOM, ConstraintSet.PARENT_ID, ConstraintSet.BOTTOM, 150)
        cs.connect(R.id.centerCircle, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)
        cs.connect(R.id.centerCircle, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END)

        cs.constrainCircle(R.id.orbitCircle, R.id.centerCircle, 60, 0f)

        cs.applyTo(task5Layout)

        var angle = 0f
        findViewById<View>(R.id.orbitCircle).setOnClickListener {
            val csNew = ConstraintSet()
            csNew.clone(task5Layout)
            angle += 45f
            csNew.constrainCircle(R.id.orbitCircle, R.id.centerCircle, 60, angle)
            csNew.applyTo(task5Layout)
        }
    }
}