import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

class ab implements Predicate<Integer>{
    public boolean test(Integer i){
        return i%2==0;
    }
}
public class filterstream {
    public static void main(String[]args){
        List<Integer>l= Arrays.asList(1,2,3,4);
        Stream<Integer> s=l.stream();
        ab sc=new ab();
        s.filter(sc).forEach(System.out::println);
    }

}
