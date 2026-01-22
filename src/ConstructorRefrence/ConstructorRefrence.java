package ConstructorRefrence;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConstructorRefrence {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Atul", "Kapil", "Kiran");
//        List<Student> collect = names.stream().map(x -> new Student(x)).collect(Collectors.toList());
        List<Student> collect = names.stream().map(Student::new).collect(Collectors.toList());
        System.out.println(collect);
    }
}


