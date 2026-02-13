import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Streams05 {

    public static  void main(String[] args){

        String task="45 32 67 89 12 90 5 100";

        ToIntFunction<String> objs01=new ToIntFunction<String>() {
            @Override
            public int applyAsInt(String  value) {
                return Integer.parseInt(value);
            }
        };

        OptionalInt min=Arrays.stream(task.split(" "))
                .mapToInt(objs01)
                .min();
        System.out.println(min);


      Function<String,Integer> objs012=new Function<String, Integer>() {
          @Override
          public Integer apply(String s) {
              return s.length();
          }
      };
       Comparator<String> obj9=new Comparator<String>() {
           @Override
           public int compare(String o1, String o2) {
               return o2.length()-o1.length();
           }
       };

      String sentence="Coding with Streams is Excellent and super fun";
      Object[] arr1=Arrays.stream(sentence.split(" "))
              .sorted(obj9)
              .limit(1)
              .toArray();
      System.out.println(arr1[0]);













    }
}
