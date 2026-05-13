/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.controller;

import br.com.ifba.curso.entity.Curso;
import br.com.ifba.curso.service.ICursoService;
import br.com.ifba.curso.service.impl.CursoServiceImpl;

import java.util.List;

/**
 * Camada Controller para a entidade Curso.
 * Faz a ponte entre a View (telas) e o Service (regras de negócio).
 */
public class CursoController {

    // Service com as regras de negócio
    private ICursoService cursoService = new CursoServiceImpl();

    /**
     * Envia o curso para ser salvo pelo Service.
     * @return mensagem de resultado
     */
    public String salvar(Curso curso) {
        return cursoService.salvar(curso);
    }

    /**
     * Envia o curso para ser atualizado pelo Service.
     * @return mensagem de resultado
     */
    public String atualizar(Curso curso) {
        return cursoService.atualizar(curso);
    }

    /**
     * Envia o ID para remover o curso pelo Service.
     * @return mensagem de resultado
     */
    public String remover(Long id) {
        return cursoService.remover(id);
    }

    /**
     * Solicita a lista de todos os cursos ao Service.
     */
    public List<Curso> listarTodos() {
        return cursoService.listarTodos();
    }

    /**
     * Busca um curso pelo ID via Service.
     */
    public Curso buscarPorId(Long id) {
        return cursoService.buscarPorId(id);
    }
}
