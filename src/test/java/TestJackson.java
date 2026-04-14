import com.fasterxml.jackson.databind.ObjectMapper;

public class TestJackson {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        User user = new User("张三", 20);
        String json = mapper.writeValueAsString(user);
        System.out.println(json);
    }

    // 内部类
    static class User {
        public String name;
        public int age;
        public User() {}
        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
}