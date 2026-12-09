/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courseproject;

/**
 *
 * @author josde
 */

// Stores the information shared by quiz questions.
public abstract class QuestionStuff {
    private String question;
    private String correctAnswer;

    public QuestionStuff(String question, String correctAnswer) {
        this.question = question;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    // The child class supplies the choices and checks the answer.
    public abstract String getOption(int index);
    public abstract boolean isCorrect(String answer);
}
