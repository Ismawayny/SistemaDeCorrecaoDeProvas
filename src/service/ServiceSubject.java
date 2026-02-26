package service;

import model.Subject;
import service.exceptions.*;

import java.util.ArrayList;

/**
 * Classe ServiceSubject responsável pelo gerenciamento de disciplinas.
 * Fornece operações CRUD para Subject com validações e tratamento de exceções.
 */
public class ServiceSubject {
    /**
     * Listas para armazenar objetos de Disciplina
     */
    private ArrayList<Subject> subjects;
    
    /**
     * Contador para gerar IDs únicos automaticamente
     */
    private Long subjectIdCounter;

    /**
     * Construtor que inicializa as listas como ArrayLists vazios
     */
    public ServiceSubject() {
        this.subjects = new ArrayList<>();
        this.subjectIdCounter = 1L;
    }

    // ========================
    // ID Generation Method
    // ========================
    
    /**
     * Gera um novo ID único para uma disciplina
     * @return o próximo ID disponível
     */
    private Long generateSubjectId() {
        return subjectIdCounter++;
    }

    // ========================
    // Validation Methods
    // ========================
    
    /**
     * Valida se o nome da disciplina é válido
     * @param name o nome a ser validado
     * @throws InvalidNameException se o nome for nulo, vazio ou conter apenas espaços
     */
    private void validateName(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("O nome da disciplina não pode ser nulo ou vazio.");
        }
    }
    
    /**
     * Verifica se uma disciplina com o mesmo nome já existe
     * @param name o nome a verificar
     * @throws DuplicateRegistrationException se a disciplina já existe
     */
    private void checkDuplicateSubjectName(String name) throws DuplicateRegistrationException {
        for (Subject subject : subjects) {
            if (subject.getName().equalsIgnoreCase(name)) {
                throw new DuplicateRegistrationException("Já existe uma disciplina com o nome: " + name);
            }
        }
    }

    // ========================
    // Methods for Subject
    // ========================

    /**
     * Adiciona uma nova disciplina à lista de disciplinas com validações
     * @param subject a disciplina a ser adicionada
     * @throws InvalidNameException se o nome for inválido
     * @throws DuplicateRegistrationException se já existe disciplina com o mesmo nome
     */
    public void addSubject(Subject subject) throws InvalidNameException, DuplicateRegistrationException {
        // Validações
        validateName(subject.getName());
        checkDuplicateSubjectName(subject.getName());
        
        // Gera ID automaticamente
        subject.setId(generateSubjectId());
        
        // Adiciona a disciplina
        subjects.add(subject);
    }

    /**
     * Remove uma disciplina da lista de disciplinas
     * @param subject a disciplina a ser removida
     */
    public void removeSubject(Subject subject) {
        subjects.remove(subject);
    }

    /**
     * Busca uma disciplina pelo seu ID
     * @param id o ID da disciplina procurada
     * @return a disciplina encontrada
     * @throws EntityNotFoundException se a disciplina não for encontrada
     */
    public Subject findSubjectById(Long id) throws EntityNotFoundException {
        for (Subject subject : subjects) {
            if (subject.getId().equals(id)) {
                return subject;
            }
        }
        throw new EntityNotFoundException("Disciplina com ID " + id + " não encontrada.");
    }
    
    /**
     * Busca uma disciplina pelo seu nome
     * @param name o nome da disciplina procurada
     * @return a disciplina encontrada
     * @throws EntityNotFoundException se a disciplina não for encontrada
     */
    public Subject findSubjectByName(String name) throws EntityNotFoundException {
        for (Subject subject : subjects) {
            if (subject.getName().equalsIgnoreCase(name)) {
                return subject;
            }
        }
        throw new EntityNotFoundException("Disciplina com nome '" + name + "' não encontrada.");
    }

    /**
     * Retorna a lista completa de disciplinas
     * @return ArrayList contendo todas as disciplinas
     */
    public ArrayList<Subject> getAllSubjects() {
        return subjects;
    }

    /**
     * Atualiza uma disciplina existente na lista com validações
     * @param subject a disciplina com dados atualizados
     * @throws InvalidNameException se o nome for inválido
     * @throws EntityNotFoundException se a disciplina não for encontrada
     */
    public void updateSubject(Subject subject) throws InvalidNameException, EntityNotFoundException {
        // Validações
        validateName(subject.getName());
        
        int index = subjects.indexOf(subject);
        if (index == -1) {
            throw new EntityNotFoundException("Disciplina com ID " + subject.getId() + " não encontrada para atualização.");
        }
        subjects.set(index, subject);
    }
}

