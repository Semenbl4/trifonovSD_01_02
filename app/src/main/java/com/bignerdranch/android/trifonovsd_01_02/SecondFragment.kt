package com.bignerdranch.android.trifonovsd_01_02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment

class SecondFragment : Fragment() {
    private var selectedShape = ""
    private lateinit var shapeSpinner: Spinner
    private lateinit var formImageView: ImageView
    private lateinit var firstchislo: EditText
    private lateinit var secondchislo: EditText
    private lateinit var btnCalculate: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_second, container, false)

        shapeSpinner = view.findViewById(R.id.shapeSpinner)
        formImageView = view.findViewById(R.id.formImageView)
        firstchislo = view.findViewById(R.id.firstchislo)
        secondchislo = view.findViewById(R.id.secondchislo)
        btnCalculate = view.findViewById(R.id.btnCalculate)

        val shapes = arrayOf("Выберите фигуру", "Круг", "Треугольник")
        val adapter =
            ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, shapes)
        shapeSpinner.adapter = adapter

        shapeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                selectedShape = parent?.getItemAtPosition(position).toString()

                when (selectedShape) {
                    "Круг" -> {
                        formImageView.setImageResource(R.drawable.formcircle_image)
                        formImageView.visibility = View.VISIBLE
                        firstchislo.hint = "Введите периметр P"
                        firstchislo.visibility = View.VISIBLE
                        secondchislo.visibility = View.GONE
                    }

                    "Треугольник" -> {
                        formImageView.setImageResource(R.drawable.formtreeimage)
                        formImageView.visibility = View.VISIBLE
                        firstchislo.hint = "Введите боковую сторону a"
                        firstchislo.visibility = View.VISIBLE
                        secondchislo.visibility = View.VISIBLE
                    }

                    else -> {
                        formImageView.visibility = View.GONE
                        firstchislo.visibility = View.GONE
                        secondchislo.visibility = View.GONE
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        btnCalculate.setOnClickListener {
            if (selectedShape == "Выберите фигуру" || selectedShape == null) {
                Toast.makeText(requireContext(), "Выберите фигуру!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val val1 = firstchislo.text.toString()
            val val2 = secondchislo.text.toString()

            if (val1.length == 0) {
                Toast.makeText(requireContext(), "Введите сторону a!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (selectedShape == "Треугольник" && val2.length == 0) {
                Toast.makeText(requireContext(), "Введите второе значение b!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }
            val bundle = Bundle()
            bundle.putString("shape", selectedShape)
            bundle.putDouble("val1", val1.toDouble())

            if (selectedShape == "Треугольник") {
                bundle.putDouble("val2", val2.toDouble())
            }

            val resultFragment = ResultFragment()
            resultFragment.arguments = bundle
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
        return view
    }

}
