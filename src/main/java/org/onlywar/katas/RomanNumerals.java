package org.onlywar.katas;

import java.util.Arrays;

/*
Write two functions that convert a roman numeral to and from an integer value. Multiple roman numeral values will
be tested for each function.
 */
public class RomanNumerals {

    public enum Number {
        ZERO("", "0"),
        ONE("1", "1"),
        TWO("11", "2"),
        THREE("111", "3"),
        FOUR("15", "4"),
        FIVE("5", "5"),
        SIX("51", "6"),
        SEVEN("511", "7"),
        EIGHT("5111", "8"),
        NINE("19", "9"),

        M("M", "1000"),
        D("D", "500"),
        C("C", "100"),
        L("L", "50"),
        X("X", "10"),
        V("V", "5"),
        I("I", "1");

        public final String romanAux;
        public final String intValue;

        Number(String r, String i) {
            this.romanAux = r;
            this.intValue = i;
        }

        public static String mapToRomanAux(String s) {
            return Arrays.stream(Number.values()).filter(n -> n.intValue.equals(s)).toList().get(0).romanAux;
        }

        public static String mapToIntValue(String s) {
            return Arrays.stream(Number.values()).filter(n -> n.romanAux.equals(s)).toList().get(0).intValue;
        }
    }
    public static String toRoman(int n) {
        String[] stringArray = Arrays.stream(String.valueOf(n).split(""))
                .map(Number::mapToRomanAux)
                .toList()
                .reversed()
                .toArray(new String[]{});

        for (int i = 0; i < stringArray.length; i++) {
            String[][] dic = new String[][]{{"I", "V"}, {"X", "L"}, {"C", "D"}, {"M", ""}};
            String ones = dic[i][0];
            String fives = dic[i][1];
            stringArray[i] = stringArray[i].replace("1", ones).replace("5", fives);
            if (i < dic.length - 1) {
                stringArray[i] = stringArray[i].replace("9", dic[i+1][0]);
            }
        }

        return Arrays.stream(stringArray).toList().reversed().stream().reduce("", (s1, s2) -> s1 + s2);
    }

    public static int fromRoman(String romanNumeral) {
        Integer[] intArray = Arrays.stream(romanNumeral.split(""))
                .map(Number::mapToIntValue)
                .map(Integer::valueOf).toList().toArray(new Integer[]{});
        int sum = 0;
        System.out.println(Arrays.stream(intArray).toList());
        for (int i = 0; i < intArray.length; i++){
            if (i < intArray.length - 1 && intArray[i] < intArray[i+1]) {
                sum -= intArray[i];
            } else {
                sum += intArray[i];
            }
        }

        return sum;
    }

    public static void play() {
        System.out.println("To Roman: " + toRoman(2549));
        System.out.println("From Roman: " + fromRoman("MCMXCII"));
    }

}
