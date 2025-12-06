package boiz.sof3012.websocket;

import jakarta.websocket.Session;
import jakarta.websocket.OnOpen;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnError;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/text/chat")
public class TextChatServerEndpoint {

    private static final Set<Session> sessions =
            Collections.synchronizedSet(new HashSet<Session>());

    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        broadcast("Hệ thống có người tham gia phòng chat: ");
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        broadcast(message);
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
        broadcast("Hệ thống có người vừa rời khỏi phòng chat");
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        try {
            sessions.remove(session);
            session.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void broadcast(String message) {
        sessions.forEach(session -> {
            if(session.isOpen()) {
                try {
                    session.getBasicRemote().sendText(message);
                }catch ( IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
