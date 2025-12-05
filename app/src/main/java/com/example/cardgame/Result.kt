package com.example.cardgame

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.cardgame.databinding.FragmentResultBinding
import androidx.fragment.app.activityViewModels


class ResultFragment : Fragment() {

    private lateinit var binding: FragmentResultBinding
    private val viewModel: GameViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val score = viewModel.score.value ?: 0
        val resultText = if (score >= 7) "You Win!\n 🏆" else "You Defeat!\n 😩"
        binding.resultText.text = resultText


        val correctGuesses = viewModel.score.value ?: 0
        binding.scoreText.text = "You guessed $correctGuesses out of 13 correctly"

        // Restart button → reset game and go to GameFragment
        binding.btnPlayAgain.setOnClickListener {
            viewModel.resetGame() // resets deck, round, score
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.main, Game())
                .commit()
        }
    }
}