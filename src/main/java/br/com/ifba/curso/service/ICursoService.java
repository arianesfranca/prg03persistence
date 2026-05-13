/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.service;

import br.com.ifba.curso.entity.Curso;
import java.util.List;

/**
 * Interface da camada Service para a entidade Curso.
 * Define as regras de negócio disponíveis.
 */
public interface ICursoService {

    // Salva um curso após validar as regras de negócio
    String salvar(Curso curso);

    // Atualiza um curso após validar as regras de negócio
    String atualizar(Curso curso);

    // Remove um curso pelo ID
    String remover(Long id);

    // Lista todos os cursos
    List<Curso> listarTodos();

    // Busca um curso pelo ID
    Curso buscarPorId(Long id);
}