package Task4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ProductHandler {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("TV",500,"Electronics"));
        products.add(new Product("Telephone",600,"Electronics"));
        products.add(new Product("Frezzer",800,"Electrxonics"));

        List<Product> products2 = new ArrayList<>();

        Predicate<Product> filtr = (product) -> product.getPrice()>=100 && product.getCategory().equals("Electronics");


        for(Product p : products){
            if(filtr.test(p)){
                products2.add(p);
            }
        }

       Consumer<Product> filtrs = (product)->{
           System.out.println("Mehsulun adi : " + product.getName() + "| Kateqoriyasi :  " + product.getCategory());
       };
        products2.forEach(filtrs);

    }
}
