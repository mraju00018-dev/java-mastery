//package Day2;
import java.util.*;
import java.util.stream.Stream;
public class StreameAPI {
    public static void main(String[] args) {
        List<Integer> lis =  Arrays.asList(4,6,2,4,1,8);
        // Consumer<Integer> con = (n)->System.out.println(n);
        // lis.forEach(con);
        //lis.forEach(n->System.out.println(n));

        Stream<Integer> s1 = lis.stream();
        //s1.forEach(n->System.out.println(n)); // It can be used only once
        //Predicate<Integer> isEven = (i)-> i%2==0;
        //num.filter(isEven);
        Stream<Integer> s2 = s1.filter(n-> n%2==0);
        //Function<Integer,Integer> fun =  (n)->n*n;
        //Stream<Integer> s3 = s2.map(fun);
        Stream<Integer> s3 = s2.map(n->n*n);
        s3.forEach(n->System.out.println(n));
        lis.stream()
                    .filter(n -> n % 2 == 0)
                    .map(n -> n * n)
                    .forEach(System.out::println);

    }
}
