package bt;

import java.util.List;

record UserB1(String username, String email, String status) {}

public class B1 {
    public static void main(String[] args) {
        List<UserB1> userListB1 = List.of(
                new UserB1("alice", "alice@example.com", "ACTIVE"),
                new UserB1("bob", "bob@example.com", "INACTIVE"),
                new UserB1("charlie", "charlie@example.com", "ACTIVE")
        );
        userListB1.forEach(u1 ->
                System.out.println("Username: " + u1.username() + ", Email: " + u1.email() + ", Status: " + u1.status())
        );
    }
}