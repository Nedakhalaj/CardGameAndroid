**High-Low Card Game**

A simple High-Low card game built with Kotlin, Android, and MVVM architecture. Players guess if the next card is higher or lower than the current card. The game keeps score and shows results at the end.

**Features**

3 Fragments:

1.StartFragment: Game introduction and start button

2.GameFragment: Main game interface with card deck and score

3.ResultFragment: Displays final score

**MVVM Architecture:**

Shared GameViewModel for game state (score, current card, rounds)

LiveData updates UI automatically

RecyclerView: Horizontal card deck display

**Automatic Game Over Detection:**

Ends after 13 rounds

Navigates to result screen

**Clean Code Structure:**

One ViewModel

One RecyclerView Adapter

Fragments separated for clarity

**Screenshots**

![Screenshot](https://github.com/user-attachments/assets/e87570ac-de54-4b58-847e-01f3f55fa9ef)


**How to Play**

Press Start to begin the game

Guess Higher or Lower for each card

Watch your score update automatically

After 13 rounds, see your final score

**Tech Stack**

Kotlin

Android Studio

MVVM Architecture

LiveData & ViewModel

RecyclerView

**Installation**

1.Clone the repository:

git clone https://github.com/YourUsername/HighLowCardGame.git


2.Open the project in Android Studio

3.Build and run on an Android device or emulator

**Future Improvements**

Add animations for card flipping

Add sound effects

Make the number of rounds configurable

Add themes for cards
