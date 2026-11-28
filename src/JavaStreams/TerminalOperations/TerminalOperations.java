package JavaStreams.TerminalOperations;

//Terminal Operations are ran after the Intermediate Operations

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperations {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(18, 10, 20, 25, 30, 40, 50, 65);

/* reduce() - Used to combine all elements into a single value by repeatedly applying an operation.
            acc → accumulator (stores the running result)
            curr → current element
            0 → initial value
        Common uses: sum, product, maximum, grouping, combining data.
 */
        Stream<Integer> integerStream = numbers.stream();
//        int sum = integerStream.reduce(0, (acc, curr) -> acc + curr);    // OR below
        int sum = integerStream.reduce(0, Integer::sum);
        System.out.println("Sum of given numbers: " + sum);

     // Shorthand method
        int total = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("(By using shorthand method) total : " + total);

        // collect() - In Java Streams, collect() is used to gather stream elements into a collection or another result.
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();   // or .collect(Collectors.toList());
        System.out.println("Even Numbers (through .toList): " + evenNumbers);

        Set<Integer> oddNumbersSet = numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toSet());
        System.out.println("Odd Numbers (through .toSet): " + oddNumbersSet);

// find() - Finds the first element that satisfies a condition.
           // findFirst() - return the first element of the Stream
        System.out.println("findFirst return the 1st element of the Stream: " + numbers.stream()
                .findFirst()
                .get()
        );
   // findAny()- return the any element from the Stream
        System.out.println("findAny return the any element of the Stream: " +
                numbers.stream()
                        .findAny()
                        .get()
        );

// match() - Used mainly with strings to match a pattern (usually a regular expression).
    // anyMatch(predicate) - Returns whether any elements of this stream match the provided predicate.
    // allMatch(predicate) - Returns true whether all elements of this stream match the provided predicate
    // noneMatch(predicate) -  Returns true whether no elements of this stream match the provided predicate.
        boolean has40 = numbers.stream()
                .anyMatch(n -> n == 41);
        System.out.println("Any Match: " + has40);

        /* iteration()- Iteration means going through elements one by one.
          Common Methods:
               forEach() - Performs an action on each element
               for...of	- Loops through iterable values
               map() - Transforms elements
               filter() - Selects elements based on a condition
         */

        numbers.stream()
                .forEach(System.out::println);
    }
}
