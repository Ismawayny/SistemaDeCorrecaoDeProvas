package service;

import model.ClassGroup;
import model.Student;
import service.exceptions.*;

import java.util.ArrayList;
import java.util.List;


public class ServiceClassGroup {

    private final ArrayList<ClassGroup> classGroups = new ArrayList<>();
    private Long classGroupIdCounter;

    public ServiceClassGroup() {
        this.classGroupIdCounter = 1L;
    }

    public void addClassGroup(ClassGroup classGroup) throws InvalidNameException, DuplicateRegistrationException {

        validateName(classGroup.getName());
        checkDuplicateClassGroupName(classGroup.getName());

        classGroup.setId(generateClassGroupId());

        classGroups.add(classGroup);
    }

    public void removeClassGroup(ClassGroup classGroup) {
        classGroups.remove(classGroup);
    }
   public Boolean removeClassGroupByName(String name) {
       return classGroups.removeIf(classGroup -> classGroup.getName().equals(name));
    }
    public Boolean removeClassGroupById(Long classGroupId) {
        return classGroups.removeIf(classGroup -> classGroup.getId().equals(classGroupId));
    }

    public ClassGroup findClassGroupById(Long id) throws EntityNotFoundException {
        for (ClassGroup classGroup : classGroups) {
            if (classGroup.getId().equals(id)) {
                return classGroup;
            }
        }
        throw new EntityNotFoundException("Turma com ID " + id + " não encontrada.");
    }

    public ClassGroup findClassGroupByName(String name) throws EntityNotFoundException {
        for (ClassGroup classGroup : classGroups) {
            if (classGroup.getName().equalsIgnoreCase(name)) {
                return classGroup;
            }
        }
        throw new EntityNotFoundException("Turma com nome '" + name + "' não encontrada.");
    }

    public ArrayList<ClassGroup> getAllClassGroups() {
        return classGroups;
    }

    public void updateClassGroup(ClassGroup classGroup) throws InvalidNameException, EntityNotFoundException {

        validateName(classGroup.getName());
        
        int index = classGroups.indexOf(classGroup);
        if (index == -1) {
            throw new EntityNotFoundException("Turma com ID " + classGroup.getId() + " não encontrada para atualização.");
        }
        classGroups.set(index, classGroup);
    }

    public void addStudentToClassGroupWithValidation(ClassGroup classGroup, Student student, ServiceStudent studentService) 
            throws InvalidNameException, InvalidRegistrationException, InvalidOrderNumberException, 
                   DuplicateRegistrationException, EntityNotFoundException {
        
        // Valida que o aluno não está em nenhuma turma (integridade referencial)
        if (student.getClassGroup().getId() != null) {
            throw new DuplicateRegistrationException("O aluno " + student.getName() + " já está vinculado a uma turma (ID: " + student.getClassGroup().getId() + ")");
        }
        
        // Adiciona o aluno ao ServiceStudent com todas as validações
        studentService.addStudent(student);
        
        // Vincula o aluno à turma
        student.setClassGroup(classGroup);
        classGroup.addStudent(student);
    }

    @Deprecated
    public void addStudentToClassGroup(ClassGroup classGroup, Student student) throws EntityNotFoundException {
        if (classGroup.getStudents().contains(student)) {
            throw new EntityNotFoundException("O aluno " + student.getName() + " já está registrado nesta turma.");
        }
        // Verifica se o aluno está vinculado a uma turma
        if (student.getClassGroup().getId() == null) {
            throw new EntityNotFoundException("O aluno " + student.getName() + " deve ser adicionado através do método addStudentToClassGroupWithValidation com validações.");
        }
        classGroup.addStudent(student);
    }

    public void removeStudentFromClassGroup(ClassGroup classGroup, Student student) throws EntityNotFoundException {
        if (!classGroup.getStudents().contains(student)) {
            throw new EntityNotFoundException("O aluno " + student.getName() + " não está registrado nesta turma.");
        }
        classGroup.removeStudent(student);
    }


    private Long generateClassGroupId() {
        return classGroupIdCounter++;
    }

    private void validateName(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("O nome da turma não pode ser nulo ou vazio.");
        }
    }

    private void checkDuplicateClassGroupName(String name) throws DuplicateRegistrationException {
        for (ClassGroup classGroup : classGroups) {
            if (classGroup.getName().equalsIgnoreCase(name)) {
                throw new DuplicateRegistrationException("Já existe uma turma com o nome: " + name);
            }
        }
    }
}