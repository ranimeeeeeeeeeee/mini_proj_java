package quizz;



import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.File;

public class ProfessionalQuizApp extends JFrame {
    private List<PersonalityQuestion> questions = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int totalScore = 0;
    private List<Integer> scoreHistory = new ArrayList<>();

    private JLabel questionLabel, titleLabel, iconLabel;
    private JPanel optionsPanel, cardPanel;
    private ButtonGroup group;
    private JProgressBar progressBar;

    public ProfessionalQuizApp() {
        setTitle("Professional Personality Insight ✨");
        setSize(650, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(250, 250, 252)); 
        setLayout(new BorderLayout());

        loadQuestions();
        initializeUI();
        displayCurrentQuestion();
        
        setVisible(true);
    }

    private void loadQuestions() {
        questions.add(new PersonalityQuestion("Your daily organization:", Arrays.asList("I plan everything in advance", "I have a global idea", "I improvise"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Facing an important decision:", Arrays.asList("I analyze a lot", "I think a bit then act", "I decide quickly"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("In a group:", Arrays.asList("I speak easily", "I participate a bit", "I prefer to listen"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("In front of a problem:", Arrays.asList("I stay calm", "I stress a bit", "I panic"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Innovation and new things:", Arrays.asList("I love testing", "Why not", "I avoid"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Your work ethic:", Arrays.asList("I always finish", "It depends", "I sometimes give up"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Social relations:", Arrays.asList("I love being surrounded", "Depends on the moment", "I prefer being alone"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Taking risks:", Arrays.asList("I like taking risks", "I think before", "I avoid"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Performance under pressure:", Arrays.asList("I perform better", "It changes nothing", "I block"), Arrays.asList(3, 2, 1)));
        questions.add(new PersonalityQuestion("Your general lifestyle:", Arrays.asList("Dynamic", "Balanced", "Calm"), Arrays.asList(3, 2, 1)));
    }

    private void initializeUI() {
        // --- Header ---
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(250, 250, 252));
        header.setBorder(BorderFactory.createEmptyBorder(25, 0, 15, 0));

        titleLabel = new JLabel("Personality Discovery", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(155, 89, 182));
        header.add(titleLabel);

        progressBar = new JProgressBar(0, questions.size());
        progressBar.setForeground(new Color(155, 89, 182));
        progressBar.setPreferredSize(new Dimension(100, 8));
        header.add(progressBar);
        add(header, BorderLayout.NORTH);

        // --- Card ---
        cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2d.setColor(new Color(230, 230, 235));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 40, 40);
            }
        };
        cardPanel.setLayout(new BorderLayout(20, 25));
        cardPanel.setOpaque(false);
        cardPanel.setPreferredSize(new Dimension(520, 580));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        iconLabel = new JLabel("", SwingConstants.CENTER);
        cardPanel.add(iconLabel, BorderLayout.NORTH);

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 22));
        cardPanel.add(questionLabel, BorderLayout.CENTER);

        optionsPanel = new JPanel(new GridLayout(0, 1, 10, 15));
        optionsPanel.setOpaque(false);
        cardPanel.add(optionsPanel, BorderLayout.SOUTH);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(250, 250, 252));
        wrapper.add(cardPanel);
        add(wrapper, BorderLayout.CENTER);

        // --- Navigation ---
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 25));
        footer.setBackground(new Color(250, 250, 252));

        RoundedButton prevBtn = new RoundedButton("← Back");
        prevBtn.setPreferredSize(new Dimension(150, 55));
        prevBtn.setBackground(new Color(200, 200, 210)); 
        prevBtn.addActionListener(e -> handleBack());

        RoundedButton nextBtn = new RoundedButton("Next Step →");
        nextBtn.setPreferredSize(new Dimension(200, 55));
        nextBtn.addActionListener(e -> handleNext());

        footer.add(prevBtn);
        footer.add(nextBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void displayCurrentQuestion() {
        if (currentQuestionIndex < questions.size()) {
            progressBar.setValue(currentQuestionIndex);
            
            // --- Image Management (img0.jfif ... img9.jfif) ---
            String imgName = "img" + currentQuestionIndex + ".jfif";
            File file = new File(imgName);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(260, 200, Image.SCALE_SMOOTH);
                iconLabel.setIcon(new ImageIcon(img));
                iconLabel.setText("");
            } else {
                iconLabel.setIcon(null);
                iconLabel.setText("🖼️ (File: " + imgName + ")");
            }

            questionLabel.setText("<html><center>" + questions.get(currentQuestionIndex).getText() + "</center></html>");
            
            optionsPanel.removeAll();
            group = new ButtonGroup();
            for (int i = 0; i < questions.get(currentQuestionIndex).getOptions().size(); i++) {
                JRadioButton rb = new JRadioButton(questions.get(currentQuestionIndex).getOptions().get(i));
                rb.setActionCommand(String.valueOf(i));
                rb.setFont(new Font("Segoe UI", Font.PLAIN, 18));
                rb.setOpaque(false);
                group.add(rb);
                optionsPanel.add(rb);
            }
            optionsPanel.revalidate();
            optionsPanel.repaint();
        } else {
            showResult();
        }
    }

    private void handleNext() {
        // --- RAJJA3T EL VERIFICATION ---
        if (group.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer first! ✨", "Selection Missing", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int idx = Integer.parseInt(group.getSelection().getActionCommand());
        int points = questions.get(currentQuestionIndex).calculatePoints(idx);
        scoreHistory.add(points);
        totalScore += points;
        currentQuestionIndex++;
        displayCurrentQuestion();
    }

    private void handleBack() {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--;
            totalScore -= scoreHistory.get(currentQuestionIndex);
            scoreHistory.remove(currentQuestionIndex);
            displayCurrentQuestion();
        } else {
            JOptionPane.showMessageDialog(this, "This is the first question! 😊");
        }
    }

    private void showResult() {
        // --- RAJJA3T EL PERSONALITY NAMES ---
        String profile;
        if (totalScore <= 15) profile = "Reflective & Calm 🧘";
        else if (totalScore <= 22) profile = "Balanced & Adaptable ⚖️";
        else profile = "Dynamic & Ambitious 🚀";

        JOptionPane.showMessageDialog(this, 
            "Quiz Finished!\n\nYour Result: " + profile + "\nTotal Score: " + totalScore + "/30", 
            "Personality Analysis", 
            JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProfessionalQuizApp::new);
    }
}