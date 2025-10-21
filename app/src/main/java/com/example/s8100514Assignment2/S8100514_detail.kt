package com.example.s8100514Assignment2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.navigation.fragment.findNavController
import com.google.android.material.appbar.MaterialToolbar
import dagger.hilt.android.AndroidEntryPoint


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [s8100514_profile.newInstance] factory method to
 * create an instance of this fragment.
 */
@AndroidEntryPoint
class s8100514_detail : Fragment() {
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
        return inflater.inflate(R.layout.fragment_s8100514_detail, container, false)
    }

    private val ARG_DESCRIPTION_TEXT = "descriptionText"

    private lateinit var detailToolbar: MaterialToolbar
    private lateinit var descriptionTextView: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        detailToolbar = view.findViewById(R.id.toolbar)
        descriptionTextView = view.findViewById(R.id.textDescription)

        returnToHome()
        displayDescription()
    }

    private fun returnToHome(){
        detailToolbar.setNavigationIcon(R.drawable.back_page)
        detailToolbar.setNavigationOnClickListener {
            findNavController().navigate(R.id.action_s8100514_detail_to_s8100514_dash_board)
        }
    }

    private fun displayDescription(){
        val descriptionText = arguments?.getString(ARG_DESCRIPTION_TEXT)
        if (descriptionText != null){
            descriptionTextView.text = descriptionText
        }else{
            //descriptionTextView.text = "No description for this item. To have more information please search wikipedia or ask chat GPT. i am not know. However, i knows that you no supposed to read this line"
            descriptionTextView.text = "No description for this item."
        }
    }



    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment s8100514_profile.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            s8100514_detail().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}