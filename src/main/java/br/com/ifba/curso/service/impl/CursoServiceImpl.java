/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.service.impl;

import br.com.ifba.curso.dao.ICursoDAO;
import br.com.ifba.curso.entity.Curso;
import br.com.ifba.curso.service.ICursoService;
import br.com.ifba.curso.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementação da camada Service para Curso.
 * Usa o Repository do Spring Data JPA via ICursoDAO.
 */
@Service
public class CursoServiceImpl implements ICursoService {

    // Spring injeta automaticamente o Repository
    @Autowired
    private ICursoDAO cursoDAO;

    /**
     * Valida e salva um novo curso.
     */
    @Override
    public String salvar(Curso curso) {
        if (StringUtil.isNuloOuVazio(curso.getNome())) {
            return "ERRO: O nome do curso é obrigatório!";
        }
        if (!StringUtil.tamanhoMinimo(curso.getNome(), 3)) {
            return "ERRO: O nome deve ter pelo menos 3 caracteres!";
        }
        if (!StringUtil.tamanhoMaximo(curso.getNome(), 100)) {
            return "ERRO: O nome deve ter no máximo 100 caracteres!";
        }
        try {
            // Spring Data usa save() no lugar de persist()
            cursoDAO.save(curso);
            return "Curso cadastrado com sucesso!";
        } catch (Exception e) {
            return "ERRO ao salvar: " + e.getMessage();
        }
    }

    /**
     * Valida e atualiza um curso existente.
     */
    @Override
    public String atualizar(Curso curso) {
        if (StringUtil.isNuloOuVazio(curso.getNome())) {
            return "ERRO: O nome do curso é obrigatório!";
        }
        if (!StringUtil.tamanhoMinimo(curso.getNome(), 3)) {
            return "ERRO: O nome deve ter pelo menos 3 caracteres!";
        }
        try {
            // save() também atualiza se o objeto já tiver ID
            cursoDAO.save(curso);
            return "Curso atualizado com sucesso!";
        } catch (Exception e) {
            return "ERRO ao atualizar: " + e.getMessage();
        }
    }

    /**
     * Remove um curso pelo ID.
     */
    @Override
    public String remover(Long id) {
        try {
            // Spring Data usa deleteById() no lugar de remove()
            cursoDAO.deleteById(id);
            return "Curso removido com sucesso!";
        } catch (Exception e) {
            return "ERRO ao remover: " + e.getMessage();
        }
    }

    /**
     * Lista todos os cursos cadastrados.
     */
    @Override
    public List<Curso> listarTodos() {
        // Spring Data usa findAll() no lugar de createQuery()
        return cursoDAO.findAll();
    }

    /**
     * Busca um curso pelo ID.
     */
    @Override
    public Curso buscarPorId(Long id) {
        // Spring Data usa findById() que retorna Optional
        return cursoDAO.findById(id).orElse(null);
    }
}