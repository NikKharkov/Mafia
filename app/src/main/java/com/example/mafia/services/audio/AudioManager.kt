package com.example.mafia.services.audio

import android.content.Context
import android.media.MediaPlayer
import android.media.SoundPool
import androidx.annotation.RawRes
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val soundPool = SoundPool.Builder()
        .setMaxStreams(4)
        .build()

    private var mediaPlayer: MediaPlayer? = null

    fun playSound(@RawRes soundRes: Int) {
        val soundId = soundPool.load(context, soundRes, 1)
        soundPool.setOnLoadCompleteListener { _, _, _ ->
            soundPool.play(soundId, 1.0f, 1.0f, 1, 0, 1.0f)
        }
    }

    fun playMusic(@RawRes musicRes: Int) {
        stopMusic()
        mediaPlayer = MediaPlayer.create(context, musicRes)?.apply {
            isLooping = true
            start()
        }
    }

    private fun stopMusic() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}