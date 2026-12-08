package org.onlywar.katas;

import java.util.Arrays;
import java.util.function.Function;

/*
F(0)=0
F(1)=1
F(n)=F(n−1)+F(n−2)

Given a number, say prod (for product), we search two Fibonacci numbers F(n) and F(n+1) verifying:

F(n)∗F(n+1)=prod
*/
public class ProdFib {

    public static long[] productFib(long prod) {
        long n1 = 0;
        long n2 =  1;

        while(n1*n2 < prod){
            long tmp = n1;
            n1 = n2;
            n2 += tmp;
        }

        return new long[]{n1, n2, n1*n2 == prod ? 1 : 0};
    }

    public static void play(){
        System.out.println("Product Fib: " + Arrays.stream(productFib(4895)).boxed().toList());
    }

}
