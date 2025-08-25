import java.util.Arrays;

public class Question {
    //Instance variables
    private int ID;
    private String Question;
    private String[] option;
    private String answer;
    //calls when object is created at main
    public Question(int ID, String Question, String[] option, String answer) {
        this.ID = ID;
        this.Question = Question;
        this.option = option;
        this.answer = answer;
    }

    public int getID() {
        return ID;
    }

    public String getQuestion() {
        return Question;
    }

    public String[] getOption() {
        return option;
    }

    public String getAnswer() {
        return answer;
    }

    public void displayQuestion() {
        System.out.println("Q" + ID + ": " + Question);
        for (int i = 0; i < option.length; i++) {
            System.out.println((i + 1) + ". " + option[i]);
        }
    }
    //Return a string representation of question object ok!
    @Override
    public String toString() {
        return "Question [ID=" + ID + ", Question=" + Question + ", option=" + Arrays.toString(option) + ", answer=" + answer + "]";
    }
}
