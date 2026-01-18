package LambdaExpression;

import java.util.*;

public class LambdaComparator {
    public static void main(String[] args){
       mapExample();
       setExample();
       listExample();
    }

    public static void mapExample(){
        Map<Integer, String> mp = new TreeMap<>((a,b)->a-b);
        mp.put(1,"atul");
        mp.put(2,"kapil");
        mp.put(3,"kiran");
        System.out.println("Treemap :: "+mp);
    }

    public static void setExample(){
        Set<Integer> set = new TreeSet<>((a,b) -> b-a);
        set.add(2);
        set.add(5);
        set.add(8);
        set.add(1);
        System.out.println("Treeset :: "+set);
    }

    public static void listExample(){
        List<Integer> ls = new ArrayList<>();
        ls.add(1);
        ls.add(4);
        ls.add(89);

        Collections.sort(ls, (a,b) -> b-a);

        System.out.println("List :: "+ls);
    }
}


