import java.util.List;
import java.util.Arrays;
import java.util.function.Consumer;

class demo1 implements Consumer<Integer> {
    @Override
public void accept(Integer i)
    {
        System.out.println(i);

    }
}



public class functionalinterface {
    public static void main(String[]args){
        List<Integer>l=Arrays.asList(1,2,3,4);
        Consumer<Integer>obj=new demo1();
        l.forEach(obj);
    }
}
