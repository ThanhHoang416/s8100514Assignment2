package com.example.s8100514Assignment2

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [s8100514_home.newInstance] factory method to
 * create an instance of this fragment.
 */

@AndroidEntryPoint
class s8100514_dash_board : Fragment() {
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
        return inflater.inflate(R.layout.fragment_s8100514_dash_board, container, false)
    }

    private val viewModel: DashBoardViewModel by viewModels()
    private lateinit var entityAdapter: EntityAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //Log.d("DashboardFragment", "Fragment created")

        recyclerView = view.findViewById(R.id.recyclerView)
        LinearLayoutManager(requireContext())
        progressBar = view.findViewById(R.id.progressBar)

        setupRecyclerView()

        observeDashboardState()
    }

    private fun setupRecyclerView() {
        entityAdapter = EntityAdapter { entity ->
            navigateToDetail(entity)
        }
        recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = entityAdapter
        }
    }

    private fun observeDashboardState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.dashBoardState.collectLatest { state ->
                    renderState(state)

                }
            }
        }
    }

    private fun renderState(state: DashBoardState) {
        when (state) {
            is DashBoardState.Loading -> {
                progressBar.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            }
            is DashBoardState.Idle -> {
                progressBar.visibility = View.GONE
                recyclerView.visibility = View.GONE
            }

            is DashBoardState.Success -> {
                progressBar.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                entityAdapter.submitList(state.data)
            }

            is DashBoardState.Error -> {
                progressBar.visibility = View.GONE
                recyclerView.visibility = View.GONE

                Snackbar.make(
                    requireView(),
                    "Error: ${state.message}",
                            Snackbar.LENGTH_LONG
                ).show()
            }
        }
    }
    fun navigateToDetail(entity: Entity) {
        val bundle = Bundle().apply {
            putString("descriptionText", entity.description)
        }
        findNavController().navigate(
            R.id.action_s8100514_dash_board_to_s8100514_detail,
            bundle
        )
    }








    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment s8100514_home.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            s8100514_dash_board().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}

