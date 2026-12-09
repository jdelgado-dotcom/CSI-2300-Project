/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courseproject;

/**
 *
 * @author josde
 */

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

// Stores questions, calculates the score, and saves questions.
public class QuizStorage {
    private final String FILE_NAME = "questions.txt";
    private QuestionStuff[] questions;

    // Loads saved questions or creates the starting questions.
    public QuizStorage() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            loadQuestions(file);
        } else {
            questions = new QuestionStuff[3];
            questions[0] = new MultipleChoiceQuestion(
                    "What is 4 * 10?", "40", "30", "50", "A");
            questions[1] = new MultipleChoiceQuestion(
                    "Which is not a fish?", "Tuna", "Shark", "Narwhal", "C");
            questions[2] = new MultipleChoiceQuestion(
                    "What is 5 + 5?", "5", "10", "15", "B");
            saveQuestions(questions);
        }
    }

    public int getQuestionCount() {
        return questions.length;
    }

    public QuestionStuff getQuestion(int index) {
        return questions[index];
    }

    // Creates an array with one extra position for a new question.
    private QuestionStuff[] appendQuestion(QuestionStuff question) {
        QuestionStuff[] temp = new QuestionStuff[questions.length + 1];
        for (int i = 0; i < questions.length; i++) {
            temp[i] = questions[i];
        }
        temp[questions.length] = question;
        return temp;
    }

    // Adds a new question and saves the updated array.
    public void addQuestion(QuestionStuff question) throws IOException {
        QuestionStuff[] temp = appendQuestion(question);
        saveQuestions(temp);
        questions = temp;
    }

    // Replaces an existing question and saves the updated array.
    public void changeQuestion(int index, QuestionStuff question) throws IOException {
        QuestionStuff[] temp = new QuestionStuff[questions.length];
        for (int i = 0; i < questions.length; i++) {
            temp[i] = questions[i];
        }
        temp[index] = question;
        saveQuestions(temp);
        questions = temp;
    }

    // Copies all questions except the one being deleted.
    public void deleteQuestion(int index) throws IOException {
        if (index >= 0 && index < questions.length) {
            QuestionStuff[] temp = new QuestionStuff[questions.length - 1];
            int newIndex = 0;
            for (int i = 0; i < questions.length; i++) {
                if (i != index) {
                    temp[newIndex] = questions[i];
                    newIndex++;
                }
            }
            saveQuestions(temp);
            questions = temp;
        }
    }

    // Recursively counts the correct answers, one question at a time.
    public int countCorrect(String[] answers, int index) {
        if (index == questions.length) {
            return 0;
        } else if (questions[index].isCorrect(answers[index])) {
            return 1 + countCorrect(answers, index + 1);
        } else {
            return countCorrect(answers, index + 1);
        }
    }

    // Writes five lines for each question to the save file.
    private void saveQuestions(QuestionStuff[] list) throws IOException {
        PrintWriter outFile = new PrintWriter(FILE_NAME);
        for (int i = 0; i < list.length; i++) {
            outFile.println(list[i].getQuestion());
            outFile.println(list[i].getOption(0));
            outFile.println(list[i].getOption(1));
            outFile.println(list[i].getOption(2));
            outFile.println(list[i].getCorrectAnswer());
        }
        outFile.close();
        if (outFile.checkError()) {
            throw new IOException("Could not save questions.");
        }
    }

    // Reads the questions in the same order they were saved.
    private void loadQuestions(File file) throws IOException {
        questions = new QuestionStuff[0];
        Scanner scan = new Scanner(file);
        try {
            while (scan.hasNextLine()) {
                String question = readLine(scan);
                String optionA = readLine(scan);
                String optionB = readLine(scan);
                String optionC = readLine(scan);
                String correct = readLine(scan);
                if (!correct.equals("A") && !correct.equals("B")
                        && !correct.equals("C")) {
                    throw new IOException("Correct answer must be A, B, or C.");
                }
                QuestionStuff saved = new MultipleChoiceQuestion(
                        question, optionA, optionB, optionC, correct);
                questions = appendQuestion(saved);
            }
            if (scan.ioException() != null) {
                throw scan.ioException();
            }
        } finally {
            scan.close();
        }
    }

    // Prevents an incomplete or blank saved question from being loaded.
    private String readLine(Scanner scan) throws IOException {
        if (!scan.hasNextLine()) {
            throw new IOException("Incomplete saved question.");
        }
        String line = scan.nextLine();
        if (line.trim().equals("")) {
            throw new IOException("A saved question has a blank field.");
        }
        return line;
    }
}