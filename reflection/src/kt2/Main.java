package kt2;

public class Main {
    public static void main(String[] args) {
        User ok = new User("alice", "alice", 25, 123);
        System.out.println(Validator.validate(ok)); // []

        User bad = new User(null, "very-long-nickname", 15, 999999);
        Validator.validate(bad).forEach(System.out::println);
    }
}