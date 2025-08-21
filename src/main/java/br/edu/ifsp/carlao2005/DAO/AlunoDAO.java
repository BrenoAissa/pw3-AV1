package br.edu.ifsp.carlao2005.DAO;

import br.edu.ifsp.carlao2005.MODELO.Aluno;
import jakarta.persistence.*;
import java.util.List;

public class AlunoDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Registro");

    public void salvar(Aluno aluno) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(aluno);
        em.getTransaction().commit();
        em.close();
    }

    public void excluir(Long id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Aluno aluno = em.find(Aluno.class, id);
        if (aluno != null) {
            em.remove(aluno);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void atualizar(Aluno aluno) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(aluno);
        em.getTransaction().commit();
        em.close();
    }

    public List<Aluno> buscarPorNome(String nome) {
        EntityManager em = emf.createEntityManager();
        List<Aluno> alunos = em.createQuery("SELECT a FROM Aluno a WHERE a.nome LIKE :nome", Aluno.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
        em.close();
        return alunos;
    }

    public List<Aluno> listarTodos() {
        EntityManager em = emf.createEntityManager();
        List<Aluno> alunos = em.createQuery("SELECT a FROM Aluno a", Aluno.class).getResultList();
        em.close();
        return alunos;
    }
}
