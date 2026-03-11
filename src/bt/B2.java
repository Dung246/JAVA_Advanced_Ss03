package bt;

import java.util.List;

record AccountB2(String usernameB2, String emailB2) {}

public class B2 {
    public static void main(String[] args) {
        List<AccountB2> accountListB2 = List.of(
                new AccountB2("anna", "anna@gmail.com"),
                new AccountB2("brian", "brian@yahoo.com"),
                new AccountB2("cindy", "cindy@gmail.com")
        );

        accountListB2.stream().filter(a2 -> a2.emailB2().endsWith("@gmail.com"))
                .forEach(a2 -> System.out.println(a2.usernameB2()));
    }
}
