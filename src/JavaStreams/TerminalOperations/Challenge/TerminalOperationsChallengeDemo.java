package JavaStreams.TerminalOperations.Challenge;

import JavaStreams.IntermediateOperations.PracticeProject.Books;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TerminalOperationsChallengeDemo {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book("The Midnight Library", 22.99, 1998, "Fiction"),
                new Book("The Lost Kingdom", 18.50, 2021, "Fantasy"),
                new Book("Murder on Maple Street", 54.99, 2019, "Mystery"),
                new Book("The World of Quantum", 24.00, 2023, "Science"),
                new Book("Forever Yours", 11.50, 2018, "Romance"),
                new Book("The Final Witness", 76.99, 2022, "Thriller"),
                new Book("Rise of the Ancient Kings", 20.00, 2017, "History"),
                new Book("Escape from the Jungle", 45.75, 1990, "Adventure"),
                new Book("Whispers in the Dark", 33.99, 1999, "Horror"),
                new Book("A Life Beyond Limits", 22.50, 2016, "Biography"),
                new Book("The Lost Kingdom", 18.50, 2021, "Fantasy"),
                new Book("Murder on Maple Street", 54.99, 2019, "Mystery"),
                new Book("The Midnight Library", 22.99, 1998, "Fiction"),
                new Book("Journey Through Space", 19.99, 2022, "Science"),
                new Book("Forever Yours", 11.50, 2018, "Romance")
        );

        // Total cost of all books in the bookstore
        Double bookCost = books.stream()
                .mapToDouble(book -> book.price)
                .reduce(0, Double::sum);
        System.out.println("Cost of all books: " + bookCost);

        // Collecting books into a list of titles
        List<String> bookTitles = books.stream()
                .map(book -> book.title)
                .toList();
        System.out.println("Book Title: " + bookTitles);

        // Grouping books by category
        Map<String, List<Book>> byCategory = books.stream()
//                .collect(Collectors.groupingBy(bookStringFunction));      //OR
                .collect(Collectors.groupingBy(Book::getCategory));         // This
        byCategory.forEach((category, bookList) -> {
            bookList.forEach(System.out::println);
        });
    }

    static Function<Book, String> bookStringFunction = new Function<Book, String>() {
        @Override
        public String apply(Book book) {
            return book.getCategory();
        }
    };
}
