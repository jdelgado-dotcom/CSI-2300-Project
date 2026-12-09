/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.courseproject;

import java.io.IOException;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

// Creates the JavaFX window and handles everything the user clicks.
public class QuizMakerDisplay extends Application {
    
    // Stores the quiz and the current JavaFX screen.
    private QuizStorage quiz;
    private Stage mainStage;
    private VBox pane;
    // Keeps track of the question being displayed and the user's answers.
    private int currentQuestion;
    private String[] answers;
    private int editQuestion; // -1 means we are adding a new question.
    private boolean questionAnswered; // Remembers if the current question has been answered.

    // Buttons and text that are updated while taking the quiz.
    private Button answerOneButton, answerTwoButton, answerThreeButton;
    private Text result;

    // Text boxes and a message used when adding or editing a question.
    private TextField questionField, answerAField, answerBField, answerCField, correctField;
    private Text message;

    // Displays the application window when JavaFX starts.
    @Override
    public void start(Stage primaryStage) {
        mainStage = primaryStage;
        mainStage.setTitle("Simple Quiz App");

        // Loads the saved questions when the program starts.
        try {
            quiz = new QuizStorage();
            showHome(null);
        } catch (IOException exception) {
            // Does not replace a saved file that could not be read.
            makePane();
            Text error = new Text("Unable to load or create questions.txt.\n"
                    + exception.getMessage() + "\nCheck the file and restart the program.");
            pane.getChildren().addAll(error);
        }

        mainStage.show();
    }

    // Makes a new layout whenever the program switches screens.
    private void makePane() {
        pane = new VBox();
        pane.setAlignment(Pos.CENTER);
        pane.setSpacing(8);
        pane.setPadding(new Insets(15));
        pane.setStyle("-fx-background-color: white;");
        Scene scene = new Scene(pane, 550, 580);
        mainStage.setScene(scene);
    }

    // Shows the main menu, with a button for each main feature.    
    public void showHome(ActionEvent event) {
        makePane();

        Text title = new Text("Simple Quiz App");
        Button takeButton = new Button("Take Quiz");
        Button addButton = new Button("Add Question");
        Button editButton = new Button("Edit Questions");

        // Each button opens a different part of the program.
        takeButton.setOnAction(this::startQuiz);
        addButton.setOnAction(this::showAddForm);
        editButton.setOnAction(this::showEditForm);

        pane.getChildren().addAll(title, takeButton, addButton, editButton);
    }

    // Starts the quiz at question 1 and creates an empty answer array.
    public void startQuiz(ActionEvent event) {
        currentQuestion = 0;
        answers = new String[quiz.getQuestionCount()];
        if (quiz.getQuestionCount() == 0) {
            showEmptyQuiz();
        } else {
            showQuestion();
        }
    }

    // Displays the current multiple-choice question.
    private void showQuestion() {
        if (currentQuestion >= quiz.getQuestionCount()) {
            // When there are no questions left, show the final score.
            showResults();
        } else {
            makePane();
            questionAnswered = false;

            // Get the current question from the list.
            QuestionStuff question = quiz.getQuestion(currentQuestion);
            Text numberText = new Text("Question " + (currentQuestion + 1)
                    + " of " + quiz.getQuestionCount());
            Text questionText = new Text(question.getQuestion());
            questionText.setWrappingWidth(500);

            // Make a button for each answer choice.
            answerOneButton = new Button("A: " + question.getOption(0));
            answerTwoButton = new Button("B: " + question.getOption(1));
            answerThreeButton = new Button("C: " + question.getOption(2));
            answerOneButton.setWrapText(true);
            answerTwoButton.setWrapText(true);
            answerThreeButton.setWrapText(true);
            answerOneButton.setMaxWidth(500);
            answerTwoButton.setMaxWidth(500);
            answerThreeButton.setMaxWidth(500);
            answerOneButton.setOnAction(this::checkAnswer);
            answerTwoButton.setOnAction(this::checkAnswer);
            answerThreeButton.setOnAction(this::checkAnswer);

            result = new Text("Choose an answer.");
            Button nextButton = new Button("Next Question");
            nextButton.setOnAction(this::nextQuestion);
            Button homeButton = new Button("Main Menu");
            homeButton.setOnAction(this::showHome);

            pane.getChildren().addAll(numberText, questionText, answerOneButton,
                    answerTwoButton, answerThreeButton, result, nextButton, homeButton);
        }
    }

    // Checks one answer per question. Later button clicks are ignored.
    public void checkAnswer(ActionEvent event) {
        if (!questionAnswered) {
            // Find out which answer button the user clicked.
            String answer;
            if (event.getSource() == answerOneButton) {
                answer = "A";
            } else if (event.getSource() == answerTwoButton) {
                answer = "B";
            } else {
                answer = "C";
            }

            // Calls the child class method through a parent class reference.
            QuestionStuff question = quiz.getQuestion(currentQuestion);
            boolean correct = question.isCorrect(answer);
            answers[currentQuestion] = answer;
            if (correct) {
                result.setText("Correct!");
            } else {
                result.setText("Incorrect. Correct answer: "
                        + question.getCorrectAnswer());
            }

            // Stop the same question from being counted again.
            questionAnswered = true;
        }
    }

    // Moves forward only if the user has answered the current question.
    public void nextQuestion(ActionEvent event) {
        if (questionAnswered) {
            currentQuestion++;
            showQuestion();
        } else {
            result.setText("Please choose an answer first.");
        }
    }

    // Shows the user's score when the quiz is finished.
    private void showResults() {
        makePane();
        Text finished = new Text("Quiz Finished!");
        Text total = new Text("Your score: " + quiz.countCorrect(answers, 0) + " / " + quiz.getQuestionCount());
        Button homeButton = new Button("Main Menu");
        homeButton.setOnAction(this::showHome);
        pane.getChildren().addAll(finished, total, homeButton);
    }

    // Opens a blank question form; -1 means this is a new question.
    public void showAddForm(ActionEvent event) {
        editQuestion = -1;
        showQuestionForm();
    }

    // Opens the first saved question for editing if any questions exist.
    public void showEditForm(ActionEvent event) {
        if (quiz.getQuestionCount() > 0) {
            editQuestion = 0;
            showQuestionForm();
        } else {
            showEmptyQuiz();
        }
    }

    // Shows a message when there are no questions left.
    private void showEmptyQuiz() {
        makePane();
        Text emptyMessage = new Text("No questions available. Add a question first.");
        Button addButton = new Button("Add Question");
        addButton.setOnAction(this::showAddForm);
        Button homeButton = new Button("Main Menu");
        homeButton.setOnAction(this::showHome);
        pane.getChildren().addAll(emptyMessage, addButton, homeButton);
    }

    // One form is used for adding and editing questions.
    private void showQuestionForm() {
        makePane();

        // Choose a title based on whether we are adding or editing.
        boolean isEditing = editQuestion >= 0;
        Text title;
        if (isEditing) {
            title = new Text("Edit Question " + (editQuestion + 1)
                    + " of " + quiz.getQuestionCount());
        } else {
            title = new Text("Add a Question");
        }

        // Creates text fields for the question and answers.
        Text questionLabel = new Text("Question:");
        Text answerALabel = new Text("Answer A:");
        Text answerBLabel = new Text("Answer B:");
        Text answerCLabel = new Text("Answer C:");
        Text correctLabel = new Text("Correct Answer (A, B, or C):");
        questionField = new TextField();
        answerAField = new TextField();
        answerBField = new TextField();
        answerCField = new TextField();
        correctField = new TextField();

        // When editing, fill the boxes with the question's current values.
        if (isEditing) {
            QuestionStuff oldQuestion = quiz.getQuestion(editQuestion);
            questionField.setText(oldQuestion.getQuestion());
            answerAField.setText(oldQuestion.getOption(0));
            answerBField.setText(oldQuestion.getOption(1));
            answerCField.setText(oldQuestion.getOption(2));
            correctField.setText(oldQuestion.getCorrectAnswer());
        }

        // Add Save and Main Menu buttons, plus an area for messages.
        Button saveButton = new Button("Save Question");
        saveButton.setOnAction(this::saveQuestion);
        Button homeButton = new Button("Main Menu");
        homeButton.setOnAction(this::showHome);
        message = new Text("");

        HBox actions = new HBox(saveButton);
        actions.setAlignment(Pos.CENTER);
        actions.setSpacing(10);

        // Adds a delete button only when editing a saved question.
        if (isEditing) {
            Button deleteButton = new Button("Delete Question");
            deleteButton.setOnAction(this::deleteQuestion);
            actions.getChildren().addAll(deleteButton);
        }

        pane.getChildren().addAll(title, questionLabel, questionField,
                answerALabel, answerAField, answerBLabel, answerBField,
                answerCLabel, answerCField, correctLabel, correctField,
                actions, message);

        // Shows Previous or Next if another question exists.
        if (isEditing) {
            HBox navigation = new HBox();
            navigation.setAlignment(Pos.CENTER);
            navigation.setSpacing(10);

            if (editQuestion > 0) {
                Button previousButton = new Button("Previous");
                previousButton.setOnAction(this::previousEdit);
                navigation.getChildren().addAll(previousButton);
            }

            if (editQuestion < quiz.getQuestionCount() - 1) {
                Button nextEditButton = new Button("Next");
                nextEditButton.setOnAction(this::nextEdit);
                navigation.getChildren().addAll(nextEditButton);
            }

            pane.getChildren().addAll(navigation);
        }

        pane.getChildren().addAll(homeButton);
    }

    // Reads the fields and adds a new question or changes an old one.
    public void saveQuestion(ActionEvent event) {
        String questionText = questionField.getText().trim();
        String optionA = answerAField.getText().trim();
        String optionB = answerBField.getText().trim();
        String optionC = answerCField.getText().trim();
        // Removes extra spaces and accepts lowercase answer letters.
        String correct = correctField.getText().trim().toUpperCase();

        // Checks that every field has valid information.
        if (questionText.equals("") || optionA.equals("") || optionB.equals("")
                || optionC.equals("")) {
            message.setText("Please fill in every question and answer field.");
        } else if (!correct.equals("A") && !correct.equals("B")
                && !correct.equals("C")) {
            message.setText("Correct answer must be A, B, or C.");
        } else {
            // Make a question object with the entered information.
            QuestionStuff newQuestion = new MultipleChoiceQuestion(questionText, optionA,
                    optionB, optionC, correct);

            // Adds or changes a question and saves it to the file.
            try {
                if (editQuestion == -1) {
                    quiz.addQuestion(newQuestion);
                    questionField.setText("");
                    answerAField.setText("");
                    answerBField.setText("");
                    answerCField.setText("");
                    correctField.setText("");
                    message.setText("Question added and saved! You can add another.");
                } else {
                    quiz.changeQuestion(editQuestion, newQuestion);
                    message.setText("Question updated and saved!");
                }
            } catch (IOException exception) {
                message.setText("Unable to save questions. Check questions.txt.");
            }
        }
    }

    // Deletes the current question and updates the editing screen.
    public void deleteQuestion(ActionEvent event) {
        // Deletes and saves the question before changing the screen.
        try {
            quiz.deleteQuestion(editQuestion);
        } catch (IOException exception) {
            message.setText("Unable to save questions. Check questions.txt.");
            return;
        }

        if (quiz.getQuestionCount() == 0) {
            editQuestion = -1;
            showEmptyQuiz();
        } else {
            // Moves to the previous question if the last one was deleted.
            if (editQuestion >= quiz.getQuestionCount()) {
                editQuestion = quiz.getQuestionCount() - 1;
            }
            showQuestionForm();
            message.setText("Question deleted and saved!");
        }
    }

    // Move through the saved questions in edit mode.
    public void previousEdit(ActionEvent event) {
        if (editQuestion > 0) {
            editQuestion--;
            showQuestionForm();
        }
    }

    // Moves forward one saved question while editing.
    public void nextEdit(ActionEvent event) {
        if (editQuestion < quiz.getQuestionCount() - 1) {
            editQuestion++;
            showQuestionForm();
        }
    }

    // Starts the JavaFX program.
    public static void main(String[] args) {
        launch(args);
    }

}
