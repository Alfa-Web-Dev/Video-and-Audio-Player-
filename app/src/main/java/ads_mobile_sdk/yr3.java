package ads_mobile_sdk;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class yr3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f19301a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Cipher f19302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f19303c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f19304d = null;

    static {
        f19301a = StandardCharsets.UTF_8;
        f19302b = null;
        f19303c = new Object();
        f19304d = new Object();
    }

    public yr3() {
    }

    public static byte[] a(String r4, byte[] r5) {
        if (r5.length != 16) goto L33;
        byte[] r6 = ej.b(r4, false);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        if (r6.length <= 16) goto L16;
        ByteBuffer r3 = ByteBuffer.allocate(r6.length);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        r3.put(r6);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        r3.flip();     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        byte[] r7 = new byte[16];     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        byte[] r8 = new byte[r6.length - 16];     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        r3.get(r7);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        r3.get(r8);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        SecretKeySpec r9 = new SecretKeySpec(r5, "AES");     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        Object r10 = f19303c;     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        monitor-enter(r10);     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
        a().init(2, r9, new IvParameterSpec(r7));     // Catch: Throwable -> L12
        byte[] r11 = a().doFinal(r8);     // Catch: Throwable -> L12
        monitor-exit(r10);     // Catch: Throwable -> L12
        return r11;
    L12:
        th = move-exception;
        throw th;     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
    L16:
        throw new xr3();     // Catch: IllegalArgumentException -> L17 InvalidAlgorithmParameterException -> L19 BadPaddingException -> L21 Throwable -> L23 IllegalBlockSizeException -> L25 InvalidKeyException -> L27 NoSuchAlgorithmException -> L29
    L23:
        e = move-exception;
        throw new xr3(e);
    L33:
        throw new xr3();
    }

    public static String b(String r3, byte[] r4) {
        return new String(a(r3, r4), f19301a);
    }

    public static Cipher a() {
        Object r3 = f19304d;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f19302b != null) goto L9;
        f19302b = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L7
    L9:
        Cipher r4 = f19302b;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    }
}
