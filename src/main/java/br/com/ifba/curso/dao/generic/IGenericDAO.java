/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao.generic;

import java.util.List;

/**
 * Interface genérica do padrão DAO.
 * Define operações básicas para qualquer entidade.
 * @param <T> Tipo da entidade
 */
public interface IGenericDAO<T> {

    // Salva uma entidade no banco
    void salvar(T entidade);

    // Atualiza uma entidade existente
    void atualizar(T entidade);

    // Remove uma entidade pelo ID
    void remover(Long id);

    // Lista todas as entidades
    List<T> listarTodos();

    // Busca uma entidade pelo ID
    T buscarPorId(Long id);
}