package com.mbridge.msdk.foundation.tools;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class w0 {
    public static String a(Object r3) {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        ObjectOutputStream r5 = new ObjectOutputStream(r4);     // Catch: IOException -> L5
        r5.writeObject(r3);     // Catch: IOException -> L5
        byte[] r6 = r4.toByteArray();     // Catch: IOException -> L5
        r5.flush();     // Catch: IOException -> L5
        r5.close();     // Catch: IOException -> L5
        return new String(r6, "ISO-8859-1");
    L5:
        e = move-exception;
        q0.b("SerializeTools", "IOException", e);
        return "";
    }

    public static Object a(String r3) {
        ByteArrayInputStream r4 = new ByteArrayInputStream(r3.getBytes("ISO-8859-1"));     // Catch: Exception -> L4
        ObjectInputStream r5 = new ObjectInputStream(r4);     // Catch: Exception -> L4
        Object r6 = r5.readObject();     // Catch: Exception -> L4
        r5.close();     // Catch: Exception -> L4
        r4.close();     // Catch: Exception -> L4
        return r6;
    L4:
        e = move-exception;
        q0.b("SerializeTools", "Exception", e);
        return null;
    }
}
