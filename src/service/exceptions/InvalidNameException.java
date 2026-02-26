package service.exceptions;

/**
 * Exceção lançada quando o nome é inválido.
 * O nome não pode ser nulo, vazio ou conter apenas espaços em branco.
 */
public class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}
