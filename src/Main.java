import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();

        while (true) {
            System.out.println("\n=== Student Course Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Add Course");
            System.out.println("4. View All Courses");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String sName = scanner.nextLine();
                    System.out.print("Enter student email: ");
                    String sEmail = scanner.nextLine();
                    Student student = new Student(0, sName, sEmail);
                    studentDAO.addStudent(student);
                    break;

                case 2:
                    List<Student> students = studentDAO.getAllStudents();
                    System.out.println("\n--- Students List ---");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 3:
                    System.out.print("Enter course name: ");
                    String cName = scanner.nextLine();
                    System.out.print("Enter course description: ");
                    String cDesc = scanner.nextLine();
                    Course course = new Course(0, cName, cDesc);
                    courseDAO.addCourse(course);
                    break;

                case 4:
                    List<Course> courses = courseDAO.getAllCourses();
                    System.out.println("\n--- Courses List ---");
                    for (Course c : courses) {
                        System.out.println(c);
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
