package functional;

import java.util.function.Function;

public class Function1 {
    public static void main(String[] args) {
        
        Function<Integer, Integer> fun = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer t) {
                return t * 10; 
            }
        };

        Integer result = fun.apply(50);
        System.out.println(result); 
    }
}
