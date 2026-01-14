package com.example.proyecto3rickandmorty

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.proyecto3rickandmorty.databinding.ItemEpisodeBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class EpisodesAdapter(
    private val episodes: List<EpisodeApi>,
    private val onEpisodeClick: (EpisodeApi) -> Unit
) : RecyclerView.Adapter<EpisodesAdapter.EpisodeViewHolder>() {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val binding = ItemEpisodeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EpisodeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val episode = episodes[position]

        holder.binding.tvEpisodeName.text = episode.name
        holder.binding.tvEpisodeCode.text = episode.episode
        holder.binding.tvEpisodeDate.text = episode.air_date

        holder.binding.ivViewed.visibility = View.GONE

        val uid = auth.currentUser?.uid
        if (uid != null) {
            firestore.collection("users")
                .document(uid)
                .collection("episodes")
                .document(episode.episode)
                .get()
                .addOnSuccessListener { doc ->
                    if (doc.exists()) {
                        holder.binding.ivViewed.visibility = View.VISIBLE
                    }
                }
        }

        holder.binding.root.setOnClickListener {
            onEpisodeClick(episode)
        }
    }

    override fun getItemCount(): Int = episodes.size

    class EpisodeViewHolder(val binding: ItemEpisodeBinding) :
        RecyclerView.ViewHolder(binding.root)
}


