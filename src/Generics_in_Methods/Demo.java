package Generics_in_Methods;

public class Demo {
    public static void main(String[] args) {

       String y = getResult("Hello");
       int z = getResult(20);
        System.out.println(y);

        printPair(10,"Hello");
    }
    public static <T> T getResult(T x)
    {
        return x;
    }

    public static <T,U>void printPair(T first , U second)
    {
        System.out.println(first+" , "+ second);
    }
}
