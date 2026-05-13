/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.dao.generic.impl;

import br.com.ifba.curso.dao.generic.IGenericDAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * Implementação genérica do padrão DAO.
 * Contém a lógica de acesso ao banco reutilizável para qualquer entidade.
 * @param <T> Tipo da entidade
 */
public class GenericDAOImpl<T> implements IGenericDAO<T> {

    // Fábrica de conexões com o banco
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("prg03PU");

    // Classe da entidade (ex: Curso.class), descoberta automaticamente
    private Class<T> classeEntidade;

    @SuppressWarnings("unchecked")
    public GenericDAOImpl() {
        // Descobre automaticamente o tipo T em tempo de execução
        this.classeEntidade = (Class<T>) ((ParameterizedType)
            getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Salva uma entidade no banco de dados.
     */
    @Override
    public void salvar(T entidade) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Atualiza uma entidade existente no banco.
     */
    @Override
    public void atualizar(T entidade) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entidade);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao atualizar: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Remove uma entidade pelo ID.
     */
    @Override
    public void remover(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            T entidade = em.find(classeEntidade, id);
            if (entidade != null) {
                em.remove(entidade);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Lista todas as entidades do banco.
     */
    @Override
    public List<T> listarTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            String jpql = "SELECT e FROM " + classeEntidade.getSimpleName() + " e";
            return em.createQuery(jpql, classeEntidade).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Busca uma entidade pelo ID.
     */
    @Override
    public T buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(classeEntidade, id);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}