/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao.impl;

import br.com.ifba.curso.dao.ICursoDAO;
import br.com.ifba.curso.entity.Curso;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

/**
 * Implementação do padrão DAO para a entidade Curso.
 * Contém a lógica real de acesso ao banco de dados via JPA.
 */
public class CursoDAOImpl implements ICursoDAO {

    // Fábrica de conexões com o banco, usa o persistence-unit do persistence.xml
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("prg03PU");

    /**
     * Salva um novo curso no banco de dados.
     */
    @Override
    public void salvar(Curso curso) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(curso); // insere o registro no banco
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback(); // desfaz em caso de erro
            throw new RuntimeException("Erro ao salvar curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Atualiza um curso existente no banco de dados.
     */
    @Override
    public void atualizar(Curso curso) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(curso); // atualiza o registro existente
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao atualizar curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Remove um curso do banco pelo ID.
     */
    @Override
    public void remover(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Curso curso = em.find(Curso.class, id); // busca pelo ID primeiro
            if (curso != null) {
                em.remove(curso); // remove o registro
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Lista todos os cursos cadastrados no banco.
     */
    @Override
    public List<Curso> listarTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            // JPQL: linguagem de consulta do JPA
            return em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar cursos: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Busca um curso específico pelo ID.
     */
    @Override
    public Curso buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Curso.class, id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}