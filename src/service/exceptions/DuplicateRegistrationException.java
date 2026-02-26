package service.exceptions;

/**
 * Exceção lançada quando tenta-se adicionar um aluno com número de matrícula duplicado.
 */
public class DuplicateRegistrationException extends Exception {
    public DuplicateRegistrationException(String message) {
        super(message);
    }
}
