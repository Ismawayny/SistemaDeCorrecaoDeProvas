package service;

import model.Student;
import service.exceptions.*;

import java.util.ArrayList;

public class ServiceStudent {

    private final ArrayList<Student> students;
    private Long studentIdCounter;

    public ServiceStudent(){
        this.students = new ArrayList<>();
        this.studentIdCounter = 1L;
    }

    public void addStudent(Student student) throws InvalidNameException, InvalidRegistrationException, 
                                                     InvalidOrderNumberException, DuplicateRegistrationException {
        // Validações
        validateName(student.getName());
        validateProcessNumber(student.getProcessNumber());
        validateOrderNumber(student.getOrderNumber());
        checkDuplicateProcessNumber(student.getProcessNumber());
        
        // Gera ID automaticamente
        student.setId(generateStudentId());

        // Adiciona o aluno
        students.add(student);
    }

    public void removeStudentByProcessName(Integer studentProcessNumber) throws EntityNotFoundException {
        Student student =  findStudentByProcessNumber(studentProcessNumber);
        students.remove(student);
    }

    public Student findStudentById(Long id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        throw new EntityNotFoundException("Aluno com ID " + id + " não encontrado.");
    }

    public Student findStudentByProcessNumber(Integer processNumber) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getProcessNumber().equals(processNumber)) {
                return student;
            }
        }
        throw new EntityNotFoundException("Aluno com numero de processo " + processNumber + " não encontrado.");

    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public void updateStudent(Student student) throws InvalidNameException, InvalidRegistrationException, 
                                                       InvalidOrderNumberException, EntityNotFoundException {

    }


    private Long generateStudentId() {
        return studentIdCounter++;
    }

    private void validateName(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("O nome do aluno não pode ser nulo ou vazio.");
        }
    }

    private void validateProcessNumber(int processNumber) throws InvalidRegistrationException {
        if (processNumber == 0 || String.valueOf(processNumber).length() < 5) {
            throw new InvalidRegistrationException("O número de matrícula deve conter exatamente 5 dígitos. Recebido: " + processNumber);
        }
    }

    private void validateOrderNumber(int orderNumber) throws InvalidOrderNumberException {
        if (orderNumber <= 0) {
            throw new InvalidOrderNumberException("O número de ordem deve ser um número inteiro positivo. Recebido: " + orderNumber);
        }
    }


    private void checkDuplicateProcessNumber (int ProcessNumber) throws DuplicateRegistrationException {
        for (Student student : students) {
            if (student.getProcessNumber() != null &&
                    student.getProcessNumber().equals(ProcessNumber)) {
                throw new DuplicateRegistrationException("Já existe um aluno com o número de processo: " + student.getProcessNumber());
            }
        }
    }

}
