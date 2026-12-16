package org.apache.http.client.utils;

import java.lang.reflect.Method;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class JdkIdn implements Idn {
    private final Method toUnicode;

    public JdkIdn() throws ClassNotFoundException {
        this.toUnicode = Class.forName("java.net.IDN").getMethod("toUnicode", new Class[]{String.class});     // Catch: NoSuchMethodException -> L5 SecurityException -> L7
        return;
    L5:
        e = move-exception;
        throw new IllegalStateException(e.getMessage(), e);
    L7:
        e = move-exception;
        throw new IllegalStateException(e.getMessage(), e);
    }

    @Override // org.apache.http.client.utils.Idn
    public String toUnicode(String r3) {
        return (String) this.toUnicode.invoke(null, new Object[]{r3});
    L6:
        e = move-exception;
        throw new IllegalStateException(e.getMessage(), e);
    L4:
        e = move-exception;
        Throwable r4 = e.getCause();
        throw new RuntimeException(r4.getMessage(), r4);
    }
}
