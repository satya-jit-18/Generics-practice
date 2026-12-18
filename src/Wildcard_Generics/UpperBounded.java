package Wildcard_Generics;

import java.util.List;

public class UpperBounded {
    public static  void display(List<?extends Number>numbers)
    {
        System.out.println(numbers);
    }

    public static void main(String[] args) {

        display(List.of(10,20,30));
        display(List.of(2.5,5.0,4.7));
    }
}
