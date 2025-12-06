package boiz.sof3012.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "Share")
public class Share implements Serializable {

    @Id // Khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Khóa tự tăng [cite: 63]
    @Column(name = "Id")
    private Long id; // Kiểu Long

    @Column(name = "Emails")
    private String emails; // Danh sách email được share

    @Temporal(TemporalType.DATE) // Chú thích cho trường thời gian [cite: 63]
    @Column(name = "ShareDate")
    private Date shareDate; // Kiểu Date

    // Ánh xạ quan hệ N-1 tới User
    @ManyToOne
    @JoinColumn(name = "Userld") // Khóa ngoại tới User
    private User user;

    // Ánh xạ quan hệ N-1 tới Video
    @ManyToOne
    @JoinColumn(name = "Videold") // Khóa ngoại tới Video
    private Video video;

    // Getters and Setters, Constructors...
}
