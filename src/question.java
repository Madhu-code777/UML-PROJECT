public class question {

    String question;
    String[] options;
    int correctAnswer;

    public question(
            String question,
            String[] options,
            int correctAnswer) {

        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}
