package com.google.android.gms.internal.playcore_hsdp;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    public static String zza(byte[] r3) {
        MessageDigest r4 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L5
        r4.update(r3);
        return Base64.encodeToString(r4.digest(), 11);
    L5:
        return "";
    }
}
