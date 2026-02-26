package app.menu;

import app.util.ConsoleHelper;
import com.sun.tools.javac.Main;
import model.ClassGroup;
import service.ServiceClassGroup;
import service.exceptions.DuplicateRegistrationException;
import service.exceptions.EntityNotFoundException;
import service.exceptions.InvalidNameException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ClassGroupMenu extends Menu {

    private final ServiceClassGroup serviceClassGroup = new ServiceClassGroup();
    private final Scanner input = new Scanner(System.in);

    public ClassGroupMenu() {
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

        ConsoleHelper.title("ClassGroup Menu");

        System.out.println("1. Adicionar Turma");
        System.out.println("2. Remover Turma");
        System.out.println("3. Atualizar Turma");
        System.out.println("4. Listar Todas as Turmas");
        System.out.println("5. Buscar Turma por ID");
        System.out.println("6. Buscar Turma por Nome");
        System.out.println("7. Sair");
        System.out.println("0. Voltar");

        ConsoleHelper.line();
    }

    @Override
    public int readOption() {

        System.out.print("Opção: ");

        try {
            return input.nextInt();
        } catch (InputMismatchException e) {
            input.nextLine(); // limpar
            ConsoleHelper.error("Digite um número válido!");
            return -1;
        }
    }

    @Override
    public void processChoice(int option) {

        switch (option) {

            case 1:
                addClassGroup();
                break;

            case 2:
                removeClassGroup();
                break;

            case 3:

                break;

            case 4:
                listClassGroups();
                break;

            case 5:
                findClassGroupByID();
                break;

            case 6:
                findClassGroupByName();
                break;


            case 7:
                ConsoleHelper.success("A sair...");
                break;

            case 0:
                ConsoleHelper.success("A voltar ao menu anterior...");
                break;

            default:
                ConsoleHelper.error("Opção inválida.");
        }
    }

    // =====================================================
    // MÉTODOS DE OPERAÇÕES
    // =====================================================

    public void addClassGroup() {

        input.nextLine(); // limpar buffer

        System.out.print("Nome da Turma: ");
        String name = input.nextLine();

        try {
            serviceClassGroup.addClassGroup(new ClassGroup(name));
            ConsoleHelper.success("Turma adicionada com sucesso!");
        } catch (InvalidNameException | DuplicateRegistrationException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void removeClassGroup() {

        input.nextLine();

        System.out.print("Nome da Turma a remover: ");
        String name = input.nextLine();

        try {
            serviceClassGroup.removeClassGroup(new ClassGroup(name));
            ConsoleHelper.success("Turma removida com sucesso!");
        } catch (Exception e) {
            ConsoleHelper.error("Falha ao remover: " + e.getMessage());
        }
    }

    /*
    public void updateClassGroup() {

        input.nextLine();

        System.out.print("ID da turma a atualizar: ");

        long id;

        try {
            id = input.nextLong();
        } catch (InputMismatchException e) {
            input.nextLine();
            ConsoleHelper.error("ID inválido.");
            return;
        }

        input.nextLine(); // limpar
        System.out.print("Novo nome da turma: ");
        String newName = input.nextLine();

        try {
            ClassGroup updated = serviceClassGroup.updateClassGroup(id, newName);
            ConsoleHelper.success("Turma atualizada!");
            System.out.println("Novo nome: " + updated.getName());
        }
        catch (EntityNotFoundException | InvalidNameException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }
    */

    public void listClassGroups() {

        ConsoleHelper.title("Lista de Turmas");

        for (ClassGroup classGroup : serviceClassGroup.getAllClassGroups()) {
            System.out.println("ID: " + classGroup.getId());
            System.out.println("Nome: " + classGroup.getName());
            ConsoleHelper.line();
        }
    }

    public void findClassGroupByID() {

        System.out.print("ID da Turma: ");

        try {
            long id = input.nextLong();
            ClassGroup classGroup = serviceClassGroup.findClassGroupById(id);

            ConsoleHelper.line();
            System.out.println("Nome: " + classGroup.getName());
            System.out.println("ID:   " + classGroup.getId());
            ConsoleHelper.line();

        } catch (InputMismatchException e) {
            input.nextLine();
            ConsoleHelper.error("ID inválido.");
        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void findClassGroupByName() {

        input.nextLine();

        System.out.print("Nome da Turma: ");
        String name = input.nextLine();

        try {
            ClassGroup classGroup = serviceClassGroup.findClassGroupByName(name);

            ConsoleHelper.line();
            System.out.println("Nome: " + classGroup.getName());
            System.out.println("ID:   " + classGroup.getId());
            ConsoleHelper.line();

        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }


}