package app.menu;

import app.util.ConsoleHelper;
import model.Student;
import service.ServiceStudent;
import service.exceptions.*;

import java.security.spec.ECField;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentMenu extends Menu {

    private final ServiceStudent serviceStudent = new ServiceStudent();
    private final Scanner input = new Scanner(System.in);

    public StudentMenu() {
        run();
    }

    public void run() {

        int option = -1;

        while (option != 7 && option != 0) {
            displayMenu();
            option = readOption();
            processChoice(option);
        }
    }

    @Override
    public void displayMenu() {

        String title = "STUDENT MENU";
        String[] options = {"Add Student", "Remove Student", "Update Student", "List Student"
                , "Find Student By Id", "Find Student by processNumber"};

        ConsoleHelper.displayDefaultMenu(title, options);
        ConsoleHelper.displayMessage("  To back digit zero (0)");
    }

    @Override
    public int readOption() {

        System.out.print(">> answer: ");

        try {
            return input.nextInt();
        } catch (InputMismatchException e) {
            input.nextLine();
            ConsoleHelper.error("Digit a valid number");
            return -1;
        }
    }

    @Override
    public void processChoice(int option) {

        switch (option) {

            case 1:
                addStudent();
                break;

            case 2:
                removeStudent();
                break;

            case 3:
                updateStudent();
                break;

            case 4:
                listStudents();
                break;

            case 5:
                findStudentByID();
                break;

            case 6:
                findStudentByProcessNumber();
                break;

            case 0:
                ConsoleHelper.success("...");
                new MainMenu();
                break;

            default:
                ConsoleHelper.error("invalid option");
        }
    }

    public void addStudent() {

        input.nextLine(); // clean the buffer
        String name;
        int processNumber;
        int orderNumber;

        System.out.println("----------------------------------");
        System.out.println("            Student Data          ");
        System.out.println("----------------------------------");

        System.out.print("Student Name: ");
        name = input.nextLine();
        System.out.print("Student Process Number: ");
        processNumber = input.nextInt();
        System.out.print("Student Order Number: ");
        orderNumber = input.nextInt();
        System.out.println();

        try {
            serviceStudent.addStudent(new Student(name, processNumber, orderNumber));
            ConsoleHelper.success("Student has been successfully added!");
        } catch (InvalidNameException | DuplicateRegistrationException | InvalidRegistrationException |
                 InvalidOrderNumberException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void removeStudent() {

        input.nextLine(); //clean the buffer
        int processNumber;

        System.out.println("----------------------------------");
        System.out.println("            Student Data          ");
        System.out.println("----------------------------------");

        System.out.print("Student Process Number: ");
        processNumber = input.nextInt();

        try {
            serviceStudent.removeStudentByProcessName(processNumber);
            ConsoleHelper.success("Student has been successfully removed!");
        } catch (Exception e) {
            ConsoleHelper.error("failed in removing student: " + e.getMessage());
        }
    }

    public void updateStudent() {
        Student student = new Student("Americo Jamba", 15433, 3);
        student.setId(1L);
        try {
            serviceStudent.updateStudent(student);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void listStudents() {

        System.out.println("----------------------------------");
        System.out.println("            Student List          ");
        System.out.println("----------------------------------");

        if (serviceStudent.getAllStudents().isEmpty()) {
            System.out.println("Student List is empty!");
        }

        for (Student student : serviceStudent.getAllStudents()) {
            System.out.println("Student Name: " + student.getName());
            System.out.println("Student Process Number: " + student.getProcessNumber());
            System.out.println("Student Order Number: " + student.getOrderNumber());
            System.out.println("----------------------------------");
        }

    }

    public void findStudentByID() {

        input.nextLine(); //clean the buffer
        long id;

        System.out.println("----------------------------------");
        System.out.println("            Student Data          ");
        System.out.println("----------------------------------");

        System.out.print("Id: ");
        id = input.nextLong();

        try {
            Student student = serviceStudent.findStudentById(id);

            ConsoleHelper.line();
            System.out.println("Student Name: " + student.getName());
            System.out.println("Student Process Number: " + student.getProcessNumber());
            System.out.println("Student Order Number: " + student.getOrderNumber());
            ConsoleHelper.line();

        } catch (InputMismatchException e) {
            input.nextLine();
            ConsoleHelper.error("invalid id");
        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void findStudentByProcessNumber() {

        input.nextLine(); //clean the buffer
        int processNumber;

        System.out.println("----------------------------------");
        System.out.println("            Student Data          ");
        System.out.println("----------------------------------");

        System.out.print("Process Number: ");
        processNumber = input.nextInt();

        try {
            Student student = serviceStudent.findStudentByProcessNumber(processNumber);

            ConsoleHelper.line();
            System.out.println("Student Name: " + student.getName());
            System.out.println("Student Process Number: " + student.getProcessNumber());
            System.out.println("Student Order Number: " + student.getOrderNumber());
            ConsoleHelper.line();

        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }
}
