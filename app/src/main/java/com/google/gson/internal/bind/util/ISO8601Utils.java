package com.google.gson.internal.bind.util;

import androidx.media3.exoplayer.ExoPlayer;
import cz.msebera.android.httpclient.message.TokenParser;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class ISO8601Utils {
    private static final TimeZone TIMEZONE_UTC = null;
    private static final String UTC_ID = "UTC";

    static {
        TIMEZONE_UTC = TimeZone.getTimeZone(UTC_ID);
    }

    private ISO8601Utils() {
    }

    private static boolean checkOffset(String r3, int r4, char r5) {
        if (r4 < r3.length()) goto L5;
        return false;
    L5:
        if (r3.charAt(r4) != r5) goto L10;
        return true;
    L10:
        return false;
    }

    public static String format(Date r3) {
        return format(r3, false, TIMEZONE_UTC);
    }

    private static int indexOfNonDigit(String r3, int r4) {
    L3:
        if (r4 >= r3.length()) goto L12;
        char r5 = r3.charAt(r4);
        if (r5 < '0') goto L10;
        if (r5 > '9') goto L10;
        r4 = r4 + 1;
    L10:
        return r4;
    L12:
        return r3.length();
    }

    private static void padInt(StringBuilder r3, int r4, int r5) {
        String r6 = Integer.toString(r4);
        int r7 = r5 - r6.length();
    L3:
        if (r7 <= 0) goto L5;
        r3.append('0');
        r7 = r7 - 1;
        goto L3
    L5:
        r3.append(r6);
    }

    public static Date parse(String r18, ParsePosition r19) throws ParseException {
        int r3 = r19.getIndex();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r4 = r3 + 4;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r5 = parseInt(r18, r3, r4);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r18, r4, '-') == false) goto L6;
        r4 = r3 + 5;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L6:
        int r6 = r4 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r7 = parseInt(r18, r4, r6);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r18, r6, '-') == false) goto L9;
        r6 = r4 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L9:
        int r8 = r6 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r9 = parseInt(r18, r6, r8);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        boolean r10 = checkOffset(r18, r8, 'T');     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r10 == true) goto L20;
        if (r18.length() > r8) goto L20;
        GregorianCalendar r11 = new GregorianCalendar(r5, r7 - 1, r9);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r11.setLenient(false);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r19.setIndex(r8);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        return r11.getTime();
    L20:
        if (r10 == false) goto L50;
        int r12 = r6 + 5;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r13 = parseInt(r18, r6 + 3, r12);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r18, r12, ':') == false) goto L24;
        r12 = r6 + 6;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L24:
        int r14 = r12 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r16 = parseInt(r18, r12, r14);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (checkOffset(r18, r14, ':') == false) goto L28;
        r14 = r12 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L28:
        if (r18.length() <= r14) goto L48;
        char r15 = r18.charAt(r14);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r15 == 'Z') goto L48;
        if (r15 == '+') goto L48;
        if (r15 == '-') goto L48;
        int r17 = r14 + 2;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r110 = parseInt(r18, r14, r17);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r110 <= 59) goto L39;
        if (r110 >= 63) goto L39;
        r110 = 59;
    L39:
        if (checkOffset(r18, r17, '.') == false) goto L47;
        int r20 = r14 + 3;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r111 = indexOfNonDigit(r18, r14 + 4);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r21 = Math.min(r111, r14 + 6);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r112 = parseInt(r18, r20, r21);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r22 = r21 - r20;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r22 == 1) goto L45;
        if (r22 != 2) goto L46;
        r112 = r112 * 10;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L46:
        int r23 = r13;
        r8 = r111;
        int r24 = r16;
        int r113 = r112;
    L52:
        if (r18.length() <= r8) goto L82;
        char r114 = r18.charAt(r8);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r114 != 'Z') goto L56;
        TimeZone r25 = TIMEZONE_UTC;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        int r26 = r8 + 1;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L79:
        GregorianCalendar r27 = new GregorianCalendar(r25);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.setLenient(false);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(1, r5);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(2, r7 - 1);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(5, r9);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(11, r23);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(12, r24);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(13, r110);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r27.set(14, r113);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        r19.setIndex(r26);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        return r27.getTime();
    L56:
        if (r114 == '+') goto L61;
        if (r114 == '-') goto L61;
        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + r114 + "'");     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L61:
        String r28 = r18.substring(r8);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r28.length() >= 5) goto L65;
        r28 = r28 + "00";     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L65:
        r26 = r8 + r28.length();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r28.equals("+0000") == false) goto L68;
    L78:
        r25 = TIMEZONE_UTC;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        goto L79
    L68:
        if (r28.equals("+00:00") == true) goto L78;
        String r29 = "GMT" + r28;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        TimeZone r115 = TimeZone.getTimeZone(r29);     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        String r116 = r115.getID();     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        if (r116.equals(r29) == false) goto L73;
    L77:
        r25 = r115;
        goto L79
    L73:
        if (r116.replace(":", "").equals(r29) == true) goto L77;
        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + r29 + " given, resolves to " + r115.getID());     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L82:
        throw new IllegalArgumentException("No time zone indicator");     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
    L45:
        r112 = r112 * 100;     // Catch: IllegalArgumentException -> L15 IndexOutOfBoundsException -> L17
        goto L46
    L47:
        r23 = r13;
        r8 = r17;
        r24 = r16;
        r113 = 0;
    L48:
        r8 = r14;
        r23 = r13;
        r24 = r16;
    L49:
        r113 = 0;
        r110 = 0;
        goto L52
    L50:
        r23 = 0;
        r24 = 0;
    L15:
        e = e;
    L83:
        if (r18 != null) goto L85;
        String r30 = null;
    L86:
        String r31 = e.getMessage();
        if (r31 != null) goto L89;
    L90:
        r31 = "(" + e.getClass().getName() + ")";
    L91:
        ParseException r32 = new ParseException("Failed to parse date [" + r30 + "]: " + r31, r19.getIndex());
        r32.initCause(e);
        throw r32;
    L89:
        if (r31.isEmpty() == false) goto L91;
    L85:
        r30 = TokenParser.DQUOTE + r18 + TokenParser.DQUOTE;
    L17:
        e = e;
        goto L83
    }

    private static int parseInt(String r5, int r6, int r7) throws NumberFormatException {
        if (r6 < 0) goto L23;
        if (r7 > r5.length()) goto L23;
        if (r6 > r7) goto L23;
        if (r6 >= r7) goto L13;
        int r3 = r6 + 1;
        int r4 = Character.digit(r5.charAt(r6), 10);
        if (r4 < 0) goto L12;
        int r8 = -r4;
    L14:
        if (r3 >= r7) goto L21;
        int r9 = r3 + 1;
        int r10 = Character.digit(r5.charAt(r3), 10);
        if (r10 < 0) goto L19;
        r8 = (r8 * 10) - r10;
        r3 = r9;
        goto L14
    L19:
        throw new NumberFormatException("Invalid number: " + r5.substring(r6, r7));
    L21:
        return -r8;
    L12:
        throw new NumberFormatException("Invalid number: " + r5.substring(r6, r7));
    L13:
        r8 = 0;
        r3 = r6;
    L23:
        throw new NumberFormatException(r5);
    }

    public static String format(Date r3, boolean r4) {
        return format(r3, r4, TIMEZONE_UTC);
    }

    public static String format(Date r6, boolean r7, TimeZone r8) {
        GregorianCalendar r3 = new GregorianCalendar(r8, Locale.US);
        r3.setTime(r6);
        if (r7 == false) goto L5;
        int r4 = 4;
    L6:
        int r5 = 19 + r4;
        if (r8.getRawOffset() != 0) goto L9;
        int r9 = 1;
    L10:
        StringBuilder r10 = new StringBuilder(r5 + r9);
        padInt(r10, r3.get(1), 4);
        char r11 = '-';
        r10.append('-');
        padInt(r10, r3.get(2) + 1, 2);
        r10.append('-');
        padInt(r10, r3.get(5), 2);
        r10.append('T');
        padInt(r10, r3.get(11), 2);
        r10.append(':');
        padInt(r10, r3.get(12), 2);
        r10.append(':');
        padInt(r10, r3.get(13), 2);
        if (r7 == false) goto L13;
        r10.append('.');
        padInt(r10, r3.get(14), 3);
    L13:
        int r12 = r8.getOffset(r3.getTimeInMillis());
        if (r12 == 0) goto L20;
        int r13 = r12 / ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        int r14 = Math.abs(r13 / 60);
        int r15 = Math.abs(r13 % 60);
        if (r12 < 0) goto L19;
        r11 = '+';
    L19:
        r10.append(r11);
        padInt(r10, r14, 2);
        r10.append(':');
        padInt(r10, r15, 2);
    L22:
        return r10.toString();
    L20:
        r10.append('Z');
        goto L22
    L9:
        r9 = 6;
        goto L10
    L5:
        r4 = 0;
        goto L6
    }
}
