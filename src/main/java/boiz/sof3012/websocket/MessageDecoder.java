package boiz.sof3012.websocket;

import boiz.sof3012.models.Message;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.DecodeException;
import jakarta.websocket.Decoder;
import jakarta.websocket.EndpointConfig;

public class MessageDecoder implements Decoder.Text<Message> {
    private static ObjectMapper mapper = new ObjectMapper();

    @Override
    public Message decode(String s) throws DecodeException {
        try {
            return mapper.readValue(s, Message.class);
        } catch (Exception e) {
            throw new DecodeException(s, "Unable to decode", e);
        }
    }

    @Override public boolean willDecode(String s) {return (s != null); }
    @Override public void init(EndpointConfig config) {}
    @Override public void destroy() {}
}
