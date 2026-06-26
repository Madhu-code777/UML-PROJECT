//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== ONLINE EXAM SYSTEM =====");

            System.out.println("1. Student Registration");

            System.out.println("2. Admin Login");

            System.out.println("3. Take Exam");

            System.out.println("4. View Result History");

            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Username: ");

                    String uname = sc.nextLine();

                    System.out.print("Password: ");

                    String pass = sc.nextLine();

                    student student = new student(uname, pass);

                    student.register();

                    break;

                case 2:

                    System.out.print("Admin Username: ");

                    String auser = sc.nextLine();

                    System.out.print("Admin Password: ");

                    String apass = sc.nextLine();

                    admin admin =
                            new admin(auser, apass);

                    if (admin.login()) {

                        System.out.print("Subject(Java/DBMS/OS): ");

                        String subject = sc.nextLine();

                        System.out.print("Question: ");

                        String q = sc.nextLine();

                        System.out.print("Option1: ");

                        String o1 = sc.nextLine();

                        System.out.print("Option2: ");

                        String o2 = sc.nextLine();

                        System.out.print("Option3: ");

                        String o3 = sc.nextLine();

                        System.out.print("Option4: ");

                        String o4 = sc.nextLine();

                        System.out.print("Correct Option Number: ");

                        int ans = sc.nextInt();

                        admin.addQuestion(subject, q, o1, o2, o3, o4, ans);
                    }

                    else {
                        System.out.println("Invalid Admin Login");
                    }

                    break;

                case 3:

                    System.out.print("Student Name: ");

                    String name = sc.nextLine();

                    System.out.print("Subject(Java/DBMS/OS): ");

                    String sub = sc.nextLine();

                    exam exam = new exam();

                    exam.loadQuestions(sub);

                    int marks = exam.conductExam();

                    System.out.println("\nMarks = " + marks);

                    result.saveResult(name, sub, marks);

                    break;

                case 4:

                    result.showHistory();

                    break;

                case 5:

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}