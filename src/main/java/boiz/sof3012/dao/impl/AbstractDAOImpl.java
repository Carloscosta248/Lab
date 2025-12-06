package boiz.sof3012.dao.impl;

import boiz.sof3012.dao.GenericDAO;
import jakarta.persistence.*;
import java.util.List;
import java.lang.reflect.ParameterizedType;

public abstract class AbstractDAOImpl<T, ID> implements GenericDAO<T, ID> {

    private final Class<T> entityClass;

    // Sử dụng EntityManagerFactory để quản lý kết nối CSDL (Cần cấu hình persistence.xml)
    private static final EntityManager entityManager =
            Persistence.createEntityManagerFactory("PolyOE").createEntityManager();

    @SuppressWarnings("unchecked")
    public AbstractDAOImpl() {
        this.entityClass = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }

    @Override
    public List<T> findAll() {
        String jpql = "SELECT o FROM " + entityClass.getSimpleName() + " o";
        TypedQuery<T> query = entityManager.createQuery(jpql, entityClass);
        return query.getResultList();
    }

    @Override
    public T findById(ID id) {
        return entityManager.find(entityClass, id);
    }

    @Override
    public T create(T entity) {
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(entity);
            entityManager.getTransaction().commit();
            return entity;
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new RuntimeException("Error creating entity: " + e.getMessage(), e);
        }
    }

    @Override
    public T update(T entity) {
        try {
            entityManager.getTransaction().begin();
            T updatedEntity = entityManager.merge(entity);
            entityManager.getTransaction().commit();
            return updatedEntity;
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new RuntimeException("Error updating entity: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(ID id) {
        try {
            entityManager.getTransaction().begin();
            T entity = findById(id);
            if (entity != null) {
                entityManager.remove(entity);
            }
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new RuntimeException("Error deleting entity: " + e.getMessage(), e);
        }
    }

    protected EntityManager getEntityManager() {
        return entityManager;
    }
}
