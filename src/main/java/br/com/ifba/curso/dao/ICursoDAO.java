/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao;

import br.com.ifba.curso.entity.Curso;
import java.util.List;

/**
 * Interface do padrão DAO para a entidade Curso.
 * Define o contrato das operações de banco de dados.
 */
public interface ICursoDAO {

    // Salva um novo curso no banco
    void salvar(Curso curso);

    // Atualiza um curso existente no banco
    void atualizar(Curso curso);

    // Remove um curso pelo ID
    void remover(Long id);

    // Retorna todos os cursos cadastrados
    List<Curso> listarTodos();

    // Busca um curso pelo ID
    Curso buscarPorId(Long id);
}
