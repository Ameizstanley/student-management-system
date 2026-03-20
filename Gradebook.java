import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;   // ✅ add this
import java.io.IOException;  // ✅ add this
import java.io.File;  

public class Gradebook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // building the gradebook using arraylist to store the student details and grades

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<String> studentClasses = new ArrayList<>();
        ArrayList<Integer> studentAges = new ArrayList<>();
        ArrayList<String> studentAddress = new ArrayList<>();
        ArrayList<ArrayList<Double>> studentGrades = new ArrayList<>();

        // reading through the gradebooj.txt

        try {
            File file = new File("gradebook.txt");
            if (file.exists()) {
                Scanner fileScanner = new Scanner(file);
                while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(":");
                String studentName = parts[0];
                String age = parts[1];
                String studentClass = parts[2];
                String studentAdress = parts[3];
                ArrayList<Double> grades = new ArrayList<>();
            if (parts.length > 1) {
                String[] gradeValues = parts[1].split(",");
                for (String g : gradeValues) {
                    grades.add(Double.parseDouble(g));
                }
            }
            studentNames.add(studentName);
            studentGrades.add(grades);
            studentAges.add(Integer.parseInt(age));
            studentClasses.add(studentClass);
            studentAddress.add(studentAdress);
        }
        fileScanner.close();
        System.out.println("Gradebook loaded!");
    } else {
        file.createNewFile();  // creates file if it doesn't exist
        System.out.println("New gradebook.txt created!");
    }
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}

        int choice = 0;

        // allowing the user to interact with the gradebook app through a menu system

        while (choice != 4) {
            System.out.println("1. Add student details");
            System.out.println("2. View all students details");
            System.out.println("3. View student summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
             // Consume the newline character

            if (choice == 1) {
                scanner.nextLine();
                System.out.print("Enter the student name:");
                String name = scanner.nextLine();

                System.out.print("Enter the class of the student");
                String classes = scanner.nextLine();

                System.out.print("please enter the age of the student: ");
                int ages = scanner.nextInt();

                System.out.print("please enter the Home address of the student: ");
                String addresses = scanner.nextLine();


                ArrayList<Double> grades = new ArrayList<>();
                System.out.print("How many grades? ");
                int count = scanner.nextInt();

                for (int i = 1; i <= count; i++) {
                    System.out.print("Enter grade" + i + ": ");
                    double grade = scanner.nextDouble();
                    grades.add(grade);
                }


                studentNames.add(name);
                studentClasses.add(classes);
                studentAges.add(ages);
                studentAddress.add(addresses);
                studentGrades.add(grades);

                System.out.println(name + " from " + classes + " details has been added successfully");

                try {
                   FileWriter writer = new FileWriter("gradebook.txt", true);
                   writer.write(name + ":" + ages + ":" + classes + ":" + addresses + ":" );
                   for (int i = 0; i < grades.size(); i++) {
                   writer.write(grades.get(i) + (i < grades.size() - 1 ? "," : ""));
                  }
                  writer.write("\n");
                  writer.close();
                  System.out.println("Saved to gradebook.txt!");
                  } catch (IOException e) {
                   System.out.println("Error saving: " + e.getMessage());
                }


            } else if (choice == 2) {
                if (studentNames.isEmpty()) {
                    System.out.println("No students in the gradebook");
                } else {
                    System.out.println("Students in the gradebook:");
                    for (int i = 0; i < studentNames.size(); i++) {
                        System.out.println("\nStudent: " + studentNames.get(i));
                        System.out.println("Grades: " + studentGrades.get(i));
                    }


                }

            } else if (choice == 3) {
                if (studentNames.isEmpty()) {
                    System.out.println("No students added yet"); 
                } else {
                    for (int i = 0; i < studentNames.size(); i++) {
                        String name = studentNames.get(i);
                        ArrayList<Double> grades = studentGrades.get(i);

                        if (grades.isEmpty()) {
                            System.out.println("Student: " + name);
                            System.out.println("No grades available");
                            continue;
                        }

                        double sum = 0, highest = grades.get(0), lowest = grades.get(0);

                        for (double grade : grades) {
                            sum += grade;
                            if (grade > highest) highest = grade;
                            if (grade < lowest) lowest = grade;
                        }

                        double average = sum / grades.size();
                        System.out.println("Student: " + name);
                        System.out.println("Average Grade: " + average);
                        System.out.println("Highest Grade: " + highest);
                        System.out.println("Lowest Grade: " + lowest);
                    }
                }
            }
        }

        // end of the program, closing the scanner and saying goodbye to the user
        System.out.println("Thank you for using the gradebook app. Goodbye!");
        scanner.close();
    }
}