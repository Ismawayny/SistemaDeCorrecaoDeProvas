package app.menu;


import app.util.ConsoleHelper;
import service.ServiceClassGroup;

import java.sql.SQLOutput;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainMenu {


    private final ServiceClassGroup serviceClassGroup = new ServiceClassGroup();
    private final Scanner input = new Scanner(System.in);

    public MainMenu() {
        run();
    }

    public void run() {

        int option = -1;

        while (option != 4) {
            displayMenu();
            option = readOption();
            processChoice(option);
        }
    }

    //Essa será a primeira mensagem que o usuário verá ao entrar no nosso sistema
    public void displayMenu() {
        String title = "MAIN MENU";
        String[] option = {"Manage Students", "Manage Class groups", "Manage Subjects", "Quit"};
        ConsoleHelper.displayDefaultMenu(title, option);
    }

    public int readOption() {

        System.out.print(">> answer: ");

        try {
            return input.nextInt();
        } catch (InputMismatchException e) {
            input.nextLine(); // limpar
            ConsoleHelper.error("Digite um número válido!");
            return -1;
        }
    }

    public void processChoice(int option) {
        switch (option) {

            case 1:
                new StudentMenu();
                break;

            case 2:
                new ClassGroupMenu();
                break;

            case 3:
                new SubjectMenu();
                break;

            case 4:
                ConsoleHelper.displayMessage("Que pena já vai embora!!... ");
                break;

            default:
                ConsoleHelper.error("Opção inválida.");
        }
    }
}
