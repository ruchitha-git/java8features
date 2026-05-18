import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

class doubleeven implements Function<Integer,Integer> {
    public Integer apply(Integer n){
        return n*2;
    }

}
public class mapstream {
    public static void main(String[]args) {
        List<Integer> l = Arrays.asList(1, 2, 3, 4);
        Stream<Integer> s = l.stream();
        Stream<Integer>s1=l.stream();
        doubleeven obj=new doubleeven();
        s1.map(obj);
        s.forEach(System.out::println);


    }

}
