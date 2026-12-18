package Wildcard_Generics;

import java.util.List;

class Animal {
}
class dog extends Animal {
}
class cat extends Animal {
}
class Demo{
    public static void display(List<?extends Animal>animals)
    {
        System.out.println(animals);
    }
    public static void main(String[] args) {

        List<dog> dogs = List.of(new dog(), new dog());
        List<cat> cats = List.of(new cat(), new cat());

        display(dogs);
       display(cats);
    }
}