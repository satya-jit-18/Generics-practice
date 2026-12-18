package Generics_in_Interface;

interface printer<T>
{
    void print(T value);
}
class printString implements printer<String>
{

    @Override
    public void print(String value) {
        System.out.println(value);
    }
}
class printInteger implements printer<Integer>
{

    @Override
    public void print(Integer value) {
        System.out.println(value);
    }
}
public class Demo {
    public static void main(String[] args) {
        printer<String> p1 = new printString();
        p1.print("Java");

        printer<Integer> p2 = new printInteger();
        p2.print(100);
    }
}
