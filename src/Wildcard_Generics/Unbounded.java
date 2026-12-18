package Wildcard_Generics;

import java.util.List;

public class Unbounded {
    public  static  void display(List<?>list)
    {
        System.out.println(list);
    }

    public static void main(String[] args) {

        display(List.of("Java","Spring"));
        display(List.of(10,20,30));
    }
}
