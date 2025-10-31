package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quiz.databinding.ActivityPlayBinding

class PlayActivity : AppCompatActivity() {
    private val  viewModel: PlayViewModel by viewModels ()
    lateinit var binding: ActivityPlayBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showCurrentQuestion()

        with(binding){
            nxtBtn.setOnClickListener {
                val selectedIndex = binding.radioGroup.indexOfChild(
                    findViewById(
                        binding.radioGroup.checkedRadioButtonId
                    )
                )
                if(selectedIndex!= -1){
                    viewModel.checkAnswer(selectedIndex)
                    setnextquestion()
                }else{
                    Toast.makeText(this@PlayActivity, "Warning You Must Select An Option!", Toast.LENGTH_LONG).show()
                }



            }
        }
    }
    private fun showCurrentQuestion() {
        val currentQuiz = viewModel.getCurrentQuestion()


        binding.questionTV.text = currentQuiz.question
        binding.option1.text = currentQuiz.options[0]
        binding.option2.text = currentQuiz.options[1]
        binding.option3.text = currentQuiz.options[2]
        binding.option4.text = currentQuiz.options[3]

    binding.radioGroup.clearCheck()
    }
    private fun setnextquestion() {

        val nextQuestion =  viewModel.setNextQuestion()

        if (nextQuestion != null){
            showCurrentQuestion()
        }else{
            val reslutIntent = Intent(this@PlayActivity, ResultActivity::class.java)
            reslutIntent.putExtra("score", viewModel.getscore())

            startActivity(reslutIntent)
            finish()
        }

    }
}