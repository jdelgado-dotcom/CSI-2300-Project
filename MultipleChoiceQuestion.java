/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courseproject;

/**
 *
 * @author josde
 */

// Represents a multiple-choice question with three answers.
public class MultipleChoiceQuestion extends QuestionStuff {
    private String[] options;

    public MultipleChoiceQuestion(String question, String optionA,
            String optionB, String optionC, String correctAnswer) {
        super(question, correctAnswer);
        options = new String[3];
        options[0] = optionA;
        options[1] = optionB;
        options[2] = optionC;
    }

    // Returns the choice at the given index.
    @Override
    public String getOption(int index) {
        return options[index];
    }

    // Checks the answer without worrying about uppercase or lowercase.
    @Override
    public boolean isCorrect(String answer) {
        return getCorrectAnswer().equalsIgnoreCase(answer);
    }
}
