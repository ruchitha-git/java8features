import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class streamhw {
    public static void main(String[]args){
        List<String> data= Arrays.asList("Riya","ram","ruchi","rani","rakesh");
        Stream<String>s2=data.stream().filter(name->name.startsWith("R")).map(name->name.toUpperCase());
        s2.forEach(System.out::println);
    }
}
