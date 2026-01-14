package com.example.proyecto3rickandmorty

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.proyecto3rickandmorty.databinding.FragmentStatsBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class StatsFragment : Fragment() {

    private var _binding: FragmentStatsBinding? = null
    private val binding get() = _binding!!

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadStats()
    }

    private fun loadStats() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(uid)
            .collection("episodes")
            .get()
            .addOnSuccessListener { snapshot ->
                val viewedCount = snapshot.size()
                loadTotalEpisodes(viewedCount)
            }
    }

    private fun loadTotalEpisodes(viewedCount: Int) {
        RetrofitClient.api.getEpisodes().enqueue(object : Callback<EpisodeApiResponse> {
            override fun onResponse(
                call: Call<EpisodeApiResponse>,
                response: Response<EpisodeApiResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    val total = response.body()!!.results.size
                    showStats(viewedCount, total)
                }
            }

            override fun onFailure(call: Call<EpisodeApiResponse>, t: Throwable) {}
        })
    }

    private fun showStats(viewed: Int, total: Int) {
        val percent = if (total == 0) 0 else (viewed * 100) / total

        binding.tvCount.text = "Has visto $viewed de $total episodios"
        binding.tvPercent.text = "$percent % completado"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
