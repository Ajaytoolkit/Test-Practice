package Test;

import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ajay","Ram","Montu");

        names.stream().map(name -> name.toUpperCase()).forEach(System.out::println);

        int[] intarr = {1,2,3,4};

        IntStream intStream = Arrays.stream(intarr);
        intStream.forEach(System.out::println);

        List<Integer> num = Arrays.asList(1, 2, 3, 2, 3, 4, 5);

        int sum = num.stream().reduce(0, (a, b) -> a + b);
        System.out.println(sum);

        // removing duplicate elements
        new HashSet<>(num).forEach(System.out::print);
        num.stream().distinct().forEach(System.out::println);

       List<List<String>> nestedList = Arrays.asList( Arrays.asList("a","b"),
                Arrays.asList("c","d"),
                Arrays.asList("e","f"));



       nestedList.stream().flatMap(list -> list.stream())
               .map(String ::toUpperCase).forEach(System.out::println);

       num.stream().distinct().forEach(System.out::println); //print uniq nums

       num.stream().map(n->n*n)     //square
               .forEach(System.out::println);

       num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);  //sorted

       // Collections.sort(num);

     List<String> strbasedonLength = names.stream().sorted(Comparator.comparingInt(String :: length))
             .toList();
        strbasedonLength.forEach(System.out::println); //print based on lengths

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        numbers.stream().filter(n -> n%2 == 0).forEach(System.out::println);


       Optional<Integer> minN =  numbers.stream().min(Comparator.naturalOrder());
        System.out.println(minN.get());


       Optional<Integer> first =  numbers.stream().filter(n -> n%2 ==0).findFirst();
        System.out.println("first "+first.get());


    }
}
