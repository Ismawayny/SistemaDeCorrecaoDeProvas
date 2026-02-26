package app;

import app.menu.MainMenu;
import service.exceptions.*;

public class application {
    public static void main(String[] args) throws InvalidNameException, DuplicateRegistrationException, InvalidRegistrationException, InvalidOrderNumberException, EntityNotFoundException {
        new MainMenu();

    }
}
