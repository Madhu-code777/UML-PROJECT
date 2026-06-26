import java.io.*;

public class result {

    public static void saveResult(
            String studentName,
            String subject,
            int marks) {

        try {
            FileWriter fw = new FileWriter("results.txt", true);
            fw.write(studentName + "," + subject + "," + marks + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void showHistory() {

        try {

            BufferedReader br = new BufferedReader(new FileReader("results.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("No Results Found");
        }
    }
}