package com.example.cardgame

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class GameViewModel: ViewModel() {

    private val _cards = MutableLiveData<List<Card>>()
    val cards: LiveData<List<Card>> get() = _cards

    private val _currentCard = MutableLiveData<Card>()
    val currentCard: LiveData<Card> get() = _currentCard

    private val _round = MutableLiveData(1)
    val round: LiveData<Int> get() = _round

    private val _score = MutableLiveData(0)
    val score: LiveData<Int> get() = _score

    private val _gameFinished = MutableLiveData(false)
    val gameFinished: LiveData<Boolean> get() = _gameFinished
    private var index = 0


    init {
        listCard()
    }

    private fun listCard(){
        val list = listOf(Card(1,R.drawable.spade1),
            Card(2,R.drawable.clubs2),
            Card(3,R.drawable.clubs3),
            Card(4,R.drawable.spade4),
            Card(5,R.drawable.clubs5),
            Card(6,R.drawable.spade6),
            Card(7,R.drawable.clubs7),
            Card(8,R.drawable.diamonds8),
            Card(9,R.drawable.diamonds9),
            Card(10,R.drawable.spade10),
            Card(11,R.drawable.soldier),
            Card(12,R.drawable.queen),
            Card(13,R.drawable.king)).shuffled()

        _cards.value = list
        _currentCard.value = list[0]
        _round.value = 1
        _score.value = 0
        index = 0
        _gameFinished.value = false
    }

    fun nextCard(isHigher: Boolean){
        val deck = _cards.value ?: return //If it's empty → stop.
        if (index + 1 >= deck.size) {
            _gameFinished.value = true
            return
        }

        val next = deck[index + 1]
        val current = deck[index]

        // check guess
        val correct = if (isHigher) next.value > current.value else next.value < current.value
        if (correct) _score.value = (_score.value ?: 0) + 1

        index++
        _currentCard.value = next
        _round.value = index + 1

        if (index + 1 >= deck.size) {
            _gameFinished.value = true
        }
    }

    // Reset the game
    fun resetGame() {
        listCard()
    }


}