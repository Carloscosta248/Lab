package boiz.sof3012.dao.impl;

import java.util.List;

import boiz.sof3012.dao.UserDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import boiz.sof3012.models.User;
import boiz.sof3012.config.XJPA;

public class UserDAOImpl extends AbstractDAOImpl<User, String> implements UserDAO {

    EntityManager em = XJPA.getEntityManager();

    @Override
    public List<User> findAll() {
        String jpql = "SELECT o FROM User o";
        TypedQuery<User> query = em.createQuery(jpql, User.class);
        return query.getResultList();
    }

    @Override
    public User findById(String id) {
        return em.find(User.class, id);
    }

    @Override
    public User create(User entity) {
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
            return entity; // ❤ RETURN!!
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public User update(User entity) {
        try {
            em.getTransaction().begin();
            User merged = em.merge(entity);
            em.getTransaction().commit();
            return merged; // ❤ RETURN merged OBJECT!!
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void deleteById(String id) {
        try {
            em.getTransaction().begin();
            User entity = em.find(User.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public User findByEmail(String email) {
        String jpql = "SELECT u FROM User u WHERE u.email = :email";
        TypedQuery<User> query = getEntityManager().createQuery(jpql, User.class);
        query.setParameter("email", email);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null; // Không tìm thấy
        }
    }

    @Override
    public User findByIdOrEmail(String usernameOrEmail) {
        String jpql = "SELECT u FROM User u WHERE u.id = :key OR u.email = :key";
        TypedQuery<User> query = getEntityManager().createQuery(jpql, User.class);
        query.setParameter("key", usernameOrEmail);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    @Override
    public User checkLogin(String id, String password) {
        String jpql = "SELECT u FROM User u WHERE u.id = :id AND u.password = :password";
        TypedQuery<User> query = getEntityManager().createQuery(jpql, User.class);
        query.setParameter("id", id);
        query.setParameter("password", password);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
