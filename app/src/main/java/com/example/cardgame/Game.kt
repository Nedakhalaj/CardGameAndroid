package com.example.cardgame

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.cardgame.databinding.FragmentGameBinding
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager


class Game : Fragment() {

    private lateinit var binding: FragmentGameBinding
    private val viewModel: GameViewModel by activityViewModels() //all fragments share one ViewModel
    private lateinit var adapter: CardAdapter

    override fun onCreateView( //Bundle = send values from one fragment/activity to another.
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }



    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = CardAdapter()
        binding.recycler.layoutManager = //how to arrange the items
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recycler.adapter = adapter


        viewModel.currentCard.observe(viewLifecycleOwner) { card ->  //The fragment watches the LiveData
            binding.currentCardImage.setImageResource(card.imageRes)
        }


        viewModel.round.observe(viewLifecycleOwner) { round ->
            binding.roundText.text = "$round out of 13"
            viewModel.gameFinished.observe(viewLifecycleOwner) { finished ->
                if (finished) {
                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.main, ResultFragment())
                        .addToBackStack(null)
                        .commit()
                }


            }

            binding.btnHigher.setOnClickListener { viewModel.nextCard(true) }
            binding.btnLower.setOnClickListener { viewModel.nextCard(false) }
        }
    }
}
