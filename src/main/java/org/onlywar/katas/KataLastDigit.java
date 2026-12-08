package org.onlywar.katas;

import java.math.BigInteger;

/*
Define a function that takes in two non-negative integers a and b and returns the last decimal digit of a^b. Note that
a and b may be very large!
 */
public class KataLastDigit {
    public static int lastDigit(BigInteger n1, BigInteger n2) {
        return n1.modPow(n2, BigInteger.valueOf(10)).intValue();
    }

    public static void play(){
        System.out.println("Last Digit: " + lastDigit(new BigInteger("849234"), new BigInteger("872077")));
    }
}
