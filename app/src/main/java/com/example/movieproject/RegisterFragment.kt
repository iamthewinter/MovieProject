package com.example.movieproject

import android.content.res.ColorStateList
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import androidx.navigation.fragment.findNavController
import com.example.movieproject.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private lateinit var binding: FragmentRegisterBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRegisterBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.smallBtnGoogle.setOnClickListener {
//            findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToMovieListFragment())
        }


        val inputLayoutEmail = binding.editTextText1
        binding.emailEditText.addTextChangedListener { field ->
            val isFilled = !field.isNullOrEmpty()
            val color = if (isFilled){
                ContextCompat.getColor(requireContext(), R.color.white)
            } else{
                ContextCompat.getColor(requireContext(), R.color.icon_color)
            }
            inputLayoutEmail.setStartIconTintList(ColorStateList.valueOf(color))
        }
        val inputLayoutEPassword = binding.editTextText2
        binding.passwordEditText.addTextChangedListener { field ->
            val isFilled2 = !field.isNullOrEmpty()
            val color2 = if (isFilled2){
                ContextCompat.getColor(requireContext(), R.color.white)
            } else{
                ContextCompat.getColor(requireContext(), R.color.icon_color)
            }
            inputLayoutEPassword.setStartIconTintList(ColorStateList.valueOf(color2))
        }
    }

}