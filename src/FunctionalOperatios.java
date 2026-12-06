import java.util.Optional;

public class FunctionalOperatios {
    public static void main(String[] args) {

        Optional<String> name = Optional.of("Virat Kohli");
        Optional<String> nullOptional = Optional.ofNullable(null);

 /*
         ifPresent(consumer) is a method of the Optional class that
           executes an action only when a value is present.

         In simple words:
         - If a value exists → execute the code.
         - If the value is empty → do nothing.

        Basic syntax:
           optional.ifPresent(value -> {
                // Execute code if value is present
           });
 */
        System.out.println("------ ifPresent() ------");

        name.ifPresent(value -> {
            System.out.println(value);
            System.out.println("Hey King");
        });
             // or
        name.ifPresent(System.out::println);

        nullOptional.ifPresent(val -> {     // both line 30 & 31 should not print b/c of empty optional
            System.out.println(val);
            System.out.println("null");
        });

        System.out.println();
        System.out.println("----- map() -----");

        // map() -> Used to transform the value inside Optional.

        Optional<String> result = name.map(String::toUpperCase);
        System.out.println(result);
                             // or
        String upperCase = String.valueOf(nullOptional.map(val1 -> val1.toUpperCase()));   // this give default as output
        System.out.println(upperCase);

        System.out.println();
        System.out.println("----- filter() -----");

        /*
         filter() -> Used to check a condition and keep the value only
                      if the condition is true.
         */

        Optional<String> filteredName = name.filter(n -> n.startsWith("V"));
        filteredName.ifPresent(System.out::println);
               // or
        name.filter(n -> n.startsWith("V"))
                .ifPresent(System.out::println);
               // or
        name.filter(n -> true)     // simplify version
                .ifPresent(System.out::println);

// Combine all Operations ( ifPresent(), map() & filter())
        System.out.println();
        System.out.println("------ Combine All Operations ------");

        name.filter(n -> n.startsWith("V"))
                .map(String::toUpperCase)
                .ifPresent(System.out::println);
    }
}
