package com.google.api.client.util.store;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class DataStoreUtils {
    public static String a(DataStore r5) {
        StringBuilder r3 = new StringBuilder();     // Catch: IOException -> L12
        r3.append('{');     // Catch: IOException -> L12
        Iterator r4 = r5.keySet().iterator();     // Catch: IOException -> L12
        boolean r6 = true;
    L4:
        if (r4.hasNext() == false) goto L10;
        String r7 = (String) r4.next();     // Catch: IOException -> L12
        if (r6 == false) goto L8;
        r6 = false;
    L9:
        r3.append(r7);     // Catch: IOException -> L12
        r3.append('=');     // Catch: IOException -> L12
        r3.append(r5.get(r7));     // Catch: IOException -> L12
        goto L4
    L8:
        r3.append(", ");     // Catch: IOException -> L12
        goto L9
    L10:
        r3.append('}');     // Catch: IOException -> L12
        return r3.toString();
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
