package com.example.movieproject

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.movieproject.databinding.FragmentLogin2Binding
import com.google.firebase.auth.FirebaseAuth

class Login2Fragment : Fragment() {

    private lateinit var binding: FragmentLogin2Binding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentLogin2Binding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        val firebaseAuth = FirebaseAuth.getInstance()
//        fun loginUser (email: String, password: String){
//            firebaseAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
//
//            }
//
//        }

        binding.buttonSignIn.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString().trim()

            if (email == "test@test.com" && password == "test123"){
                findNavController().navigate(Login2FragmentDirections.actionLogin2FragmentToMyProfileFragment())
            }else{
                Toast.makeText(context, "Istifadeci movcud deyil", Toast.LENGTH_LONG).show()
            }
        }

    }

}