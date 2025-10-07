package com.example.mafia.services.audio

import androidx.annotation.RawRes
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AudioViewModel @Inject constructor(
    private val audioManager: AudioManager
) : ViewModel() {
    fun playSound(@RawRes soundRes: Int) {
        audioManager.playSound(soundRes)
    }

    fun playMusic(@RawRes musicRes: Int) {
        audioManager.playMusic(musicRes)
    }
}