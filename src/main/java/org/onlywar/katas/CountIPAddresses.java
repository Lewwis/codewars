package org.onlywar.katas;

/*
Implement a function that receives two IPv4 addresses, and returns the number of addresses between them (including the
first one, excluding the last one).

All inputs will be valid IPv4 addresses in the form of strings. The last address will always be greater than the
first one.
*/

public class CountIPAddresses {

    public static long ipsBetween(String start, String end) {
        String[] s = start.split("\\.");
        String[] e = end.split("\\.");

        long bits = 0;

        for(int i = 0; i < s.length; i++) {
            bits += ((Long.parseLong(e[i]) - Long.parseLong(s[i])) * Math.pow(256, s.length - i-1));
        }

        return bits;
    }

    public static void play(){
        System.out.println("IPs Between: " + ipsBetween("0.0.0.0", "255.255.255.255"));
    }
}
