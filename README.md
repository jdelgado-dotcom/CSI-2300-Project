# CSI-2300-Project

Project Name: Study Quiz Application

Team Name: None

Team Members: Josue Delgado

## Purpose: 

The premise of this program is to make a simple quiz that can be used to study different subjects. Rather than being limited to the questions that the program starts with, the user is able to add, edit, or delete questions based on what they want to study. Each question has three possible answers (A, B, or C), one of which is correct. After the user answers all the questions, the program will display their score.

The questions are saved to a text file called `questions.txt`, so the user doesn't have to input the same information every time they run the program.

## How to Run: 

The program was written in Java and uses JavaFX for its GUI. To run it in NetBeans:

1. Open an existing JavaFX project or create a new JavaFX project with JDK 21 and JavaFX 21 configured. The source files in this repository need a working JavaFX setup.
2. Create the package `com.mycompany.courseproject` under Source Packages, if it doesn't already exist.
3. Copy the four Java files from `src/main/java/com/mycompany/courseproject/` into that package.
4. Run `QuizMakerDisplay.java`, which is the main class of the program (`com.mycompany.courseproject.QuizMakerDisplay`).

## How to Use:

There are three options on the main menu:

- **Take Quiz:** Choose an answer for each question and click Next Question to move on. The program will display the score after the last question.
- **Add Question:** Input a question, three possible answers, and the correct letter. Click Save Question to add it to the end of the quiz.
- **Edit Questions:** Go through the saved questions using Previous and Next. The user can change the information and save it or delete the question altogether.

When the program is first run, it creates three default questions if `questions.txt` doesn't exist. After this, it loads the questions from that file instead. The program saves the questions whenever one is successfully added, edited, or deleted. Run it from the same working directory each time so that it uses the same save file.

## Files in the project

- [Source code](src/main/java/com/mycompany/courseproject/): the four classes that make up the program.
- [User manual](docs/User_Manual.txt): explains how to use the program.
- [Implementation manual](docs/Implementation_Manual.txt): explains how the classes and methods work.
- [UML class diagram](docs/Quiz_UML.mmd): shows the classes, their fields and methods, and their relationships. It can be opened using [Mermaid Live](https://mermaid.live/).
- [Presentation](docs/Simple_Quiz_App_Presentation.pptx): explains the purpose of the program and how the main parts of the code work.

The main concepts used in the program are conditions, loops, Strings, arrays, inheritance, polymorphism, exceptions, recursion, and JavaFX.
