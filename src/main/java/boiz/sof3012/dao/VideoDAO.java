package boiz.sof3012.dao;

import boiz.sof3012.models.ReportDTO;
import boiz.sof3012.models.Video;

import java.util.List;

public interface VideoDAO extends GenericDAO<Video, String> {
    List<Video> findActiveVideos();

    //Tìm video theo từ khóa
    List<Video> findByKeyword(String keyword);

    //tìm video được yêu thích nhiều nhất
    List<Video> findTop10Favorites();

    //tìm video không ai thích
    List<Video> findVideoNotLiked();

    //lấy báo cáo chia sẻ
    List<ReportDTO> getShareReport();
}
