package app.menu;


import java.util.Scanner;

/*Esse Menu servirá como base para outros Menus
* Já que todos os Menus seguem a mesma estrutura
* */
public abstract class Menu {

    protected int option;

    abstract protected void displayMenu();

    abstract protected int readOption();

    abstract protected void processChoice(int option);

}
