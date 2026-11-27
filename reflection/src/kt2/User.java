package kt2;
//Тестовый класс
public class User {
    @NotNull
    private String username;

    @Length(max = 10)
    private String nickname;

    @Range(min = 18, max = 99)
    private Integer age;

    // Специально "неправильные" комбинации для проверки отсутствия падений
    @Length(max = 5)
    private Integer notAString;

    public User(String username, String nickname, Integer age, Integer notAString) {
        this.username = username;
        this.nickname = nickname;
        this.age = age;
        this.notAString = notAString;
    }
}