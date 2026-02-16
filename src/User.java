public class User {
    String name;
    String surname;
    String username;
    Long password;
    int age;

    public User(String name, String surname, String username, Long password, int age) {
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.password = password;
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", username='" + username + '\'' +
                ", password=" + password +
                ", age=" + age +
                '}';
    }
}
