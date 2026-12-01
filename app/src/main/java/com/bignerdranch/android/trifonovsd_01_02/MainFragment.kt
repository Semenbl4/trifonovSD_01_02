package com.bignerdranch.android.trifonovsd_01_02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class MainFragment:Fragment() {

    private lateinit var btnStart:Button
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstance: Bundle?
    ): View?{
        val view=inflater.inflate(R.layout.fragment_main,container,false)

        btnStart=view.findViewById(R.id.btnStart)
        btnStart.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container,SecondFragment())
                .addToBackStack(null)
                .commit()
        }
        return view
    }
}