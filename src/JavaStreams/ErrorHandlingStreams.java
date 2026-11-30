package JavaStreams;

import java.util.List;

public class ErrorHandlingStreams {
    public static void main(String[] args) {
        List<String> book = List.of("Java", "Python", "C++");
        book.stream()
                .forEach(b -> {

                    try {
                        if (b.equals("Python"))
                            throw new RuntimeException("Invalid Book");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
    }
}
