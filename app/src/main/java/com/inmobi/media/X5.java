package com.inmobi.media;

import android.util.Base64;
import android.util.Log;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public abstract class X5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f47691a = 0;

    public static byte[] a(String r4) {
        int r3 = 0;
        if (r4 == null) goto L5;
        int r5 = r4.length() % 4;
        int r6 = r5 + ((((r5 ^ 4) & ((-r5) | r5)) >> 31) & 4);
    L6:
        if (r4 == null) goto L8;
        String r7 = StringsKt.J1(r4).toString();
    L9:
        String r8 = String.valueOf(r7);
    L10:
        if (r3 >= r6) goto L12;
        r8 = r8 + "=";
        r3 = r3 + 1;
        goto L10
    L12:
        byte[] r9 = r8.getBytes(Charsets.f90872b);
        Intrinsics.g(r9, "getBytes(...)");
        return Base64.decode(r9, 2);
    L8:
        r7 = null;
        goto L9
    L5:
        r6 = 0;
        goto L6
    }

    public static String a(String r4, byte[] r5) {
        Intrinsics.h(r4, "data");
        Intrinsics.g("X5", AbstractID3v1Tag.TAG);
        SecretKeySpec r3 = new SecretKeySpec(r5, "AES");
        Cipher r6 = Cipher.getInstance("AES/ECB/PKCS7Padding");     // Catch: Throwable -> L5
        Intrinsics.g(r6, "getInstance(...)");     // Catch: Throwable -> L5
        r6.init(1, r3);     // Catch: Throwable -> L5
        byte[] r7 = r4.getBytes(Charsets.f90872b);     // Catch: Throwable -> L5
        Intrinsics.g(r7, "getBytes(...)");     // Catch: Throwable -> L5
        byte[] r8 = r6.doFinal(r7);     // Catch: Throwable -> L5
    L7:
        byte[] r9 = Base64.encode(r8, 2);
        Intrinsics.g(r9, "encode(...)");
        String r10 = new String(r9, Charsets.f90872b);
        Intrinsics.g("X5", AbstractID3v1Tag.TAG);
        return r10;
    L5:
        th = move-exception;
        Log.d("X5", "SDK encountered unexpected error in getting encrypted AES bytes; " + th.getMessage());
        r8 = null;
        goto L7
    }
}
