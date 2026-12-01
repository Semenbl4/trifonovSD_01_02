package com.bignerdranch.android.trifonovsd_01_02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.util.Locale
import kotlin.math.PI
import kotlin.math.roundToInt

class ResultFragment : Fragment() {
    private lateinit var resultImageView:ImageView
    private lateinit var txtResultVivod:TextView
    private lateinit var btnBack:Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view=inflater.inflate(R.layout.fragment_result,container,false)

        resultImageView=view.findViewById(R.id.resultImageView)
        txtResultVivod=view.findViewById(R.id.txtResultVivod)
        btnBack=view.findViewById(R.id.btnBack)

        val shape=arguments?.getString("shape")
        val val1=arguments?.getDouble("val1",0.0)?:0.0

        if(shape=="Круг"){
            resultImageView.setImageResource(R.drawable.formcircle_image)
            val r=val1/(2* PI)
            val rRounded=(r*100).roundToInt()/100.0
            txtResultVivod.text="Для круга с периметром \nP= $val1\n\r Радиус R= $rRounded"
        }else if(shape=="Треугольник"){
            resultImageView.setImageResource(R.drawable.formtreeimage)
            val val2=arguments?.getDouble("val2",0.0)?:0.0
            val p=(2*val1)+val2
            val pRounded=(p*100).roundToInt()/100.0

            txtResultVivod.text="Для треугольника со сторонами: \na = $val1, b = $val2\n\nПериметр P = $pRounded"
        }
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        return view
    }
}