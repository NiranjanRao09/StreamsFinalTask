import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Streams04 {

    public static void main(String[] args){
        List<String>  heros= Arrays.asList("Prabhas","Mahesh","Jr NTR","Balayya","Mahesh","Yash","Prabhas");

//        Function<String,String> obj90=new Function<String, String>() {
//            @Override
//            public String apply(String s) {
//                return s.toLowerCase();
//            }
//        };

        heros.stream().filter(i->i.length()>=4 && i.length()<=7).distinct().map(i->i.toLowerCase()).sorted().forEach(System.out::println);



    }
}
