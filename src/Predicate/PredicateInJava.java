package Predicate;

import java.util.Locale;
import java.util.function.Predicate;

class PretdicateInJava {
    public static void main(String[] args) {
        Predicate<Integer> isPositive = x -> x > 0;
        System.out.println(isPositive.test(32));
        System.out.println(isPositive.test(-32));
        System.out.println(isPositive.test(0));

        System.out.println("\n \033[1misStartWithA\033[0m");
        Predicate<String> isStartWithA = x -> x.toLowerCase().charAt(0) == 'a';
        System.out.println(isStartWithA.test("Atul"));
        System.out.println(isStartWithA.test("Kapil"));

        System.out.println("\n \033[1misEndWithL\033[0m");
        Predicate<String> isEndWithL = i -> i.toLowerCase().charAt(i.length()-1) == 'l';
        System.out.println(isEndWithL.test("Atul"));
        System.out.println(isEndWithL.test("Kapil"));
        System.out.println(isEndWithL.test("Divyansh"));

        System.out.println("\n \033[1mAND\033[0m");
        Predicate<String> and = isStartWithA.and(isEndWithL);
        System.out.println(and.test("Atul"));
        System.out.println(and.test("Kapil"));
        System.out.println(and.test("Divyansh"));

        System.out.println("\n \033[1mOR\033[0m");
        Predicate<String> or = isStartWithA.or(isEndWithL);
        System.out.println(or.test("Atul"));
        System.out.println(or.test("Kapil"));
        System.out.println(or.test("Divyansh"));

        System.out.println("\n \033[1mNEGATE\033[0m");
        System.out.println(isEndWithL.negate().test("Atul"));
        System.out.println(isEndWithL.negate().test("Kapil"));
        System.out.println(isEndWithL.negate().test("Divyansh"));

        System.out.println("\n \033[1misEqual\033[0m");
        Predicate<Object> isEqual = Predicate.isEqual(2);
        System.out.println(isEqual.test(2));
        System.out.println(isEqual.test(20));
        System.out.println(isEqual.test(200));

    }
}