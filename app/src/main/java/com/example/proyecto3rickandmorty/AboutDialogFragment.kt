package com.example.proyecto3rickandmorty

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class AboutDialogFragment : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        return AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.about_title))
            .setMessage(
                getString(R.string.about_author) + "\n" +
                        getString(R.string.about_version)
            )
            .setPositiveButton(android.R.string.ok, null)
            .create()
    }
}


