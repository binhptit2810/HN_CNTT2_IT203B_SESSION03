record User(String username, String email, String status) {
}

public class Bai01 {
    public static void main(String[] args) {

        User[] users = {
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@gmail.com", "INACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE")
        };

        java.util.Arrays.stream(users).forEach(u -> System.out.println("Username: " + u.username() + " | Email: " + u.email() + " | Status: " + u.status()));
    }
}