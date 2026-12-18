package Generics_in_Methods;

public class Demo1 {
    public static void displayString(String value)
    {
        System.out.println(value);
    }
    public static void displayInteger(Integer value)
    {
        System.out.println(value);
    }

    public static void main(String[] args) {

        displayString( "Java");
        displayInteger( 100);
    }
}
