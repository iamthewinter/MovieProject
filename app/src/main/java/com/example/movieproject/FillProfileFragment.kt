package com.example.movieproject

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.movieproject.databinding.FragmentFillProfileBinding


class FillProfileFragment : Fragment() {

    private lateinit var binding: FragmentFillProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFillProfileBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonContinue.setOnClickListener {
            var name = binding.nameEditText.text.toString().trim()
            var nickname = binding.nicknameEditText.text.toString().trim()
            var email = binding.emailEditText.text.toString().trim()
            var phoneNumber = binding.phoneField.text.toString().trim()

            if(name.isNotEmpty() && nickname.isNotEmpty() && email.isNotEmpty() && phoneNumber.isNotEmpty()){
               findNavController().navigate(FillProfileFragmentDirections.actionFillProfileFragmentToMyProfileFragment())
            }else{
                Toast.makeText(context, "Some fields are empty", Toast.LENGTH_LONG).show()
            }
        }
    }
}