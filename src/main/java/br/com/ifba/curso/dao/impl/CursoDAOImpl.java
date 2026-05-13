/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao.impl;

import br.com.ifba.curso.dao.ICursoDAO;
import br.com.ifba.curso.dao.generic.impl.GenericDAOImpl;
import br.com.ifba.curso.entity.Curso;

/**
 * Implementação do DAO específico para a entidade Curso.
 * Herda todas as operações genéricas do GenericDAOImpl.
 */
public class CursoDAOImpl extends GenericDAOImpl<Curso> implements ICursoDAO {
    // Operações específicas de Curso podem ser implementadas aqui
}