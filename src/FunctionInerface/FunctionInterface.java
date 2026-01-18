package FunctionInerface;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionInterface {
    public static void main(String[] args) {
        Function<Integer, Integer> square = x -> x * x;
        System.out.println(square.apply(9));

        Function<String, Integer> lengthFun = x -> x.length();
        System.out.println(lengthFun.apply("atul"));


        Function<String, String> function1 = s -> s.substring(0, 3);
        Function<List<Student>, List<Student>> studentWitAtuPrefix = s ->{
            List<Student> result = new ArrayList<>();
            for(Student std : s){
                if(function1.apply(std.getName()).equalsIgnoreCase("Atu")){
                    result.add(std);
                }
            }
            return result;
        };

        Student std1 = new Student(1, "Atul");
        Student std2 = new Student(1, "Atulmuni");
        Student std3 = new Student(1, "Kapil");

        List<Student> list = Arrays.asList(std1,std2,std3);
        System.out.println(studentWitAtuPrefix.apply(list));

    }
}

class Student{
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
