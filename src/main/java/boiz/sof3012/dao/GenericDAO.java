package boiz.sof3012.dao;

import java.util.List;

public interface GenericDAO<T, ID>{
    List<T> findAll();

    T findById(ID id);

    T create(T entity);

    T update(T entity);

    void deleteById(ID id);
}
