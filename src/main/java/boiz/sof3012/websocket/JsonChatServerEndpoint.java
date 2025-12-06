package boiz.sof3012.websocket;

import boiz.sof3012.models.Message;
import jakarta.websocket.*; // Import gói websocket chính
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

// Khai báo Endpoint với URL có tham số và cấu hình Encoder/Decoder
@ServerEndpoint(
        value = "/json/chat/{username}",
        encoders = MessageEncoder.class,
        decoders = MessageDecoder.class
)
public class JsonChatServerEndpoint {

    private static final Map<String, Session> sessions = Collections.synchronizedMap(new HashMap<>());

    @OnOpen
    public void onOpen(@PathParam("username") String username, Session session) {
        if (sessions.containsKey(username)) {
            try {
                // Nếu trùng tên thì đá ra
                session.getBasicRemote().sendObject(new Message("Tên này đã có người dùng!", 0, "System", 0));
                session.close();
            } catch (Exception e) { e.printStackTrace(); }
        } else {
            sessions.put(username, session);
            // Gửi thông báo Join (Type 0)
            broadcast(new Message("đã tham gia phòng chat.", 0, username, sessions.size()));
        }
    }

    @OnMessage
    public void onMessage(Message message, Session session) {
        // Chat bình thường (Type 2)
        message.setCount(sessions.size());
        broadcast(message);
    }

    @OnClose
    public void onClose(@PathParam("username") String username, Session session) {
        sessions.remove(username);
        // Gửi thông báo Leave (Type 1)
        broadcast(new Message("đã rời phòng chat.", 1, username, sessions.size()));
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        // Xử lý lỗi nếu cần
    }

    private void broadcast(Message message) {
        sessions.values().forEach(session -> {
            if (session.isOpen()) {
                try {
                    session.getBasicRemote().sendObject(message);
                } catch (IOException | EncodeException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}