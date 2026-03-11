package bt;
import java.util.List;
import java.util.Optional;

record UserB3(String usernameB3, String emailB3) {}
class UserRepositoryB3 {
    List<UserB3> repoListB3 = List.of(
            new UserB3("alice", "alice@mail.com"),
            new UserB3("brian", "brian@mail.com"),
            new UserB3("claire", "claire@mail.com")
    );
    Optional<UserB3> findUserByUsernameB3(String usernameInputB3) {
        return repoListB3.stream().filter(r3 -> r3.usernameB3().equals(usernameInputB3))
                .findFirst();
    }
}
public class B3 {
    public static void main(String[] args) {
        UserRepositoryB3 repositoryB3 = new UserRepositoryB3();
        Optional<UserB3> resultB3 = repositoryB3.findUserByUsernameB3("alice");
        resultB3.ifPresent(u3 -> System.out.println("Welcome " + u3.usernameB3()));
        System.out.println(resultB3
                .map(x3 -> "")
                .orElse("Guest login"));
    }
}