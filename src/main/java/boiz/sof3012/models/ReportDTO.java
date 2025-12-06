package boiz.sof3012.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportDTO implements Serializable {
    private String title;       // Tiêu đề video
    private Long shareCount;    // Số lượt chia sẻ
    private Date firstShare;    // Ngày chia sẻ đầu tiên
    private Date lastShare;     // Ngày chia sẻ cuối cùng
}