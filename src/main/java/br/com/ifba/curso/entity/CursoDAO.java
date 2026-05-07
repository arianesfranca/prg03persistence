/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.entity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

/**
 * Classe DAO (Data Access Object) responsável por realizar
 * todas as operações de banco de dados da entidade Curso.
 */
public class CursoDAO {

    // EntityManagerFactory cria conexões com o banco.
    // "prg03PU" é o nome da persistence-unit do persistence.xml
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("prg03PU");

    /**
     * Salva um novo curso no banco de dados.
     * @param curso Objeto Curso a ser salvo
     */
    public void salvar(Curso curso) {
        // EntityManager é quem executa as operações no banco
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();   // inicia a transação
            em.persist(curso);             // insere o curso no banco
            em.getTransaction().commit();  // confirma a transação
        } catch (Exception e) {
            // Se der erro, desfaz tudo que foi feito na transação
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar curso: " + e.getMessage(), e);
        } finally {
            em.close(); // sempre fecha o EntityManager
        }
    }

    /**
     * Atualiza um curso já existente no banco de dados.
     * @param curso Objeto Curso com os dados atualizados
     */
    public void atualizar(Curso curso) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(curso); // merge atualiza o registro existente
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Erro ao atualizar curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Remove um curso do banco de dados pelo ID.
     * @param id ID do curso a ser removido
     */
    public void remover(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Busca o curso pelo ID antes de remover
            Curso curso = em.find(Curso.class, id);
            if (curso != null) {
                em.remove(curso); // remove o curso encontrado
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
     * Busca todos os cursos cadastrados no banco.
     * @return Lista com todos os cursos
     */
    public List<Curso> listarTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            // JPQL: linguagem de consulta do JPA, parecida com SQL
            return em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar cursos: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Busca um curso específico pelo ID.
     * @param id ID do curso
     * @return Objeto Curso encontrado, ou null se não existir
     */
    public Curso buscarPorId(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Curso.class, id); // find busca pelo ID (chave primária)
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar curso: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Fecha a fábrica de conexões quando não for mais necessária.
     */
    public void fechar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}