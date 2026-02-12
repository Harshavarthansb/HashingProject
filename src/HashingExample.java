import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class User {
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return age == user.age && Objects.equals(name, user.name);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}

public class HashingExample {
    public static void main(String[] args) {

        Map<User, String> userMap = new HashMap<>();

        User user1 = new User("Alice", 25);
        User user2 = new User("Bob", 30);
        User user3 = new User("Alice", 25);

        userMap.put(user1, "Developer");
        userMap.put(user2, "Designer");
        userMap.put(user3, "Senior Developer");

        for (Map.Entry<User, String> entry : userMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
