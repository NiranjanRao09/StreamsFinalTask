import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.stream.Collectors;

public class Streams02 {

    public static void main(String[] args){


        Integer[] numbers=new Integer[]{5,12,14,18,20,12,24,26,28,30};
          int[] numbers03={5,12,14,18,20,12,24,26,28,30};
//        int[] numbers1={1,2,3,4,5};

//Function<Integer,IntStream> obj1=new Function<Integer, IntStream>() {
//    @Override
//    public IntStream apply(Integer integer) {
//        return IntStream.of(integer);
//    }
//};



//
//   int y=Arrays.stream(numbers1).filter(x->x%2!=0).sum();
//   System.out.println(z);

//       IntFunction<String> objs01=new IntFunction<String>() {
//           @Override
//           public String apply(int value) {
//
//               return value+"";
//           }
//       };



     Object[] arr=Arrays.stream(numbers03).distinct().filter(i-> i%2==0).filter(y->y>10).skip(3).limit(3).mapToObj(i -> "\"" + i + "\"").toArray();
     System.out.println(Arrays.toString(arr));


    }

}
