package boiz.sof3012.dao; // (Bạn có thể đặt tên package là dao)

import java.util.List;
import boiz.sof3012.models.User;


public interface UserDAO extends  GenericDAO<User, String>{
    User findByEmail(String email);
    User checkLogin(String id, String password);
    User findByIdOrEmail(String usernameOrEmail);
}