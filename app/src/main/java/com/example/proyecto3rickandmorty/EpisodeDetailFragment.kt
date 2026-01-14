package com.example.proyecto3rickandmorty

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.proyecto3rickandmorty.databinding.FragmentEpisodeDetailBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class EpisodeDetailFragment : Fragment() {

    private var _binding: FragmentEpisodeDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var episode: EpisodeApi
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private var ignoreSwitchCallback = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val args = requireArguments()
        episode = EpisodeApi(
            id = args.getInt("id"),
            name = args.getString("name") ?: "",
            episode = args.getString("episode") ?: "",
            air_date = args.getString("air_date") ?: "",
            characters = args.getStringArrayList("characters") ?: emptyList()
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEpisodeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvEpisodeName.text = episode.name
        binding.tvEpisodeCode.text = episode.episode
        binding.tvEpisodeDate.text = formatDate(episode.air_date)

        binding.tvCharacters.text = ""
        loadCharacters()

        binding.switchViewed.setOnCheckedChangeListener { _, isChecked ->
            if (ignoreSwitchCallback) return@setOnCheckedChangeListener
            if (isChecked) saveEpisode() else removeEpisode()
        }

        loadViewedState()
    }

    private fun loadCharacters() {
        episode.characters.forEach { url ->
            val id = url.substringAfterLast("/").toIntOrNull() ?: return@forEach

            RetrofitClient.api.getCharacter(id)
                .enqueue(object : Callback<CharacterApi> {
                    override fun onResponse(
                        call: Call<CharacterApi>,
                        response: Response<CharacterApi>
                    ) {
                        response.body()?.let {
                            binding.tvCharacters.append(it.name + "\n")
                        }
                    }

                    override fun onFailure(call: Call<CharacterApi>, t: Throwable) {}
                })
        }
    }

    private fun loadViewedState() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(uid)
            .collection("episodes")
            .document(episode.episode)
            .get()
            .addOnSuccessListener {
                ignoreSwitchCallback = true
                binding.switchViewed.isChecked = it.exists()
                ignoreSwitchCallback = false
            }
    }

    private fun saveEpisode() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(uid)
            .collection("episodes")
            .document(episode.episode)
            .set(
                Episode(
                    episode.name,
                    episode.episode,
                    episode.air_date,
                    episode.characters,
                    true
                )
            )
    }

    private fun removeEpisode() {
        val uid = auth.currentUser?.uid ?: return

        firestore.collection("users")
            .document(uid)
            .collection("episodes")
            .document(episode.episode)
            .delete()
    }

    private fun formatDate(date: String): String {
        return try {
            val apiFormat = SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH)
            val parsed = apiFormat.parse(date)
            val localFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            localFormat.format(parsed!!)
        } catch (e: Exception) {
            date
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
