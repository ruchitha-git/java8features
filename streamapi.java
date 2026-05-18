import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class streamapi {
    public static void main(String[]args){
        List<Integer>l= Arrays.asList(1,2,3,6,8);
        Stream<Integer> s=l.stream();
        s.forEach(System.out::println);
    }
}
