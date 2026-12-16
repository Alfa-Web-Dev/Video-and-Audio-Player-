package com.google.android.play.core.splitinstall.internal;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbt {
    public static String a(byte[] r3) {
        MessageDigest r4 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L5
        r4.update(r3);
        return Base64.encodeToString(r4.digest(), 11);
    L5:
        return "";
    }
}
