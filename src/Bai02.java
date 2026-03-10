import java.util.Arrays;

record User1(String username, String email) {}

public class Bai02 {
    public static void main(String[] args) {

        User3[] users = {
                new User3("alice", "alice@gmail.com"),
                new User3("bob", "bob@yahoo.com"),
                new User3("charlie", "charlie@gmail.com")
        };

        Arrays.stream(users).filter(u -> u.email().endsWith("@gmail.com")).forEach(u -> System.out.println(u.username()));
    }
}