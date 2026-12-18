package Generics_in_Methods;

public class Demo2 {

    public static<T>void display(T value)
    {
        System.out.println(value);
    }

    public static void main(String[] args) {

        display("Java");
        display(100);
    }
}
