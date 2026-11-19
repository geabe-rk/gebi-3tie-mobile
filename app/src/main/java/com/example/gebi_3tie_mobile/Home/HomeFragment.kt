package com.example.gebi_3tie_mobile.Home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gebi_3tie_mobile.Home.Data.api.CatFactApiClient
import com.example.gebi_3tie_mobile.Home.Data.api.PhotoApiClient
import com.example.gebi_3tie_mobile.Home.pertemuan3.ThirdActivity
import com.example.gebi_3tie_mobile.Home.pertemuan4.FourthActivity
import com.example.gebi_3tie_mobile.Home.pertemuan5.FifthActivity
import com.example.gebi_3tie_mobile.Home.pertemuan6.AuthActivity
import com.example.gebi_3tie_mobile.Home.pertemuan7.SeventhActivity
import com.example.gebi_3tie_mobile.Home.pertemuan10.TenActivity
import com.example.gebi_3tie_mobile.Home.pertemuan11.EleventhActivity
import com.example.gebi_3tie_mobile.Home.photo.PhotoAdapter
import com.example.gebi_3tie_mobile.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Toolbar Home
        (requireActivity() as AppCompatActivity)
            .setSupportActionBar(binding.toolbar)

        (requireActivity() as AppCompatActivity)
            .supportActionBar?.title = "Home"

        // Tombol Pertemuan 3
        binding.btnToThird.setOnClickListener {
            startActivity(
                Intent(requireContext(), ThirdActivity::class.java)
            )
        }

        // Tombol Pertemuan 4
        binding.btnToFourth.setOnClickListener {
            startActivity(
                Intent(requireContext(), FourthActivity::class.java)
            )
        }

        // Tombol Pertemuan 5
        binding.btnToFifth.setOnClickListener {
            startActivity(
                Intent(requireContext(), FifthActivity::class.java)
            )
        }

        // Tombol Pertemuan 7
        binding.btnToSeventh.setOnClickListener {
            startActivity(
                Intent(requireContext(), SeventhActivity::class.java)
            )
        }

        // Tombol Pertemuan 10
        binding.btnToTen.setOnClickListener {
            startActivity(
                Intent(requireContext(), TenActivity::class.java)
            )
        }

        // Tombol Pertemuan 11
        binding.btnToEleventh.setOnClickListener {
            startActivity(
                Intent(requireContext(), EleventhActivity::class.java)
            )
        }
        // Logout
        binding.btnLogout.setOnClickListener {

            val sharedPref = requireContext()
                .getSharedPreferences(
                    "user_pref",
                    Context.MODE_PRIVATE
                )

            sharedPref.edit()
                .putBoolean("isLogin", false)
                .remove("username")
                .apply()

            val intent = Intent(
                requireContext(),
                AuthActivity::class.java
            )

            startActivity(intent)
            requireActivity().finish()
        }

        binding.btnRefresh.setOnClickListener {
            loadCatFact()
        }

        loadCatFact()
        loadPhoto()
    }

    private fun loadCatFact() {
        lifecycleScope.launch {
            try {
                val response = CatFactApiClient.apiService.getCatFact()
                binding.tvCatFact.text = "\"${response.fact}\""
            } catch (e: Exception) {
                binding.tvCatFact.text = "Gagal mengambil fakta kucing."
            }
        }
    }
    private fun loadPhoto() {
        lifecycleScope.launch {
            try {
                val photos = PhotoApiClient.apiService.getPhotos()
                val adapter = PhotoAdapter(photos)
                binding.rvGallery.adapter = adapter

                /** List Tampil Vertical*/
                //binding.rvGallery.layoutManager = LinearLayoutManager(requireContext())

                /** List Tampil Horizontal */
                //binding.rvGallery.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

                /** List Tampil Grid */
                binding.rvGallery.layoutManager = GridLayoutManager(requireContext(), 2)

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

