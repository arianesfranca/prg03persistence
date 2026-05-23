/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao;

import br.com.ifba.curso.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository do Spring Data JPA para a entidade Curso.
 * O Spring gera automaticamente a implementação das operações
 * de banco de dados (salvar, atualizar, remover, listar, buscar).
 * Não é mais necessário implementar manualmente o DAO.
 */
@Repository
public interface ICursoDAO extends JpaRepository<Curso, Long> {
    // O Spring Data JPA já fornece automaticamente:
    // save(), findAll(), findById(), deleteById(), etc.
}