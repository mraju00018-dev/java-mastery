package Day1;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class InbuiltFun {

    public static void main(String[] args) {

        // 1. Predicate<T>
        // Checks a condition and returns true or false.

        Predicate<Integer> isEven = number -> number % 2 == 0;

        System.out.println("Predicate Example:");
        System.out.println(isEven.test(10)); // true
 


        // 2. Function<T, R>
        // Takes an input and returns a result.

        Function<Integer, Integer> square = number -> number * number;

        System.out.println("\nFunction Example:");
        System.out.println(square.apply(5)); // 25


        // 3. Consumer<T>
        // Takes an input but does not return anything.

        Consumer<String> display =
                message -> System.out.println("Message: " + message);

        System.out.println("\nConsumer Example:");
        display.accept("Keep practising Java!");


        // 4. Supplier<T>
        // Takes no input and supplies a value.

        Supplier<String> welcomeMessage =
                () -> "Welcome to functional interfaces!";

        System.out.println("\nSupplier Example:");
        System.out.println(welcomeMessage.get());
    }
}