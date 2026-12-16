package com.google.firebase.database.core.utilities;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.RepoInfo;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class Utilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f43515a = null;

    static {
        f43515a = "0123456789abcdef".toCharArray();
    }

    public static int a(int r3, int r4) {
        if (r3 >= r4) goto L5;
        return -1;
    L5:
        if (r3 != r4) goto L8;
        return 0;
    L8:
        return 1;
    }

    public static int b(long r3, long r4) {
        if (r3 >= r4) goto L6;
        return -1;
    L6:
        if (r3 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static String c(double r6) {
        StringBuilder r3 = new StringBuilder(16);
        long r7 = Double.doubleToLongBits(r6);
        int r4 = 7;
    L3:
        if (r4 < 0) goto L6;
        int r5 = (int) ((r7 >>> (r4 * 8)) & 255);
        char[] r8 = f43515a;
        r3.append(r8[(r5 >> 4) & 15]);
        r3.append(r8[r5 & 15]);
        r4 = r4 - 1;
        goto L3
    L6:
        return r3.toString();
    }

    public static boolean d(Object r3, Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 == null) goto L10;
        if (r4 != null) goto L9;
        return false;
    L9:
        return r3.equals(r4);
    L10:
        return false;
    }

    private static String e(String r3) {
        int r4 = r3.indexOf("//");
        if (r4 == (-1)) goto L15;
        String r5 = r3.substring(r4 + 2);
        int r6 = r5.indexOf("/");
        if (r6 == (-1)) goto L12;
        int r7 = r5.indexOf("?");
        if (r7 == (-1)) goto L11;
        return r5.substring(r6 + 1, r7);
    L11:
        return r5.substring(r6 + 1);
    L12:
        return "";
    L15:
        throw new DatabaseException("Firebase Database URL is missing URL scheme");
    }

    public static void f(boolean r3) {
        g(r3, "");
    }

    public static void g(boolean r3, String r4) {
        if (r3 == true) goto L5;
        Log.w("FirebaseDatabase", "Assertion failed: " + r4);
        return;
    }

    public static ParsedUrl h(String r8) {
        Uri r3 = Uri.parse(r8);     // Catch: Exception -> L9
        String r4 = r3.getScheme();     // Catch: Exception -> L9
        if (r4 == null) goto L25;
        String r5 = r3.getHost();     // Catch: Exception -> L9
        if (r5 == null) goto L23;
        String r6 = r3.getQueryParameter("ns");     // Catch: Exception -> L9
        boolean r7 = false;
        if (r6 != null) goto L11;
        r6 = r5.split("\\.", -1)[0].toLowerCase(Locale.US);     // Catch: Exception -> L9
    L11:
        RepoInfo r9 = new RepoInfo();     // Catch: Exception -> L9
        r9.f43296a = r5.toLowerCase(Locale.US);     // Catch: Exception -> L9
        int r10 = r3.getPort();     // Catch: Exception -> L9
        if (r10 != (-1)) goto L14;
        r9.f43297b = true;     // Catch: Exception -> L9
    L20:
        r9.f43299d = r9.f43296a;     // Catch: Exception -> L9
        r9.f43298c = r6;     // Catch: Exception -> L9
        String r11 = e(r8).replace("+", " ");     // Catch: Exception -> L9
        Validation.f(r11);     // Catch: Exception -> L9
        ParsedUrl r12 = new ParsedUrl();     // Catch: Exception -> L9
        r12.f43502b = new Path(r11);     // Catch: Exception -> L9
        r12.f43501a = r9;     // Catch: Exception -> L9
        return r12;
    L14:
        if (r4.equals("https") == false) goto L16;
    L17:
        r7 = true;
    L18:
        r9.f43297b = r7;     // Catch: Exception -> L9
        r9.f43296a += ":" + r10;     // Catch: Exception -> L9
        goto L20
    L16:
        if (r4.equals("wss") == false) goto L18;
    L23:
        throw new IllegalArgumentException("Database URL does not specify a valid host");     // Catch: Exception -> L9
    L25:
        throw new IllegalArgumentException("Database URL does not specify a URL scheme");     // Catch: Exception -> L9
    L9:
        e = move-exception;
        throw new DatabaseException("Invalid Firebase Database url specified: " + r8, e);
    }

    public static String i(String r3) {
        MessageDigest r4 = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);     // Catch: UnsupportedEncodingException -> L4 NoSuchAlgorithmException -> L6
        r4.update(r3.getBytes("UTF-8"));     // Catch: UnsupportedEncodingException -> L4 NoSuchAlgorithmException -> L6
        return Base64.encodeToString(r4.digest(), 2);
    L6:
        e = move-exception;
        throw new RuntimeException("Missing SHA-1 MessageDigest provider.", e);
    L5:
        throw new RuntimeException("UTF-8 encoding is required for Firebase Database to run!");
    }

    public static String j(String r3) {
        if (r3.indexOf(92) == (-1)) goto L5;
        String r4 = r3.replace("\\", "\\\\");
    L7:
        if (r3.indexOf(34) == (-1)) goto L10;
        r4 = r4.replace("\"", "\\\"");
    L10:
        return TokenParser.DQUOTE + r4 + TokenParser.DQUOTE;
    L5:
        r4 = r3;
        goto L7
    }

    public static Integer k(String r8) {
        if (r8.length() <= 11) goto L5;
    L35:
        return null;
    L5:
        if (r8.length() == 0) goto L35;
        int r3 = 0;
        if (r8.charAt(0) != '-') goto L13;
        boolean r4 = true;
        if (r8.length() != 1) goto L12;
        return null;
    L12:
        r3 = 1;
    L14:
        long r5 = 0;
    L16:
        if (r3 >= r8.length()) goto L24;
        char r6 = r8.charAt(r3);
        if (r6 < '0') goto L23;
        if (r6 > '9') goto L23;
        r5 = (r5 * 10) + ((long) (r6 - '0'));
        r3 = r3 + 1;
    L23:
        return null;
    L24:
        if (r4 == false) goto L31;
        long r7 = -r5;
        if (r7 >= (-2147483648L)) goto L29;
        return null;
    L29:
        return Integer.valueOf((int) r7);
    L31:
        if (r5 <= 2147483647L) goto L34;
        return null;
    L34:
        return Integer.valueOf((int) r5);
    L13:
        r4 = false;
        goto L14
    }

    public static Pair l(DatabaseReference.CompletionListener r3) {
        if (r3 != null) goto L6;
        final TaskCompletionSource r4 = new TaskCompletionSource();
        DatabaseReference.CompletionListener r5 = new AnonymousClass1(r4);
        return new Pair(r4.getTask(), r5);
    L6:
        return new Pair(null, r3);
    }
}
