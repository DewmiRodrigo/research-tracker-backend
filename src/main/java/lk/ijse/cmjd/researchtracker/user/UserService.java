package lk.ijse.cmjd.researchtracker.user;
import java.util.List;
public interface UserService {
    void createUser(UserDTO dto);
    void deleteUser(String id) throws Exception;
    UserDTO getUser(String id) throws Exception;
    List<UserDTO> getAllUsers();
}

