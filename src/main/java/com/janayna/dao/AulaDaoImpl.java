package com.janayna.dao;

import java.util.List;
import java.util.Optional;

import com.janayna.db.DBFactory;
import com.janayna.entities.Aula;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

public class AulaDaoImpl implements GenericDAO<Aula, Long> {

    @Override
    public Aula salvar(Aula entidade) {
        EntityManager em = DBFactory.criarEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(entidade);
            tx.commit();
            return entidade;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Aula> buscarPorId(Long id) {
        EntityManager em = DBFactory.criarEntityManager();

        try {
            Aula aula = em.find(Aula.class, id);
            return Optional.ofNullable(aula);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Aula> buscarTodos() {
        EntityManager em = DBFactory.criarEntityManager();

        try {
            String jpql = "SELECT a FROM Aula a";
            TypedQuery<Aula> query = em.createQuery(jpql, Aula.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Aula atualizar(Aula entidade) {
        EntityManager em = DBFactory.criarEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Aula aulaAtualizada = em.merge(entidade);
            tx.commit();
            return aulaAtualizada;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    @Override
    public void remover(Long id) {
        EntityManager em = DBFactory.criarEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Aula aulaParaRemover = em.find(Aula.class, id);
            if (aulaParaRemover != null) {
                em.remove(aulaParaRemover);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Aula> buscarPorCursoOrdenadas(Long cursoId) {
        EntityManager em = DBFactory.criarEntityManager();

        try {
            String jpql = "SELECT a FROM Aula a WHERE a.curso.id = :cursoId ORDER BY a.ordem ASC";
            TypedQuery<Aula> query = em.createQuery(jpql, Aula.class);
            query.setParameter("cursoId", cursoId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
