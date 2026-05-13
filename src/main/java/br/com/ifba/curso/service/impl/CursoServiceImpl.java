/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.service.impl;

import br.com.ifba.curso.dao.ICursoDAO;
import br.com.ifba.curso.dao.impl.CursoDAOImpl;
import br.com.ifba.curso.entity.Curso;
import br.com.ifba.curso.service.ICursoService;
import br.com.ifba.curso.util.StringUtil;

import java.util.List;

/**
 * Implementação da camada Service para a entidade Curso.
 * Contém as regras de negócio e validações usando StringUtil.
 */
public class CursoServiceImpl implements ICursoService {

    // DAO para acesso ao banco de dados
    private final ICursoDAO cursoDAO = new CursoDAOImpl();

    /**
     * Valida e salva um novo curso.
     * @param curso
     * @return mensagem de sucesso ou erro
     */
    @Override
    public String salvar(Curso curso) {
        // Validação usando StringUtil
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
            cursoDAO.salvar(curso);
            return "Curso cadastrado com sucesso!";
        } catch (Exception e) {
            return "ERRO ao salvar: " + e.getMessage();
        }
    }

    /**
     * Valida e atualiza um curso existente.
     * @param curso
     * @return mensagem de sucesso ou erro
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
            cursoDAO.atualizar(curso);
            return "Curso atualizado com sucesso!";
        } catch (Exception e) {
            return "ERRO ao atualizar: " + e.getMessage();
        }
    }

    /**
     * Remove um curso pelo ID.
     * @param id
     * @return mensagem de sucesso ou erro
     */
    @Override
    public String remover(Long id) {
        try {
            cursoDAO.remover(id);
            return "Curso removido com sucesso!";
        } catch (Exception e) {
            return "ERRO ao remover: " + e.getMessage();
        }
    }

    /**
     * Lista todos os cursos cadastrados.
     * @return 
     */
    @Override
    public List<Curso> listarTodos() {
        return cursoDAO.listarTodos();
    }

    /**
     * Busca um curso pelo ID.
     * @param id
     * @return 
     */
    @Override
    public Curso buscarPorId(Long id) {
        return cursoDAO.buscarPorId(id);
    }
}