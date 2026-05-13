/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao;

import br.com.ifba.curso.dao.generic.IGenericDAO;
import br.com.ifba.curso.entity.Curso;

/**
 * Interface DAO específica para a entidade Curso.
 * Herda as operações genéricas do IGenericDAO.
 */
public interface ICursoDAO extends IGenericDAO<Curso> {
    // Operações específicas de Curso podem ser adicionadas aqui
}