package com.example.androidwithkotlin.AndroidWithKotlin.VideoView

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityVideoViewBinding

class VideoView : AppCompatActivity() {

    private lateinit var binding: ActivityVideoViewBinding
    private var exoPlayer: ExoPlayer? = null
    private lateinit var videoListAdapter: VideoListAdapter

    private val videoUrls = listOf(
        "https://samplelib.com/mp4/sample-10s-360p.mp4",
        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
        "https://samplelib.com/mp4/sample-10s-360p.mp4",
        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityVideoViewBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupRecyclerView()
        setupPlayer()
    }

    private fun setupRecyclerView() {
        videoListAdapter = VideoListAdapter(videoUrls) { position ->
            exoPlayer?.let { player ->
                player.seekTo(position, 0)
                player.play()
                binding.btnPlay.setText(R.string.pause)
            }
        }
        binding.recyclerViewVideos.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewVideos.adapter = videoListAdapter
    }

    private fun setupPlayer() {
        exoPlayer = ExoPlayer.Builder(this).build().also { player ->
            binding.playerView.player = player
            
            val mediaItems = videoUrls.map { MediaItem.fromUri(it) }
            player.setMediaItems(mediaItems)
            player.prepare()
            player.playWhenReady = true

            player.addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(playbackState: Int) {
                    when (playbackState) {
                        Player.STATE_READY -> {
                            Log.d("VideoView", "Video ready to play")
                            binding.btnPlay.isEnabled = true
                            videoListAdapter.updatePlayingState(player.currentMediaItemIndex, player.isPlaying)
                        }

                        Player.STATE_ENDED -> {
                            if (!player.hasNextMediaItem()) {
                                binding.btnPlay.setText(R.string.play)
                                videoListAdapter.updatePlayingState(player.currentMediaItemIndex, false)
                            }
                        }

                        else -> {}
                    }
                }

                override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                    super.onMediaItemTransition(mediaItem, reason)
                    if (::videoListAdapter.isInitialized) {
                        videoListAdapter.updatePlayingState(player.currentMediaItemIndex, player.isPlaying)
                    }
                }

                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    super.onIsPlayingChanged(isPlaying)
                    if (::videoListAdapter.isInitialized) {
                        videoListAdapter.updatePlayingState(player.currentMediaItemIndex, isPlaying)
                    }
                }

                override fun onPlayerError(error: PlaybackException) {
                    Log.e("VideoView", "ExoPlayer error: ${error.errorCodeName}", error)
                    Toast.makeText(this@VideoView, "Error loading video stream", Toast.LENGTH_SHORT).show()
                }
            })
        }

        binding.btnPlay.setOnClickListener {
            val player = exoPlayer ?: return@setOnClickListener
            if (player.isPlaying) {
                player.pause()
                binding.btnPlay.setText(R.string.play)
                Toast.makeText(this, R.string.paused, Toast.LENGTH_SHORT).show()
            } else {
                player.play()
                binding.btnPlay.setText(R.string.pause)
                Toast.makeText(this, R.string.playing, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        exoPlayer?.release()
        exoPlayer = null
    }
}
