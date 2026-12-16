package com.google.api.client.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class IOUtils {
    public static long a(StreamingContent r3) {
        ByteCountingOutputStream r4 = new ByteCountingOutputStream();
        r3.writeTo(r4);     // Catch: Throwable -> L6
        r4.close();
        return r4.f35522a;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static void b(InputStream r3, OutputStream r4) {
        c(r3, r4, true);
    }

    public static void c(InputStream r3, OutputStream r4, boolean r5) {
        ByteStreams.a(r3, r4);     // Catch: Throwable -> L6
        if (r5 == false) goto L12;
        r3.close();
        return;
    L12:
        return;
    L6:
        th = move-exception;
        if (r5 == false) goto L9;
        r3.close();
    L9:
        throw th;
    }

    public static Serializable d(InputStream r3) {
        Serializable r4 = (Serializable) new ObjectInputStream(r3).readObject();     // Catch: Throwable -> L5 ClassNotFoundException -> L7
        r3.close();
        return r4;
    L7:
        e = move-exception;
        IOException r5 = new IOException("Failed to deserialize object");     // Catch: Throwable -> L5
        r5.initCause(e);     // Catch: Throwable -> L5
        throw r5;     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        r3.close();
        throw th;
    }

    public static Serializable e(byte[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return d(new ByteArrayInputStream(r3));
    }

    public static void f(Object r3, OutputStream r4) {
        new ObjectOutputStream(r4).writeObject(r3);     // Catch: Throwable -> L5
        r4.close();
        return;
    L5:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static byte[] g(Object r3) {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        f(r3, r4);
        return r4.toByteArray();
    }
}
