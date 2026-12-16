package com.vungle.ads.internal.util;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r {
    public static String a(String r3) {
        Intrinsics.h(r3, "stringToConvert");
        ByteArrayOutputStream r4 = new ByteArrayOutputStream(r3.length());
        GZIPOutputStream r5 = new GZIPOutputStream(r4);     // Catch: Throwable -> L9
        byte[] r6 = r3.getBytes(Charsets.f90872b);     // Catch: Throwable -> L11
        Intrinsics.g(r6, "this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L11
        r5.write(r6);     // Catch: Throwable -> L11
        r5.close();     // Catch: Throwable -> L11
        String r7 = Base64.encodeToString(r4.toByteArray(), 2);     // Catch: Throwable -> L11
        Intrinsics.g(r7, "encodeToString(compressed, Base64.NO_WRAP)");     // Catch: Throwable -> L11
    L6:
        CloseableKt.a(r5, null);     // Catch: Throwable -> L9
        CloseableKt.a(r4, null);
        return r7;
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        CloseableKt.a(r5, th);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        CloseableKt.a(r4, th);
        throw th;
    }
}
