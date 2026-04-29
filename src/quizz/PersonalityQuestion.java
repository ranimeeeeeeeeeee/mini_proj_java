package quizz;

import java.util.List;

public class PersonalityQuestion extends Question {
    private List<Integer> pointsPerOption;

    public PersonalityQuestion(String text, List<String> options, List<Integer> points) {
        super(text, options); // Appel au constructeur de la classe mère (Question)
        this.pointsPerOption = points;
    }

    @Override
    public int calculatePoints(int choiceIndex) {
        return pointsPerOption.get(choiceIndex);
    }
}
