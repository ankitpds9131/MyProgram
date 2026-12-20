package oooops;

import java.util.Optional;

public class OrElseExample {
    public static void main(String[] args) {

        String name = null;
        Optional<String> of = Optional.ofNullable(name); 
        String orElse = of.orElse("Ram");
        System.out.println(orElse);
        
        
        
        Optional<String> ofNullable = Optional.ofNullable(name);
        String orElseGet = ofNullable.orElseGet(()->"default");
        System.out.println(orElseGet);
        
    }
}
