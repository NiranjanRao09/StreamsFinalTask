import java.util.Arrays;
import java.util.function.DoubleFunction;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class Stream03 {
    public static void main(String[] args){
        String name="Stream operations are powerful!";
        int[] res=name.chars().skip(7).limit(10).distinct().toArray();
        System.out.println(Arrays.toString(res));




        double[] temps={28.5,31.5,30.0,33.8,31.2,36.5,38.0,40.1};

        DoubleFunction<String> obj890=new DoubleFunction<String>() {
            @Override
            public String apply(double value) {
                return  value + "°C";
            }
        };

        Object[]  result=Arrays.stream(temps)
                .filter(i->i>30.0)
                .distinct()
                .skip(1)
                .limit(3)
                .mapToObj(obj890)
                .toArray();

        System.out.println(Arrays.toString(result));

















    }


}
