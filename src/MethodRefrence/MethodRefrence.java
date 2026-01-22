package MethodRefrence;

import java.util.Arrays;
import java.util.List;

public class MethodRefrence {
    public static void print(String x){
        System.out.println(x);
    }
    public static void nameExtender(String x){
        System.out.println(x+" "+x);
    }


    public static void main(String[] args) {
        List<String> names = Arrays.asList("Atul", "Kapil", "Kiran");
        names.forEach(MethodRefrence::print);
        names.forEach(MethodRefrence::nameExtender);
    }
}
