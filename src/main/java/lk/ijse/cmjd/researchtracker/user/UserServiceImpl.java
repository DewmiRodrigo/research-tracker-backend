package lk.ijse.cmjd.researchtracker.user;
import jakarta.transaction.Transactional;
import lk.ijse.cmjd.researchtracker.util.Conversion;
import lk.ijse.cmjd.researchtracker.util.IDGen;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final Conversion conversion;
    private final BCryptPasswordEncoder passwordEncoder;
    @Override
    public void createUser(UserDTO dto) {
        var u = conversion.toUserEntity(dto);
        u.setId(IDGen.generateUserID());
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        u.setCreatedAt(LocalDateTime.now());
        userRepository.save(u);
    }
    @Override
    public void deleteUser(String id) throws Exception {
        if (!userRepository.existsById(id)) throw new Exception("User not found");
        userRepository.deleteById(id);
    }
    @Override
    public UserDTO getUser(String id) throws Exception {
        var u = userRepository.findById(id).orElseThrow(() -> new Exception("User not found"));
        return conversion.toUserDTO(u);
    }
    @Override
    public List<UserDTO> getAllUsers() { return userRepository.findAll().stream().map(conversion::toUserDTO).toList(); }
}
