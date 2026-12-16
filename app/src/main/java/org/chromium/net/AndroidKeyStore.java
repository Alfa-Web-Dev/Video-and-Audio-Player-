package org.chromium.net;

import android.util.Log;
import internal.org.jni_zero.CalledByNative;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidKeyStore {
    private static final String TAG = "AndroidKeyStore";

    public AndroidKeyStore() {
    }

    @CalledByNative
    private static byte[] encryptWithPrivateKey(PrivateKey r5, String r6, byte[] r7) {
        Cipher r3 = Cipher.getInstance(r6);     // Catch: NoSuchPaddingException -> L10 Throwable -> L12
        r3.init(1, r5);     // Catch: Exception -> L7
        return r3.doFinal(r7);
    L7:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Exception while encrypting input with " + r6 + " and " + r5.getAlgorithm() + " private key (" + r5.getClass().getName() + "): " + e.toString());
        return null;
    L12:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Cipher " + r6 + " not supported: " + e.toString());
        return null;
    }

    @CalledByNative
    private static String getPrivateKeyClassName(PrivateKey r3) {
        return r3.getClass().getName();
    }

    @CalledByNative
    private static boolean privateKeySupportsCipher(PrivateKey r3, String r4) {
        Cipher.getInstance(r4).init(1, r3);     // Catch: Exception -> L5 Throwable -> L8
        return true;
    L5:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Exception while checking support for " + r4 + ": " + e.toString());
    L7:
        return false;
    }

    @CalledByNative
    private static boolean privateKeySupportsSignature(PrivateKey r3, String r4) {
        Signature.getInstance(r4).initSign(r3);     // Catch: Exception -> L6 Throwable -> L9
        return true;
    L6:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Exception while checking support for " + r4 + ": " + e.toString());
    L8:
        return false;
    }

    @CalledByNative
    private static byte[] signWithPrivateKey(PrivateKey r5, String r6, byte[] r7) {
        Signature r3 = Signature.getInstance(r6);     // Catch: NoSuchAlgorithmException -> L9
        r3.initSign(r5);     // Catch: Exception -> L6
        r3.update(r7);     // Catch: Exception -> L6
        return r3.sign();
    L6:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Exception while signing message with " + r6 + " and " + r5.getAlgorithm() + " private key (" + r5.getClass().getName() + "): " + e.toString());
        return null;
    L9:
        e = move-exception;
        Log.e("cn_AndroidKeyStore", "Signature algorithm " + r6 + " not supported: " + e.toString());
        return null;
    }
}
