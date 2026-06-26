import java.io.*;

public class admin extends user {

    public admin(String username, String password) {
        super(username, password);
    }

    public boolean login() {

        return username.equals("admin")
                && password.equals("admin123");
    }

    public void addQuestion(
            String subject,
            String question,
            String op1,
            String op2,
            String op3,
            String op4,
            int correctAnswer) {

        try {

            FileWriter fw =
                    new FileWriter(subject + ".txt", true);

            fw.write(question + ";" + op1 + ";" + op2 + ";" + op3 + ";" + op4 + ";" + correctAnswer + "\n");

            fw.close();

            System.out.println("Question Added Successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}