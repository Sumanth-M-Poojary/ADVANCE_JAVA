/*Write a program to convert numbers into words using Enumerations with constructors, methods 
and instance variables.(INPUT RANGE-0 TO 99999)  
EX: 36 THIRTY SIX */

import java.util.Scanner;

enum Number {
    ZERO(0), 
    ONE(1), 
    TWO(2), 
    THREE(3), 
    FOUR(4),
    FIVE(5), 
    SIX(6), 
    SEVEN(7), 
    EIGHT(8), 
    NINE(9),
    TEN(10), 
    ELEVEN(11), 
    TWELVE(12), 
    THIRTEEN(13),
    FOURTEEN(14), 
    FIFTEEN(15), 
    SIXTEEN(16),
    SEVENTEEN(17), 
    EIGHTEEN(18), 
    NINETEEN(19),
    TWENTY(20), 
    THIRTY(30), 
    FORTY(40),  
    FIFTY(50), 
    SIXTY(60), 
    SEVENTY(70),
    EIGHTY(80), 
    NINETY(90),
    HUNDRED(100), 
    THOUSAND(1000);

    public int number;

    private Number(int num) {
        this.number = num;
    }

    public static String getWord(int n) {
        return Number.values()[n].toString();
    }

    public String convert(int n) {
        if (n < 0) {
            return "NEGATIVE " + convert(-n);
        }

        if (n == 0) {
            return getWord(n);
        }

        if (n > 99999) {
            return "ERROR : OUT of Range";
        }

        String res = "";

        if (n > 20000) {
            res += getWord(18 + (n / 10000)) + " ";
            n %= 10000;
        }

        if (n > 1000) {
            res += getWord(n / 1000) + " THOUSAND ";
            n %= 1000;
        }

        if (n > 100) {
            res += getWord(n / 100) + " HUNDRED ";
            n %= 100;
        }

        if (n >= 20) {
            res += getWord(18 + (n / 10)) + " ";
            n %= 10;
        }

        if (n > 0) {
            res += getWord(n) + " ";
        }

        return res.trim(); // remove extra spaces
    }
}

public class pga1 {
    public static void main(String[] args) {
        Number num = Number.EIGHTEEN;
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = in.nextInt();

        System.out.println(num.convert(n));
    }
}