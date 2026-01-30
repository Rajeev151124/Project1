package com.cgsl.neura.utility;


import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class TextUtil {
    private static Random random = new Random();
    private static String[] letterList = new String[26];
    private static String[] numberList = new String[10];    
    private static String[] spCharList = new String[10];

    public static char newAlphanumericChar() {
        boolean useNumber = random.nextBoolean();
        if (useNumber) {
            return Character.forDigit(random.nextInt(9), 10);
        } else {
            boolean useCap = random.nextBoolean();
            char character = '0';
            while (character == '0' || character == 'o' || character == 'O')
                character = (char) (((int) 'a') + random.nextInt(1));
            return useCap ? Character.toUpperCase(character) : character;
        }
    }

    public static String generateRandomString(int length) {
        String val = "";
        for (int i = 0; i < length; i++) {
            val += newAlphanumericChar();
        }

        return val;

    }

    public static String toLZ(int i, int len) {
        // Since String is final, we could not add this method there.
        String s = Integer.toString(i);
        if (s.length() > len) {/* return rightmost len chars */
            return s.substring(s.length() - len);
        } else if (s.length() < len)
        // pad on left with zeros
        {
            return "000000000000000000000000000000".substring(0, len - s.length()) + s;
        } else {
            return s;
        }
    }// end toLZ

    public static boolean hasValue(String test) {
        return test != null && test.length() > 0;
    }

    public static boolean hasNoValue(String test) {
        return !hasValue(test);
    }

    public static String generateRandomPassword(int length) {

        char password[] = new char[length - 3];
        letterList[0] = "A";
        letterList[1] = "B";
        letterList[2] = "C";
        letterList[3] = "D";
        letterList[4] = "E";
        letterList[5] = "F";
        letterList[6] = "G";
        letterList[7] = "H";
        letterList[8] = "I";
        letterList[9] = "J";
        letterList[10] = "K";
        letterList[11] = "L";
        letterList[12] = "M";
        letterList[13] = "N";
        letterList[14] = "O";
        letterList[15] = "P";
        letterList[16] = "Q";
        letterList[17] = "R";
        letterList[18] = "S";
        letterList[19] = "T";
        letterList[20] = "U";
        letterList[21] = "V";
        letterList[22] = "W";
        letterList[23] = "X";
        letterList[24] = "Y";
        letterList[25] = "Z";

        numberList[0]  = "0";
        numberList[1]  = "1";
        numberList[2]  = "2";
        numberList[3]  = "3";
        numberList[4]  = "4";
        numberList[5]  = "5";
        numberList[6]  = "6";
        numberList[7]  = "7";
        numberList[8]  = "8";
        numberList[9]  = "9";
        
        spCharList[0]  = "!";
        spCharList[1]  = "@";
        spCharList[2]  = "#";
        spCharList[3]  = "$";
        spCharList[4]  = "%";
        spCharList[5]  = "*";
        spCharList[6]  = "&";
        spCharList[7]  = "=";
        spCharList[8]  = "+";
        spCharList[9]  = "-";
        
        // shuffle the list
        Collections.shuffle(Arrays.asList(letterList));
        Collections.shuffle(Arrays.asList(numberList));
        Collections.shuffle(Arrays.asList(spCharList));
        // print out the shuffled array contents
        for (int i = 0; i < length - 3;) {
            int value = random.nextInt(127);
             if (value >= 33 && value <= 126) {
                password[i] = (char) value;
                i++;
            }
        }
        
        String firstLetter = new String(letterList[0]);
        String secondLetter = new String(numberList[0]);
        String thirdLetter = new String(spCharList[0]);
        String pass = new String(password); 
        StringBuffer sb = new StringBuffer(firstLetter);
        sb.append(secondLetter);
        sb.append(thirdLetter);
        sb.append(pass);
            
        return new String(sb);
    }
    
}