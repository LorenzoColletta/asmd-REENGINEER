package a01a;

public class ConsoleLog implements Log {
    @Override
    public void info(String message) {
        System.out.println(message);
    }
}