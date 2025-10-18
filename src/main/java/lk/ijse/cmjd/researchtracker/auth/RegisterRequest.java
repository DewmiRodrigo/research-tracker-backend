package lk.ijse.cmjd.researchtracker.auth;
import lk.ijse.cmjd.researchtracker.user.UserRole;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterRequest {
    private String username;
    private String password;
    private String fullName;
    private UserRole role;
    public RegisterRequest() {}

}
