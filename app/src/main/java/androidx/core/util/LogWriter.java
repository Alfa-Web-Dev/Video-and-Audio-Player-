package androidx.core.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@Deprecated
public class LogWriter extends Writer {
    private StringBuilder mBuilder;
    private final String mTag;

    public LogWriter(String r3) {
        this.mBuilder = new StringBuilder(128);
        this.mTag = r3;
    }

    private void flushBuilder() {
        if (this.mBuilder.length() <= 0) goto L6;
        Log.d(this.mTag, this.mBuilder.toString());
        StringBuilder r3 = this.mBuilder;
        r3.delete(0, r3.length());
        return;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        flushBuilder();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        flushBuilder();
    }

    @Override // java.io.Writer
    public void write(char[] r4, int r5, int r6) {
        int r3 = 0;
    L3:
        if (r3 >= r6) goto L9;
        char r7 = r4[r5 + r3];
        if (r7 != '\n') goto L7;
        flushBuilder();
    L8:
        r3 = r3 + 1;
        goto L3
    L7:
        this.mBuilder.append(r7);
        goto L8
    }
}
