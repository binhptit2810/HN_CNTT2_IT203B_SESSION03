import java.util.*;

record User4(String username, String email) {}

public class Bai05 {
    public static void main(String[] args) {

        List<User4> users = Arrays.asList(
                new User4("alexander", "a@gmail.com"),
                new User4("bob", "b@gmail.com"),
                new User4("charlotte", "c@gmail.com"),
                new User4("Benjamin", "d@gmail.com"),
                new User4("tom", "e@gmail.com"),
                new User4("william", "f@gmail.com")
        );

        users.stream()
                .sorted(Comparator.comparingInt((User4 u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}