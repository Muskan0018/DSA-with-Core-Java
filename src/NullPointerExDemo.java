/*
    Optional is a container object that may or may not contain a non-null value.
    It was introduced in Java 8 to help avoid NullPointerException and make null handling easier.

In simple words, Optional tells us:
- A value is present.
- A value is not present (empty).

 */

import java.util.Optional;

public class NullPointerExDemo {
    public static void main(String[] args) {

        String name = "Virat";

     // method for handle the Null Pointer Exception (it is verbose method)
        if(name != null)
            System.out.println(name.length());
        else
            System.out.println("no name value");

//Concept-  Optionals (introduced in Java 8)
/*
        >  Optionals is a container object (Box).
        > in this box, it may contain a value or it may not even happen.
        > the actual value you need may be or it cannot happen again., that means there is NULL

        * If you use an object & if that object is Null, then you can declare it as Optionals.,
                 wrap it and send it.
        * If you are sending it wrapped in Optionals, then it means that whoever that value is
                going to the caller..,, he has to open this Box carefully as it may contain Null value.
 */

    // Creating Optional: by using Optional.of()
        Optional<String> optionalString = Optional.of("Java");
        System.out.println(optionalString);

    // Creating Optional: by using Optional.empty()
        Optional<String> empty = Optional.empty();
        System.out.println(empty);

    // / Creating Null Optional: by using Optional.ofNullable
        Optional<String> maybe = Optional.ofNullable(null);    // if you use Optional.of() instead of Optional.ofNullable()., the program will crash
        System.out.println(maybe);

// Checking Values
        System.out.println(optionalString.isPresent());
        System.out.println(maybe.isPresent());


        System.out.println(optionalString.isEmpty());
        System.out.println(maybe.isEmpty());

// Retrieve the Value
        // get() is used to retrieve the value (commonly not used)
        System.out.println(optionalString.get());
//        System.out.println(maybe.get());

        System.out.println("---------------- Safe Value Retrieval -------------");

        System.out.println("---- orElse() -----");

  // Safe Value Retrieval

        /*  orElse() evaluates its default argument even when a value is present.
         orElse("default-value") -> If a value is present, returns the value, otherwise returns other.
            Params: other – the value to be returned, if no value is present.
                 May be null.
            Returns:  the value, if present, otherwise other
         */
        System.out.println(optionalString.orElse("default"));
        System.out.println(maybe.orElse("default"));
        System.out.println(maybe.orElse(null));
        String temp = maybe.orElse("default");  // we can also this to variable & then use it easily

        /*
           agar aapko DEFAULT_VALUE return krni h toh - orElse() use kro
           agar aakpo function execute krna h jo default value return kre toh - orElseGet() use kro
         */


        /* orElseGet() evaluates the Supplier only when the Optional is empty.
             Returns the actual value if present; otherwise, calls a Supplier to generate a default value.
         orElseGet(<supplier>) -> If a value is present, returns the value, otherwise returns the result produced by the supplying function.

         */

        System.out.println("---- orElseGet() -----");

        String result = maybe.orElseGet(() -> {
            System.out.println("Generating Deault Value");
            return "default";
        });
        System.out.println(result);

        System.out.println("----- orElseThrow() -----");

        /*
          orElseThrow() -> Throws an exception if the Optional is empty.
          If a value is present, returns the value, otherwise throws an exception produced by the exception supplying function.
        */

        String newResult = maybe.orElseThrow(
                () -> new RuntimeException("Not Found")
        );
        System.out.println(newResult);
    }
}
