package com.cn.calcnova487.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.cn.calcnova487.R
import com.cn.calcnova487.adapter.HistoryAdapter
import com.cn.calcnova487.databinding.FragmentHistoryBinding
import com.cn.calcnova487.viewmodel.HistoryViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: HistoryAdapter

    private lateinit var historyViewModel: HistoryViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        setupViewModel()

        setupClickListeners()
    }


    /**
     * RecyclerView
     */
    private fun setupRecyclerView() {

        adapter = HistoryAdapter(
            mutableListOf()
        )

        binding.recyclerHistory.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerHistory.adapter = adapter
    }

    /**
     * ViewModel
     */
    private fun setupViewModel() {

        historyViewModel =
            ViewModelProvider(this)[HistoryViewModel::class.java]

        historyViewModel.history.observe(viewLifecycleOwner) {

            adapter.submitList(it)

            if (it.isEmpty()) {

                binding.layoutEmpty.visibility = View.VISIBLE

                binding.recyclerHistory.visibility = View.GONE

            } else {

                binding.layoutEmpty.visibility = View.GONE

                binding.recyclerHistory.visibility = View.VISIBLE
            }
        }

    }

    /**
     * Click Listeners
     */
    private fun setupClickListeners() {

        binding.btnDeleteAll.setOnClickListener {

            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Clear History")
                .setMessage("Delete all calculations?")
                .setPositiveButton("Delete") { _, _ ->
                    historyViewModel.deleteAll()
                }
                .setNegativeButton("Cancel", null)
                .show()

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }

}