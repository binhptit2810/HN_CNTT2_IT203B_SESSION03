import java.util.*;

record User2(String username, String email) {}

class UserRepository {

    List<User2> users = Arrays.asList(
            new User2("alice", "alice@gmail.com"),
            new User2("bob", "bob@yahoo.com"),
            new User2("charlie", "charlie@gmail.com")
    );

    public Optional<User2> findUserByUsername(String username) {
        return users.stream()
                .filter(u -> u.username().equals(username))
                .findFirst();
    }
}

public class Bai03 {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        Optional<User2> user = repo.findUserByUsername("alice");
        user.ifPresentOrElse(u -> System.out.println("Welcome " + u.username()), () -> System.out.println("Guest login"));
    }
}