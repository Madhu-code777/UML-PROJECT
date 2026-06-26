import java.io.*;

public class student extends user {

    public student(String username, String password) {
        super(username, password);
    }

    public void register() {

        try {
            FileWriter fw = new FileWriter("students.txt", true);

            fw.write(username + "," + password + "\n");

            fw.close();

            System.out.println("Registration Successful!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
