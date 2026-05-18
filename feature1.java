interface a{
    default void java(){
        System.out.println("java");
    }
    static void python(){
        System.out.println("python");
    }
}
class b implements a{

}
public class feature1 {
    public static void main(String[]args){
        b sc=new b();
        sc.java();
        a.python();
    }
}
