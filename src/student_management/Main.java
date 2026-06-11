package student_management;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize the database and table dynamically on startup
        DatabaseConnection.setupDatabase();
        
        StudentDao studentDao = new StudentDao();
        TeacherDao teacherDao = new TeacherDao();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        
        while (choice != 9) {
            System.out.println("\n===== School Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Fetch Student by ID");
            System.out.println("3. Delete Student");
            System.out.println("4. Update Student");
            System.out.println("5. Add Teacher");
            System.out.println("6. Fetch Teacher by ID");
            System.out.println("7. Delete Teacher");
            System.out.println("8. Update Teacher");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter Full Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter Address: ");
                        String address = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        String phone = scanner.nextLine();
                        
                        Student newStudent = new Student(name, email, address, phone);
                        studentDao.addStudent(newStudent);
                        break;
                        
                    case 2:
                        System.out.print("Enter Student ID to fetch: ");
                        int searchId = scanner.nextInt();
                        studentDao.getStudentById(searchId);
                        break;
                        
                    case 3:
                        System.out.print("Enter Student ID to delete: ");
                        int deleteId = scanner.nextInt();
                        studentDao.deleteStudent(deleteId);
                        break;
                        
                    case 4:
                        System.out.print("Enter Student ID to update: ");
                        int updateId = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        
                        System.out.print("Enter New Full Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter New Email: ");
                        String newEmail = scanner.nextLine();
                        System.out.print("Enter New Address: ");
                        String newAddress = scanner.nextLine();
                        System.out.print("Enter New Phone Number: ");
                        String newPhone = scanner.nextLine();
                        
                        Student updatedStudent = new Student(newName, newEmail, newAddress, newPhone);
                        studentDao.updateStudent(updateId, updatedStudent);
                        break;

                    case 5:
                        System.out.print("Enter Teacher Full Name: ");
                        String tName = scanner.nextLine();
                        System.out.print("Enter Teacher Email: ");
                        String tEmail = scanner.nextLine();
                        System.out.print("Enter Department: ");
                        String tDepartment = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        String tPhone = scanner.nextLine();
                        
                        Teacher newTeacher = new Teacher(tName, tEmail, tDepartment, tPhone);
                        teacherDao.addTeacher(newTeacher);
                        break;
                        
                    case 6:
                        System.out.print("Enter Teacher ID to fetch: ");
                        int tSearchId = scanner.nextInt();
                        teacherDao.getTeacherById(tSearchId);
                        break;
                        
                    case 7:
                        System.out.print("Enter Teacher ID to delete: ");
                        int tDeleteId = scanner.nextInt();
                        teacherDao.deleteTeacher(tDeleteId);
                        break;
                        
                    case 8:
                        System.out.print("Enter Teacher ID to update: ");
                        int tUpdateId = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        
                        System.out.print("Enter New Full Name: ");
                        String tNewName = scanner.nextLine();
                        System.out.print("Enter New Email: ");
                        String tNewEmail = scanner.nextLine();
                        System.out.print("Enter New Department: ");
                        String tNewDepartment = scanner.nextLine();
                        System.out.print("Enter New Phone Number: ");
                        String tNewPhone = scanner.nextLine();
                        
                        Teacher updatedTeacher = new Teacher(tNewName, tNewEmail, tNewDepartment, tNewPhone);
                        teacherDao.updateTeacher(tUpdateId, updatedTeacher);
                        break;
                        
                    case 9:
                        System.out.println("Exiting the system. Goodbye!");
                        break;
                        
                    default:
                        System.out.println("Invalid choice. Please select a valid option.");
                }
            } else {
                System.out.println("Invalid input. Try again.");
                scanner.next(); // Clear invalid input
            }
        }
        scanner.close();
    }
}
