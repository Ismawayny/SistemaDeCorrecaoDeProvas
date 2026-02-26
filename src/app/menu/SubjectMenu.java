package app.menu;

import app.util.ConsoleHelper;
import com.sun.tools.javac.Main;
import model.ClassGroup;
import model.Subject;
import service.ServiceClassGroup;
import service.ServiceSubject;
import service.exceptions.DuplicateRegistrationException;
import service.exceptions.EntityNotFoundException;
import service.exceptions.InvalidNameException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SubjectMenu extends Menu {

    private final ServiceSubject serviceSubject = new ServiceSubject();
    private final Scanner input = new Scanner(System.in);

    public SubjectMenu() {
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

        ConsoleHelper.title("Subject Menu");

        System.out.println("1. Adicionar disciplina");
        System.out.println("2. Remover disciplina");
        System.out.println("3. Atualizar disciplina");
        System.out.println("4. Listar Todas as disciplinas");
        System.out.println("5. Buscar disciplina por ID");
        System.out.println("6. Buscar disciplina por Nome");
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
                addSubject();
                break;

            case 2:
                removeSubject();
                break;

            case 3:
                break;

            case 4:
                listSubject();
                break;

            case 5:
                findSubjectByID();
                break;

            case 6:
                findSubjectByName();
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

    public void addSubject() {

        input.nextLine(); // limpar buffer

        System.out.print("Nome da Disciplina    : ");
        String name = input.nextLine();

        try {
            serviceSubject.addSubject(new Subject(name));
            ConsoleHelper.success("Turma adicionada com sucesso!");
        } catch (InvalidNameException | DuplicateRegistrationException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void removeSubject() {

        input.nextLine();

        System.out.print("Nome da disciplina a remover: ");
        String name = input.nextLine();

        try {
            serviceSubject.removeSubject(new Subject(name));
            ConsoleHelper.success("Disciplina removida com sucesso!");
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
            ConsoleHelper.ecrror(e.getMessage());
        }
    }
    */

    public void listSubject() {

        ConsoleHelper.title("Lista de Disciplinas");

        for (Subject subject: serviceSubject.getAllSubjects()) {
            System.out.println("ID: " + subject.getId());
            System.out.println("Nome: " + subject.getName());
            ConsoleHelper.line();
        }
    }

    public void findSubjectByID() {

        System.out.print("ID da Turma: ");

        try {
            long id = input.nextLong();
            Subject subject = serviceSubject.findSubjectById(id);

            ConsoleHelper.line();
            System.out.println("Nome: " + subject.getName());
            System.out.println("ID:   " + subject.getId());
            ConsoleHelper.line();

        } catch (InputMismatchException e) {
            input.nextLine();
            ConsoleHelper.error("ID inválido.");
        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }

    public void findSubjectByName() {

        input.nextLine();

        System.out.print("Nome da Disciplina: ");
        String name = input.nextLine();

        try {
            Subject subject = serviceSubject.findSubjectByName(name);

            ConsoleHelper.line();
            System.out.println("Nome: " + subject.getName());
            System.out.println("ID:   " + subject.getId());
            ConsoleHelper.line();

        } catch (EntityNotFoundException e) {
            ConsoleHelper.error(e.getMessage());
        }
    }
}