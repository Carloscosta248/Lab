package boiz.sof3012.models;

// Đã đổi sang jakarta.persistence
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "Users")
public class User {
    @Id // Khóa chính
    @Column(name = "Id")
    private String id; // Kiểu String

    @Column(name = "Password")
    private String password;

    @Column(name = "Email", unique = true) // Column email là duy nhất [cite: 55]
    private String email;

    @Column(name = "Fullname", columnDefinition = "nvarchar(50)")
    private String fullname;

    @Column(name = "Admin")
    private Boolean admin; // Kiểu Boolean

    // Ánh xạ quan hệ 1-N với Favorite (User có nhiều Favorites)
    @OneToMany(mappedBy = "user")
    private List<Favorite> favorites;

    // Ánh xạ quan hệ 1-N với Share (User có nhiều Shares)
    @OneToMany(mappedBy = "user")
    private List<Share> shares;
}