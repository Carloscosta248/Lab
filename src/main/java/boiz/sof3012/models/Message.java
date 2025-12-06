package boiz.sof3012.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Message {
    private String text;
    private int type; // 0: Join, 1: Leave, 2: Chat
    private String sender;
    private int count; //Số người online
}
