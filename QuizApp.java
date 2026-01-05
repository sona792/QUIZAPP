import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

public class QuizApp extends JFrame implements ActionListener {

    // Fixed questions
    String[] fixedQuestions = {
            " Which data type is used to store decimal values?",
            " Who invented Java Programming?",
            " Which loop runs at least once?",
            " Which keyword is used to inherit a class?",
            " What is JVM?",
            " Which method is the entry point of Java?",
            " Which operator is used for comparison?",
            " Which package contains Swing controls?",
            " Which data type stores true/false?",
            " Java is _________ language?"
    };

    String[][] fixedOptions = {
            {"int", "float", "char", "byte"},
            {"James Gosling", "Dennis Ritchie", "Guido Van Rossum", "Bjarne Stroustrup"},
            {"for", "while", "do-while", "if"},
            {"import", "extends", "implements", "super"},
            {"Java Virtual Machine", "Java Visual Machine", "Just Virtual Module", "Java Variable Manager"},
            {"execute()", "start()", "main()", "run()"},
            {"=", "==", "!=", "<>"},
            {"java.util", "java.swing", "javax.swing", "java.awt"},
            {"int", "boolean", "char", "long"},
            {"high-level", "low-level", "machine", "binary"}
    };

    String[] fixedAnswers = {
            "float",
            "James Gosling",
            "do-while",
            "extends",
            "Java Virtual Machine",
            "main()",
            "==",
            "javax.swing",
            "boolean",
            "high-level"
    };

    // Extra random questions
    String[] extraQuestions = {
            "Which company developed Java?",
            "Which method can be used to find the length of an array?",
            "Which keyword is used to create a constant in Java?",
            "What does OOP stand for?",
            "Which method is used to start a thread?"
    };

    String[][] extraOptions = {
            {"Sun Microsystems", "Microsoft", "Apple", "Google"},
            {"length()", "size()", "len()", "count()"},
            {"final", "const", "static", "constant"},
            {"Object-Oriented Programming", "Optional Output Program", "Open Operating Procedure", "Official Object Plan"},
            {"run()", "start()", "execute()", "init()"}
    };

    String[] extraAnswers = {
            "Sun Microsystems",
            "length()",
            "final",
            "Object-Oriented Programming",
            "start()"
    };

    // Combined questions
    ArrayList<String> questionsList = new ArrayList<>();
    ArrayList<String[]> optionsList = new ArrayList<>();
    ArrayList<String> answersList = new ArrayList<>();

    int index = 0;
    int score = 0;

    JLabel questionLabel, timerLabel, progressLabel;
    JRadioButton optA, optB, optC, optD;
    JButton nextButton;
    ButtonGroup group;

    int time = 30; // 30 sec per question
   javax.swing.Timer timer;

    String username;

    public QuizApp() {

        // --- Combine fixed + extra questions and shuffle ---
        for (int i = 0; i < fixedQuestions.length; i++) {
            questionsList.add(fixedQuestions[i]);
            optionsList.add(fixedOptions[i]);
            answersList.add(fixedAnswers[i]);
        }

        for (int i = 0; i < extraQuestions.length; i++) {
            questionsList.add(extraQuestions[i]);
            optionsList.add(extraOptions[i]);
            answersList.add(extraAnswers[i]);
        }

        // Shuffle questions
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < questionsList.size(); i++) indices.add(i);
        Collections.shuffle(indices);

        ArrayList<String> shuffledQuestions = new ArrayList<>();
        ArrayList<String[]> shuffledOptions = new ArrayList<>();
        ArrayList<String> shuffledAnswers = new ArrayList<>();

        for (int i : indices) {
            shuffledQuestions.add(questionsList.get(i));
            shuffledOptions.add(optionsList.get(i));
            shuffledAnswers.add(answersList.get(i));
        }

        questionsList = shuffledQuestions;
        optionsList = shuffledOptions;
        answersList = shuffledAnswers;

        // --- Login screen ---
        username = JOptionPane.showInputDialog(this, "Enter your name:");
        if (username == null || username.trim().isEmpty()) username = "Player";

        JOptionPane.showMessageDialog(this, "Welcome " + username + "!\nYou have 30 seconds per question. Good luck!");

        // --- Main quiz window ---
        setTitle("MCQ Quiz - " + username);
        setSize(650, 400);
        setLayout(new GridLayout(8, 1));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        timerLabel = new JLabel("Time Left: 30 sec", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        add(timerLabel);

        progressLabel = new JLabel("Question 1 of " + questionsList.size(), SwingConstants.CENTER);
        progressLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(progressLabel);

        questionLabel = new JLabel("Question appears here", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel);

        optA = new JRadioButton();
        optB = new JRadioButton();
        optC = new JRadioButton();
        optD = new JRadioButton();

        group = new ButtonGroup();
        group.add(optA);
        group.add(optB);
        group.add(optC);
        group.add(optD);

        add(optA);
        add(optB);
        add(optC);
        add(optD);

        nextButton = new JButton("Next");
        nextButton.addActionListener(this);
        add(nextButton);

        timer = new javax.swing.Timer(1000, e -> {
            time--;
            timerLabel.setText("Time Left: " + time + " sec");

            if (time == 0) {
                index++;
                loadQuestion();
            }
        });

        timer.start();
        loadQuestion();

        setVisible(true);
    }

    public void loadQuestion() {
        if (index == questionsList.size()) {
            timer.stop();
            showResult();
            return;
        }

        time = 30;
        group.clearSelection();

        questionLabel.setText("Question " + (index + 1) + ": " + questionsList.get(index));
        String[] opts = optionsList.get(index);
        optA.setText(opts[0]);
        optB.setText(opts[1]);
        optC.setText(opts[2]);
        optD.setText(opts[3]);

        progressLabel.setText("Question " + (index + 1) + " of " + questionsList.size());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timer.stop();

        String selected = null;

        if (optA.isSelected()) selected = optA.getText();
        else if (optB.isSelected()) selected = optB.getText();
        else if (optC.isSelected()) selected = optC.getText();
        else if (optD.isSelected()) selected = optD.getText();

        if (selected != null && selected.equals(answersList.get(index))) {
            score++;
        }

        index++;
        timer.start();
        loadQuestion();
    }

    public void showResult() {
        JFrame resultFrame = new JFrame("Scorecard");
        resultFrame.setSize(400, 300);
        resultFrame.setLayout(new GridLayout(5, 1));

        JLabel title = new JLabel("Quiz Completed!", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel nameLabel = new JLabel("Player: " + username, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel scoreLabel = new JLabel("Your Score: " + score + "/" + questionsList.size(), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(Color.BLUE);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> System.exit(0));

        resultFrame.add(title);
        resultFrame.add(nameLabel);
        resultFrame.add(scoreLabel);
        resultFrame.add(new JLabel("Thank you for playing!", SwingConstants.CENTER));
        resultFrame.add(closeBtn);

        resultFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
