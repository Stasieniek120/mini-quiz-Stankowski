package com.example.miniquiz;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.miniquiz.R;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    TextView txtTitle, txtQuestion, txtScore;
    Button btnStart, btnA, btnB, btnC, btnReset;

    ArrayList<Question> questions = new ArrayList<>();
    ArrayList<Question> quizQuestions = new ArrayList<>();

    int index = 0;
    int score = 0;
    boolean quizRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTitle = findViewById(R.id.txtTitle);
        txtQuestion = findViewById(R.id.txtQuestion);
        txtScore = findViewById(R.id.txtScore);

        btnStart = findViewById(R.id.btnStart);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnReset = findViewById(R.id.btnReset);

        loadQuestions();

        btnStart.setOnClickListener(v -> startQuiz());

        btnA.setOnClickListener(v -> checkAnswer(btnA.getText().toString()));
        btnB.setOnClickListener(v -> checkAnswer(btnB.getText().toString()));
        btnC.setOnClickListener(v -> checkAnswer(btnC.getText().toString()));

        btnReset.setOnClickListener(v -> resetQuiz());
    }

    class Question {
        String question;
        String a;
        String b;
        String c;
        String correct;
        Question(String question, String a, String b, String c, String correct) {
            this.question = question;
            this.a = a;
            this.b = b;
            this.c = c;
            this.correct = correct;
        }
    }

    private void loadQuestions() {
        questions.add(new Question("Ile złotych piłek ma Robert Lewandowski?", "2", "1", "0", "0"));
        questions.add(new Question("Dla jakiej reprezentacji gra Cristiano Ronaldo?", "Argentyna", "Portugalia", "Hiszpania", "Portugalia"));
        questions.add(new Question("Z ilu metrów wykonywany jest rzut karny?", "11", "16", "5", "11"));
        questions.add(new Question("Na boisku z numerem 1:", "Obrońca", "Bramkarz", "Napastnik", "Bramkarz"));
        questions.add(new Question("Zwycięzca mundialu 2018:", "Francja", "Argentyna", "Hiszpania", "Francja"));
        questions.add(new Question("Z jakim numerem na koszulce gra Lionel Messi?", "7", "8", "10", "10"));
        questions.add(new Question("Ile bramek w lidze strzelił Robert Lewandowski w swoim najlepszym sezonie, bijąc tym samym rekord Gerda Mullera?", "38", "41", "67", "41"));
    }

    private void startQuiz() {
        quizRunning = true;
        index = 0;
        score = 0;
        txtScore.setText("Wynik: 0");

        quizQuestions.clear();
        Collections.shuffle(questions);
        for (int i = 0; i < 5; i++) quizQuestions.add(questions.get(i));

        btnStart.setVisibility(View.GONE);
        showNextQuestion();
    }

    private void showNextQuestion() {
        Question q = quizQuestions.get(index);

        txtQuestion.setText(q.question);
        btnA.setText(q.a);
        btnB.setText(q.b);
        btnC.setText(q.c);

        txtQuestion.setVisibility(View.VISIBLE);
        btnA.setVisibility(View.VISIBLE);
        btnB.setVisibility(View.VISIBLE);
        btnC.setVisibility(View.VISIBLE);
    }

    private void checkAnswer(String selected) {
        if (!quizRunning) return;

        Question q = quizQuestions.get(index);

        if (selected.equals(q.correct)) {
            score++;
            txtScore.setText("Wynik: " + score);
        }

        index++;

        if (index >= quizQuestions.size()) {
            quizRunning = false;
            Toast.makeText(this,
                    "Koniec quizu! Twój wynik: " + score + " / 5",
                    Toast.LENGTH_LONG).show();
            return;
        }

        showNextQuestion();
    }

    private void resetQuiz() {
        quizRunning = false;
        score = 0;
        txtScore.setText("Wynik: 0");

        btnStart.setVisibility(View.VISIBLE);

        txtQuestion.setVisibility(View.GONE);
        btnA.setVisibility(View.GONE);
        btnB.setVisibility(View.GONE);
        btnC.setVisibility(View.GONE);
    }
}
