package oooops;

import java.util.Optional;

public class OrElseThrow {
    public static void main(String[] args) {
        String str = null;
        Optional<String> ofNullable = Optional.ofNullable(str);

        
        String orElseThrow = ofNullable.orElseThrow(() -> new IllegalArgumentException("Value is missing"));
        
        System.out.println(orElseThrow);
    }
}
