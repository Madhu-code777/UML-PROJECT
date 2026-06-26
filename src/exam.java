import java.io.*;
import java.util.*;

public class exam {

    ArrayList<question> questions =
            new ArrayList<>();

    public void loadQuestions(String subject) {

        questions.clear();

        try {

            BufferedReader br = new BufferedReader(new FileReader(subject + ".txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(";");

                String question = data[0];

                String[] options = {data[1], data[2], data[3], data[4]
                };

                int answer = Integer.parseInt(data[5]);

                questions.add(new question(question, options, answer));
            }

            br.close();

        } catch (Exception e) {
            System.out.println("No Questions Available");
        }
    }

    public int conductExam() {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        long startTime = System.currentTimeMillis();

        for (question q : questions) {

            System.out.println("\n" + q.question);

            for (int i = 0; i < q.options.length; i++) {

                System.out.println((i + 1) + ". " + q.options[i]);
            }

            System.out.print("Answer: ");

            int ans = sc.nextInt();

            if (ans == q.correctAnswer) {
                score++;
            }
        }

        long endTime = System.currentTimeMillis();

        long seconds = (endTime - startTime) / 1000;

        System.out.println("\nTime Taken: " + seconds + " seconds");

        return score;
    }
}
