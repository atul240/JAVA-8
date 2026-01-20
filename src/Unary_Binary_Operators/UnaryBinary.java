package Unary_Binary_Operators;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryBinary {
    public static void main(String[] args) {

        UnaryOperator<Integer> unaryOperator = x -> x * x * x;
        System.out.println("unaryOperator :: " + unaryOperator.apply(2));

        BinaryOperator<String> binaryOperator = (str1, str2) -> str1.length() + str2.length() + "";
        System.out.println("binaryOperator :: " + binaryOperator.apply("Atul", "Kapil"));



    }
}

