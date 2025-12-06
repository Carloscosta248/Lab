package boiz.sof3012.dao;

import boiz.sof3012.models.Favorite;

import java.util.List;

public interface FavoriteDAO extends GenericDAO<Favorite, Long> {
    // Phương thức phục vụ Bài 3: Liệt kê các video yêu thích của một người dùng [cite: 76, 77]
    List<Favorite> findFavoritesByUserId(String userId);

    // Phương thức kiểm tra đã favorite chưa
    Favorite findByUserAndVideo(String userId, String videoId);
}
