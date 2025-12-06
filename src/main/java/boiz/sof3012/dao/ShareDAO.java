package boiz.sof3012.dao;

import boiz.sof3012.models.Share;

import java.util.List;

public interface ShareDAO extends GenericDAO<Share, Long> {
    List<Share> findSharesByVideoId(String videoId);
}
