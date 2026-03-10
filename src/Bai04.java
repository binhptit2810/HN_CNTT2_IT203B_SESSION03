import java.util.*;
import java.util.stream.Collectors;

record User3(String username, String email) {}

public class Bai04 {
    public static void main(String[] args) {

        List<User3> users = Arrays.asList(
                new User3("alice", "alice@gmail.com"),
                new User3("bob", "bob@yahoo.com"),
                new User3("alice", "alice2@gmail.com"),
                new User3("charlie", "charlie@gmail.com")
        );

        List<User3> uniqueUsers = users.stream()
                .collect(Collectors.toMap(User3::username, u -> u, (u1, u2) -> u1))
                .values()
                .stream()
                .toList();

        uniqueUsers.forEach(System.out::println);
    }
}