package bt;


import java.util.List;
import java.util.Comparator;

record ProfileB5(String usernameB5, String emailB5) {}

public class B5 {
    public static void main(String[] args) {
        List<ProfileB5> profileListB5 = List.of(
                new ProfileB5("alexander", "alex@mail.com"),
                new ProfileB5("ben", "ben@mail.com"),
                new ProfileB5("charlotte", "charlotte@mail.com"),
                new ProfileB5("daniel", "daniel@mail.com"),
                new ProfileB5("benjamin", "benjamin@mail.com"),
                new ProfileB5("leo", "leo@mail.com")
        );

        profileListB5.stream()
                .sorted(Comparator.comparingInt(p5 -> p5.usernameB5().length()).reversed())
                .limit(3)
                .forEach(p5 -> System.out.println(p5.usernameB5()));
    }
}