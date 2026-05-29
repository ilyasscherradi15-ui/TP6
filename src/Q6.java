import java.util.function.Consumer;

public class Q6 {
    public static void main(String[] args) {
        // Expression lambda de type Consumer
       Consumer<String>AfficheMsg = s-> System.out.println("Message:"+s);

        // Tests
        AfficheMsg.accept("Bonjour");
        AfficheMsg.accept("Java");
        AfficheMsg.accept("Programmation");
    }
}