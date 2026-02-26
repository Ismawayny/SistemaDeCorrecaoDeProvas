package service.exceptions;

/**
 * Exceção lançada quando o número de matrícula do aluno é inválido.
 * O número de matrícula deve conter exatamente 5 dígitos.
 */
public class InvalidRegistrationException extends Exception {
    public InvalidRegistrationException(String message) {
        super(message);
    }
}
