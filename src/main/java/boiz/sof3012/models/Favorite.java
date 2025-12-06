package boiz.sof3012.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "Favorite", uniqueConstraints = { // Cặp (Userld, Videold) là duy nhất [cite: 54]
        @UniqueConstraint(columnNames = {"Userld", "Videold"})
})
public class Favorite implements Serializable { // Cần Serializable do là bảng kết hợp

    @Id // Khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Khóa tự tăng [cite: 63]
    @Column(name = "Id")
    private Long id; // Kiểu Long

    @Temporal(TemporalType.DATE) // Chú thích cho trường thời gian [cite: 63]
    @Column(name = "LikeDate")
    private Date likeDate; // Kiểu Date

    // Ánh xạ quan hệ N-1 tới User
    @ManyToOne
    @JoinColumn(name = "Userld") // Khóa ngoại tới User
    private User user;

    // Ánh xạ quan hệ N-1 tới Video
    @ManyToOne
    @JoinColumn(name = "Videold") // Khóa ngoại tới Video
    private Video video;
}
