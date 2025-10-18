package lk.ijse.cmjd.researchtracker.auth;

import lk.ijse.cmjd.researchtracker.user.User;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import lk.ijse.cmjd.researchtracker.user.UserRole;
import lk.ijse.cmjd.researchtracker.util.IDGen;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/signup")
    public ResponseEntity<Map<String,Object>> signup(@RequestBody RegisterRequest req) {
        Map<String,Object> resp = new HashMap<>();
        if (req == null || req.getUsername() == null || req.getPassword() == null) {
            resp.put("message","username and password required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
        }

        String username = req.getUsername().trim();
        if (username.isEmpty()) {
            resp.put("message","username required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
        }

        if (userRepository.findByUsername(username).isPresent()) {
            resp.put("message","username already exists");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(resp);
        }

        User user = new User();
        user.setId(IDGen.generateUserID());
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(req.getPassword().trim()));
        user.setFullName(req.getFullName() == null ? "" : req.getFullName().trim());
        user.setRole(req.getRole() == null ? UserRole.MEMBER : req.getRole());
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);
        resp.put("message","user created");
        resp.put("id", user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody AuthRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );

            User u = userRepository.findByUsername(req.getUsername()).orElseThrow();
            String token = jwtUtil.generateToken(u.getUsername(), u.getRole().name());
            Map<String,Object> m = new HashMap<>();
            m.put("token", token);
            m.put("username", u.getUsername());
            m.put("role", u.getRole().name());
            return ResponseEntity.ok(m);

        } catch (BadCredentialsException ex) {
            Map<String,String> err = Map.of("message","Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(err);
        } catch (Exception ex) {
            Map<String,String> err = Map.of("message","Login failed: " + ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }
}
