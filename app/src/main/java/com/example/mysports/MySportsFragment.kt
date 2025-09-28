package com.example.mysports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class MySportsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_my_sports, container, false)

        view.findViewById<Button>(R.id.btnBasketball).setOnClickListener {
            findNavController().navigate(R.id.action_mySports_to_basketball)
        }

        view.findViewById<Button>(R.id.btnSoccer).setOnClickListener {
            findNavController().navigate(R.id.action_mySports_to_soccer)
        }

        return view
    }
}
