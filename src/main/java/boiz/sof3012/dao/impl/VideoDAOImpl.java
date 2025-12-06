package boiz.sof3012.dao.impl;

import boiz.sof3012.dao.GenericDAO;
import boiz.sof3012.dao.VideoDAO;
import boiz.sof3012.models.ReportDTO;
import boiz.sof3012.models.Video;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class VideoDAOImpl extends AbstractDAOImpl<Video, String> implements VideoDAO {
    @Override
    public List<Video> findActiveVideos() {
        String jpql = "select v from Video v where v.active = true";
        TypedQuery<Video> query = getEntityManager().createQuery(jpql, Video.class);
        return query.getResultList();
    }

    @Override
    public List<Video> findByKeyword(String keyword) {
        String jpql = "SELECT v FROM Video v WHERE v.title LIKE :kw";
        TypedQuery<Video> query = getEntityManager().createQuery(jpql, Video.class);
        query.setParameter("kw", "%" + keyword + "%");
        return query.getResultList();
    }

    @Override
    public List<Video> findTop10Favorites() {
        String jpql = "SELECT f.video FROM Favorite f GROUP BY f.video ORDER BY COUNT(f) DESC";
        return getEntityManager().createQuery(jpql, Video.class)
                .setMaxResults(10)
                .getResultList();
    }

    @Override
    public List<Video> findVideoNotLiked() {
        String jpql = "SELECT v FROM Video v WHERE v.favorites IS EMPTY";
        return getEntityManager().createQuery(jpql, Video.class).getResultList();
    }

    @Override
    public List<ReportDTO> getShareReport() {
        String jpql = "SELECT NEW boiz.sof3012.models.ReportDTO(" +
                " s.video.title, COUNT(s), MIN(s.shareDate), MAX(s.shareDate) " +
                ") FROM Share s GROUP BY s.video.title";
        return getEntityManager().createQuery(jpql, ReportDTO.class).getResultList();
    }

}
