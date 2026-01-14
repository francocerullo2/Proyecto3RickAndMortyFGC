package com.example.proyecto3rickandmorty

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyecto3rickandmorty.databinding.FragmentEpisodesBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class EpisodesFragment : Fragment() {

    private var _binding: FragmentEpisodesBinding? = null
    private val binding get() = _binding!!

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private var allEpisodes: List<EpisodeApi> = emptyList()
    private var viewedCodes: Set<String> = emptySet()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEpisodesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerEpisodes.layoutManager = LinearLayoutManager(requireContext())

        loadViewedEpisodes()
        loadEpisodes()

        binding.switchFilter.setOnCheckedChangeListener { _, isChecked ->
            updateList(isChecked)
        }
    }

    private fun loadEpisodes() {
        RetrofitClient.api.getEpisodes().enqueue(object : Callback<EpisodeApiResponse> {
            override fun onResponse(
                call: Call<EpisodeApiResponse>,
                response: Response<EpisodeApiResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    allEpisodes = response.body()!!.results
                    updateList(binding.switchFilter.isChecked)
                }
            }

            override fun onFailure(call: Call<EpisodeApiResponse>, t: Throwable) {}
        })
    }

    private fun loadViewedEpisodes() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(uid)
            .collection("episodes")
            .get()
            .addOnSuccessListener { snapshot ->
                viewedCodes = snapshot.documents.map { it.id }.toSet()
                updateList(binding.switchFilter.isChecked)
            }
    }

    private fun updateList(onlyViewed: Boolean) {
        val list = if (onlyViewed) {
            allEpisodes.filter { viewedCodes.contains(it.episode) }
        } else {
            allEpisodes
        }

        binding.recyclerEpisodes.adapter = EpisodesAdapter(list) { episode ->
            openDetail(episode)
        }
    }

    private fun openDetail(episode: EpisodeApi) {
        val fragment = EpisodeDetailFragment().apply {
            arguments = Bundle().apply {
                putInt("id", episode.id)
                putString("name", episode.name)
                putString("episode", episode.episode)
                putString("air_date", episode.air_date)
                putStringArrayList("characters", ArrayList(episode.characters))
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
