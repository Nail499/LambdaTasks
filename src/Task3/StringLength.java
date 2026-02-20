package Task3;

import java.util.function.Predicate;

public class StringLength {
    public static void main(String[] args) {
        Predicate<String> uzunluqyoxla = (metn) -> (metn.length() > 5);
        System.out.println(uzunluqyoxla.test("Salam"));
        System.out.println(uzunluqyoxla.test("Programmer"));
    }
}
