package Task2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ListLength {
    public static void main(String[] args) {
        List<String> arrs = new ArrayList<>(List.of("Salam", "Lambda", "Java"));
        Consumer<String> sozler = (soz) -> System.out.println(soz + " -> " + soz.length());
        arrs.forEach(sozler);

    }
}
