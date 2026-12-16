package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Character, Character> f54181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<Character, Character> f54182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f54183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static char[] f54184d;

    static {
        f54183c = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
        f54184d = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        HashMap r3 = new HashMap();
        f54181a = r3;
        r3.put('v', 'A');
        f54181a.put('S', 'B');
        f54181a.put('o', 'C');
        f54181a.put('a', 'D');
        f54181a.put('j', 'E');
        f54181a.put('c', 'F');
        f54181a.put('7', 'G');
        f54181a.put('d', 'H');
        f54181a.put('R', 'I');
        f54181a.put('z', 'J');
        f54181a.put('p', 'K');
        f54181a.put('W', 'L');
        f54181a.put('i', 'M');
        f54181a.put('f', 'N');
        f54181a.put('G', 'O');
        f54181a.put('y', 'P');
        f54181a.put('N', 'Q');
        f54181a.put('x', 'R');
        f54181a.put('Z', 'S');
        f54181a.put('n', 'T');
        f54181a.put('V', 'U');
        f54181a.put('5', 'V');
        f54181a.put('k', 'W');
        f54181a.put('+', 'X');
        f54181a.put('D', 'Y');
        f54181a.put('H', 'Z');
        f54181a.put('L', 'a');
        f54181a.put('Y', 'b');
        f54181a.put('h', 'c');
        f54181a.put('J', 'd');
        f54181a.put('4', 'e');
        f54181a.put('6', 'f');
        f54181a.put('l', 'g');
        f54181a.put('t', 'h');
        f54181a.put('0', 'i');
        f54181a.put('U', 'j');
        f54181a.put('3', 'k');
        f54181a.put('Q', 'l');
        f54181a.put('r', 'm');
        f54181a.put('g', 'n');
        f54181a.put('E', 'o');
        f54181a.put('u', 'p');
        f54181a.put('q', 'q');
        f54181a.put('8', 'r');
        f54181a.put('s', 's');
        f54181a.put('w', 't');
        f54181a.put('/', 'u');
        f54181a.put('X', 'v');
        f54181a.put('M', 'w');
        f54181a.put('e', 'x');
        f54181a.put('B', 'y');
        f54181a.put('A', 'z');
        f54181a.put('T', '0');
        f54181a.put('2', '1');
        f54181a.put('F', '2');
        f54181a.put('b', '3');
        f54181a.put('9', '4');
        f54181a.put('P', '5');
        f54181a.put('1', '6');
        f54181a.put('O', '7');
        f54181a.put('I', '8');
        f54181a.put('K', '9');
        f54181a.put('m', '+');
        f54181a.put('C', '/');
        HashMap r4 = new HashMap();
        f54182b = r4;
        r4.put('A', 'v');
        f54182b.put('B', 'S');
        f54182b.put('C', 'o');
        f54182b.put('D', 'a');
        f54182b.put('E', 'j');
        f54182b.put('F', 'c');
        f54182b.put('G', '7');
        f54182b.put('H', 'd');
        f54182b.put('I', 'R');
        f54182b.put('J', 'z');
        f54182b.put('K', 'p');
        f54182b.put('L', 'W');
        f54182b.put('M', 'i');
        f54182b.put('N', 'f');
        f54182b.put('O', 'G');
        f54182b.put('P', 'y');
        f54182b.put('Q', 'N');
        f54182b.put('R', 'x');
        f54182b.put('S', 'Z');
        f54182b.put('T', 'n');
        f54182b.put('U', 'V');
        f54182b.put('V', '5');
        f54182b.put('W', 'k');
        f54182b.put('X', '+');
        f54182b.put('Y', 'D');
        f54182b.put('Z', 'H');
        f54182b.put('a', 'L');
        f54182b.put('b', 'Y');
        f54182b.put('c', 'h');
        f54182b.put('d', 'J');
        f54182b.put('e', '4');
        f54182b.put('f', '6');
        f54182b.put('g', 'l');
        f54182b.put('h', 't');
        f54182b.put('i', '0');
        f54182b.put('j', 'U');
        f54182b.put('k', '3');
        f54182b.put('l', 'Q');
        f54182b.put('m', 'r');
        f54182b.put('n', 'g');
        f54182b.put('o', 'E');
        f54182b.put('p', 'u');
        f54182b.put('q', 'q');
        f54182b.put('r', '8');
        f54182b.put('s', 's');
        f54182b.put('t', 'w');
        f54182b.put('u', '/');
        f54182b.put('v', 'X');
        f54182b.put('w', 'M');
        f54182b.put('x', 'e');
        f54182b.put('y', 'B');
        f54182b.put('z', 'A');
        f54182b.put('0', 'T');
        f54182b.put('1', '2');
        f54182b.put('2', 'F');
        f54182b.put('3', 'b');
        f54182b.put('4', '9');
        f54182b.put('5', 'P');
        f54182b.put('6', '1');
        f54182b.put('7', 'O');
        f54182b.put('8', 'I');
        f54182b.put('9', 'K');
        f54182b.put('+', 'm');
        f54182b.put('/', 'C');
    }

    public static String a(String r3) {
        return r0.b(r3);
    }

    public static String b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return "";
    L7:
        return r0.c(r3);
    }
}
