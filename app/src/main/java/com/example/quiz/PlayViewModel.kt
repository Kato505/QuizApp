package com.example.quiz

import androidx.lifecycle.ViewModel

class PlayViewModel : ViewModel(){
   private val quizList = localDataClass.questions
    var currentIndex = 0
    private var score = 0



    fun getCurrentQuestion(): dataclass{

        return quizList[currentIndex]
    }

    fun setNextQuestion(): dataclass?{
        currentIndex++

        return if (currentIndex <quizList.size){
            quizList[currentIndex]

        }else{
            null
        }



    }

    fun checkAnswer(selectedIndex: Int){
        val currentquiz = quizList[currentIndex]

        if(selectedIndex == currentquiz.correctAnswerIndex){
            score+=2
        }else{
            score--
        }
    }

    fun getscore(): Int{
        return score
    }

}