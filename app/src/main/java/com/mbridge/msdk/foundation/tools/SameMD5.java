package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.system.NoProGuard;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class SameMD5 implements NoProGuard {
    public static final String TAG = "MD5";

    public SameMD5() {
    }

    public static String ByteArrayToHexString(byte[] r6) {
        if (r6 != null) goto L6;
        return "";
    L6:
        if (r6.length != 0) goto L8;
        return "";
    L8:
        int r3 = r6.length * 2;
        byte[] r4 = new byte[r3];
        int r5 = 0;
    L9:
        if (r5 >= r3) goto L11;
        r4[r5] = 48;
        r5 = r5 + 1;
        goto L9
    L11:
        byte[] r7 = new byte[r6.length + 1];
        r7[0] = 0;
        System.arraycopy(r6, 0, r7, 1, r6.length);
        byte[] r8 = new BigInteger(r7).toString(16).getBytes();
        System.arraycopy(r8, 0, r4, r3 - r8.length, r8.length);
        return new String(r4);
    }

    private static String UpHexEncode(byte[] r5) {
        StringBuilder r3 = new StringBuilder(r5.length * 2);
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L6;
        byte r7 = r5[r6];
        r3.append(Integer.toHexString((r7 & 240) >>> 4));
        r3.append(Integer.toHexString(r7 & 15));
        r6 = r6 + 1;
        goto L3
    L6:
        return r3.toString().toUpperCase(Locale.US);
    }

    public static String getMD5(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return r3;
    L10:
        q0.a(TAG, r3);     // Catch: NoSuchAlgorithmException -> L7
        MessageDigest r4 = MessageDigest.getInstance(TAG);     // Catch: NoSuchAlgorithmException -> L7
        r4.reset();     // Catch: NoSuchAlgorithmException -> L7
        r4.update(r3.getBytes());     // Catch: NoSuchAlgorithmException -> L7
        return hexEncode(r4.digest());
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String getQftJSMD5(String r8) {
        byte[] r9 = getQftJSMD5Bytes(r8);     // Catch: Exception -> L7
        char[] r3 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};     // Catch: Exception -> L7
        MessageDigest r4 = MessageDigest.getInstance(TAG);     // Catch: Exception -> L7
        r4.update(r9);     // Catch: Exception -> L7
        byte[] r10 = r4.digest();     // Catch: Exception -> L7
        int r5 = r10.length;     // Catch: Exception -> L7
        char[] r6 = new char[r5 * 2];     // Catch: Exception -> L7
        int r7 = 0;
        int r11 = 0;
    L3:
        if (r7 >= r5) goto L5;
        byte r12 = r10[r7];     // Catch: Exception -> L7
        int r13 = r11 + 1;     // Catch: Exception -> L7
        r6[r11] = r3[(r12 >>> 4) & 15];     // Catch: Exception -> L7
        r11 = r11 + 2;     // Catch: Exception -> L7
        r6[r13] = r3[r12 & 15];     // Catch: Exception -> L7
        r7 = r7 + 1;     // Catch: Exception -> L7
        goto L3
    L5:
        return new String(r6);
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static byte[] getQftJSMD5Bytes(String r7) throws UnsupportedEncodingException {
        int r3 = r7.length();
        byte[] r8 = r7.getBytes("UTF-16LE");
        q0.c("----", "b = " + ByteArrayToHexString(r8));
        byte[] r4 = new byte[r3];
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r8.length) goto L14;
        byte r9 = r8[r5];
        if (r9 == (-1)) goto L13;
        if (r9 == (-2)) goto L13;
        r4[r6] = r9;
        r6 = r6 + 1;
        if (r6 == r3) goto L14;
    L13:
        r5 = r5 + 2;
    L14:
        q0.c("----", "source = " + ByteArrayToHexString(r4));
        return r4;
    }

    public static String getUPMD5(String r3) {
        q0.a(TAG, r3);     // Catch: NoSuchAlgorithmException -> L5
        MessageDigest r4 = MessageDigest.getInstance(TAG);     // Catch: NoSuchAlgorithmException -> L5
        r4.reset();     // Catch: NoSuchAlgorithmException -> L5
        r4.update(r3.getBytes());     // Catch: NoSuchAlgorithmException -> L5
        return UpHexEncode(r4.digest());
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String hexEncode(byte[] r5) {
        StringBuilder r3 = new StringBuilder(r5.length * 2);
        int r4 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L6;
        byte r7 = r5[r6];
        r3.append(Integer.toHexString((r7 & 240) >>> 4));
        r3.append(Integer.toHexString(r7 & 15));
        r6 = r6 + 1;
        goto L3
    L6:
        return r3.toString().toLowerCase(Locale.US);
    }
}
