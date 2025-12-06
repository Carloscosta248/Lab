package boiz.sof3012.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "Video")
public class Video {

    @Id // Khóa chính
    @Column(name = "Id")
    private String id; // Kiểu String

    @Column(name = "Title", columnDefinition = "nvarchar(255)")
    private String title;

    @Column(name = "Poster")
    private String poster;

    @Column(name = "Views")
    private Integer views; // Kiểu Integer

    @Column(name = "Description", columnDefinition = "nvarchar(255)")
    private String description;

    @Column(name = "Active")
    private Boolean active; // Kiểu Boolean

    // Ánh xạ quan hệ 1-N với Favorite (Video có nhiều Favorites)
    @OneToMany(mappedBy = "video")
    private List<Favorite> favorites;

    // Ánh xạ quan hệ 1-N với Share (Video có nhiều Shares)
    @OneToMany(mappedBy = "video")
    private List<Share> shares;
}
