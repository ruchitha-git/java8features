import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;



class reduce implements BinaryOperator<Integer>{
    public Integer apply(Integer K,Integer I){
        return K+I;
    }
}
public class reducestream {
    public static void main(String[]args){
        List<Integer>l= Arrays.asList(1,4,8,0,3);
        Stream<Integer> s= l.stream();
        Stream<Integer>s1=s.filter(i->i%2==0);
        Stream<Integer>s2=s1.map(n->n*2);
        BinaryOperator b=new reduce();
        int r=s2.reduce(0, b);
        System.out.println(r);

    }

}
