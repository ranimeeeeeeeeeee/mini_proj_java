package quizz;

import java.util.List;

public abstract class Question implements Scorable {
    protected String text;
    protected List<String> options;

    public Question(String text, List<String> options) {
        this.text = text;
        this.options = options;
    }

    public String getText() { return text; }
    public List<String> getOptions() { return options; }
}
