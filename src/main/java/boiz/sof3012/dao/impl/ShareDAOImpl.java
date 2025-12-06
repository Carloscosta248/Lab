package boiz.sof3012.dao.impl;

import boiz.sof3012.dao.ShareDAO;
import boiz.sof3012.models.Share;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class ShareDAOImpl extends AbstractDAOImpl<Share, Long> implements ShareDAO {

    @Override
    public List<Share> findSharesByVideoId(String videoId) {
        String jpql = "SELECT s FROM Share s WHERE s.video.id = :videoId";
        TypedQuery<Share> query = getEntityManager().createQuery(jpql, Share.class);
        query.setParameter("videoId", videoId);
        return query.getResultList();
    }
}
