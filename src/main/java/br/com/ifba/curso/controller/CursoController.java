/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.controller;

import br.com.ifba.curso.entity.Curso;
import br.com.ifba.curso.service.ICursoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Camada Controller para Curso.
 * Faz a ponte entre a View e o Service, registrando logs das ações.
 */
@Component
public class CursoController {

    // Logger para registrar as ações do Controller
    private static final Logger log = LoggerFactory.getLogger(CursoController.class);

    @Autowired
    private ICursoService cursoService;

    public String salvar(Curso curso) {
        log.info("Controller: solicitação de salvar curso recebida");
        return cursoService.salvar(curso);
    }

    public String atualizar(Curso curso) {
        log.info("Controller: solicitação de atualizar curso recebida");
        return cursoService.atualizar(curso);
    }

    public String remover(Long id) {
        log.info("Controller: solicitação de remover curso ID: {}", id);
        return cursoService.remover(id);
    }

    public List<Curso> listarTodos() {
        log.info("Controller: solicitação de listar todos os cursos");
        return cursoService.listarTodos();
    }

    public Curso buscarPorId(Long id) {
        log.info("Controller: solicitação de buscar curso ID: {}", id);
        return cursoService.buscarPorId(id);
    }
}