package service.exceptions;

/**
 * Exceção lançada quando o número de ordem do aluno é inválido.
 * O número de ordem deve ser um número inteiro positivo.
 */
public class InvalidOrderNumberException extends Exception {
    public InvalidOrderNumberException(String message) {
        super(message);
    }
}
