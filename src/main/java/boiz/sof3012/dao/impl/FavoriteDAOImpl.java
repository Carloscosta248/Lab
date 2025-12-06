package boiz.sof3012.dao.impl;

import boiz.sof3012.dao.FavoriteDAO;
import boiz.sof3012.models.Favorite;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class FavoriteDAOImpl extends AbstractDAOImpl<Favorite, Long> implements FavoriteDAO {

    @Override
    public List<Favorite> findFavoritesByUserId(String userId) {
        String jpql = "SELECT f FROM Favorite f WHERE f.user.id = :userId";
        TypedQuery<Favorite> query = getEntityManager().createQuery(jpql, Favorite.class);
        query.setParameter("userId", userId);
        return query.getResultList();
    }

    // Phương thức kiểm tra đã favorite chưa
    @Override
    public Favorite findByUserAndVideo(String userId, String videoId) {
        String jpql = "SELECT f FROM Favorite f WHERE f.user.id = :userId AND f.video.id = :videoId";
        TypedQuery<Favorite> query = getEntityManager().createQuery(jpql, Favorite.class);
        query.setParameter("userId", userId);
        query.setParameter("videoId", videoId);
        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
