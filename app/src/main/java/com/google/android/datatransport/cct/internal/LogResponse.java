package com.google.android.datatransport.cct.internal;

import android.util.JsonReader;
import android.util.JsonToken;
import com.google.auto.value.AutoValue;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class LogResponse {
    public LogResponse() {
    }

    static LogResponse a(long r3) {
        return new AutoValue_LogResponse(r3);
    }

    public static LogResponse b(Reader r3) {
        JsonReader r4 = new JsonReader(r3);
        r4.beginObject();     // Catch: Throwable -> L13
    L5:
        if (r4.hasNext() == false) goto L20;
        if (r4.nextName().equals("nextRequestWaitMillis") == true) goto L9;
        r4.skipValue();     // Catch: Throwable -> L13
        goto L5
    L9:
        if (r4.peek() != JsonToken.STRING) goto L15;
        LogResponse r5 = a(Long.parseLong(r4.nextString()));     // Catch: Throwable -> L13
        r4.close();
        return r5;
    L15:
        LogResponse r6 = a(r4.nextLong());     // Catch: Throwable -> L13
        r4.close();
        return r6;
    L20:
        throw new IOException("Response is missing nextRequestWaitMillis field.");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r4.close();
        throw th;
    }

    public abstract long c();
}
