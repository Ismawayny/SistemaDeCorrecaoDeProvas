package app.util;

public class ConsoleHelper {

    public static void title(String text) {
        System.out.println("\n==== " + text + " ====\n");
    }

    public static void success(String text) {
        System.out.println("✔ " + text);
    }

    public static void error(String text) {
        System.err.println("⚠ " + text);
    }

    public static void line() {
        System.out.println("-------------------------------");
    }

    public static void displayMessage(String message){
        System.out.println(message);
    }

    public static void displayDefaultMenu(String title, String[] options) {
        System.out.println("=====================================================");
        menuDefault(title);
        System.out.println("=====================================================");
        displayOptions(options);
        System.out.println("=====================================================");
    }

    private static void menuDefault(String title) {
        System.out.printf("=========            %s                =======\n", title);
        System.out.println("=====================================================");
        System.out.println("-> What do you would like to do today ?              ");
    }

    private static void displayOptions(String[] options) {
        int positionInArray = 0;
        for (String option : options) {
            positionInArray++;
            System.out.printf("| %d. %s\n", positionInArray, option);
        }
    }
}