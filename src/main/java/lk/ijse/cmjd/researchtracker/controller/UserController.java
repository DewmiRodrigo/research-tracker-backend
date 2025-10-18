package lk.ijse.cmjd.researchtracker.controller;
import lk.ijse.cmjd.researchtracker.user.UserDTO;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import lk.ijse.cmjd.researchtracker.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAll(){ return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK); }
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> get(@PathVariable String id){ try { return new ResponseEntity<>(userService.getUser(id), HttpStatus.OK); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); } }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){ try { userService.deleteUser(id); return new ResponseEntity<>(HttpStatus.NO_CONTENT); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); } }
}
