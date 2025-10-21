package com.example.s8100514Assignment2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import javax.inject.Inject
import retrofit2.Retrofit
import retrofit2.Response
import com.example.s8100514Assignment2.LoginViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.viewModels
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.time.delay
import com.example.s8100514Assignment2.LoginState
import com.example.s8100514Assignment2.Repository




// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [s8100514_login.newInstance] factory method to
 * create an instance of this fragment.
 */
@AndroidEntryPoint

class s8100514_login : Fragment() {
    @Inject lateinit var repository: Repository
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_s8100514_login, container, false)
    }


    private val viewModel: LoginViewModel by viewModels()
    private lateinit var usernameInputField: EditText
    private lateinit var passwordInputField: EditText
    private lateinit var loginButtonAction: Button
    private lateinit var statusText: TextView




    override fun onViewCreated(view: View, savedInstanceState: Bundle?){


        usernameInputField = view.findViewById<EditText>(R.id.input_username)
        passwordInputField = view.findViewById<EditText>(R.id.input_password)
        loginButtonAction = view.findViewById<Button>(R.id.login_button)
        statusText = view.findViewById<TextView>(R.id.error_message)




        loginButtonAction.setOnClickListener {
            var username = usernameInputField.text.toString()
            var password = passwordInputField.text.toString()
            statusText.text = ""

            if(username.isEmpty()){
                statusText.text = "Please enter username"
                return@setOnClickListener
            }
            if(password.isEmpty()){
                statusText.text = "Please enter password"
                return@setOnClickListener
            }
            if (username.isEmpty() || password.isEmpty()) {
                statusText.text = "Please enter username and password"
                return@setOnClickListener
            }

            viewModel.Login(username, password)
        }


        lifecycleScope.launch{
            viewModel.loginState.collectLatest{
                state ->
                when (state) {
                    is LoginState.Idle -> statusText.text = ""
                    is LoginState.Success -> {
                        statusText.text = "Login successful"

                        findNavController().navigate(R.id.action_s8100514_login_to_s8100514_dash_board)
                    }
                    is LoginState.Error -> {
                        statusText.text = "Login failed: ${state.message}"
                    }
                }

            }

        }
    }
}

