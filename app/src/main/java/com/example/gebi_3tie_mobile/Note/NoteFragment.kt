package com.example.gebi_3tie_mobile.Note

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gebi_3tie_mobile.Home.Data.AppDatabase
import com.example.gebi_3tie_mobile.Home.Data.entity.NoteEntity
import com.example.gebi_3tie_mobile.R
import com.example.gebi_3tie_mobile.databinding.FragmentHomeBinding
import com.example.gebi_3tie_mobile.databinding.FragmentMoreBinding
import com.example.gebi_3tie_mobile.databinding.FragmentNoteBinding
import kotlinx.coroutines.launch


class NoteFragment : Fragment() {

    private var _binding: FragmentNoteBinding? = null
    private val binding get() = _binding!!

    /** Variabel database & Adapter **/
    private lateinit var adapter: NoteAdapter
    private lateinit var db: AppDatabase
    private val notes = mutableListOf<NoteEntity>()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNoteBinding.inflate(
            inflater,
            container,
            false
        )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(requireContext(), NoteFormActivity::class.java))
        }
        db = AppDatabase.getInstance(requireContext())
        adapter = NoteAdapter(notes)

        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = adapter
        fetchNotes()


    }
    private fun fetchNotes() {
        lifecycleScope.launch {
            val data = db.noteDao().getAll() //pemanggilan query
            notes.clear()
            notes.addAll(data)
            adapter.notifyDataSetChanged()
        }
        override fun onResume() {
            super.onResume()
            fetchNotes()
    }
    }

}