package bt;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

record MemberB4(String usernameB4, String emailB4) {}

public class B4 {
    public static void main(String[] args) {
        List<MemberB4> memberListB4 = List.of(
                new MemberB4("adam", "adam@mail.com"),
                new MemberB4("bella", "bella@mail.com"),
                new MemberB4("adam", "adam2@mail.com"),
                new MemberB4("david", "david@mail.com"),
                new MemberB4("bella", "bella2@mail.com")
        );

        List<MemberB4> uniqueListB4 = memberListB4.stream()
                .collect(Collectors.toMap(
                        m4 -> m4.usernameB4(),
                        m4 -> m4,
                        (oldValB4, newValB4) -> oldValB4
                ))
                .values()
                .stream()
                .toList();

        uniqueListB4.forEach(u4 ->
                System.out.println(u4.usernameB4() + " - " + u4.emailB4())
        );
    }
}