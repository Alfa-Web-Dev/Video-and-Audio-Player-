package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class QueueFileLogStore implements FileLogStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f42247d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f42248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QueueFile f42250c;

    private static class LogBytes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f42254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42255b;

        LogBytes(byte[] r3, int r4) {
            this.f42254a = r3;
            this.f42255b = r4;
        }
    }

    static {
        f42247d = Charset.forName("UTF-8");
    }

    QueueFileLogStore(File r3, int r4) {
        this.f42248a = r3;
        this.f42249b = r4;
    }

    private void f(long r5, String r7) {
        if (this.f42250c == null) goto L19;
        if (r7 != null) goto L22;
        r7 = "null";
    L22:
        int r3 = this.f42249b / 4;     // Catch: IOException -> L10
        if (r7.length() <= r3) goto L12;
        r7 = "..." + r7.substring(r7.length() - r3);     // Catch: IOException -> L10
    L12:
        this.f42250c.e(String.format(Locale.US, "%d %s%n", new Object[]{Long.valueOf(r5), r7.replaceAll("\r", " ").replaceAll("\n", " ")}).getBytes(f42247d));     // Catch: IOException -> L10
    L13:
        if (this.f42250c.m() == true) goto L27;
        if (this.f42250c.J() <= this.f42249b) goto L26;
        this.f42250c.B();     // Catch: IOException -> L10
        goto L13
    L26:
        return;
    L27:
        return;
    L10:
        e = move-exception;
        Logger.f().e("There was a problem writing to the Crashlytics log.", e);
        return;
    }

    private LogBytes g() {
        if (this.f42248a.exists() == true) goto L5;
        return null;
    L5:
        h();
        QueueFile r3 = this.f42250c;
        if (r3 != null) goto L8;
        return null;
    L8:
        final int[] r4 = {0};
        final byte[] r5 = new byte[r3.J()];
        this.f42250c.k(new AnonymousClass1(this, r5, r4));     // Catch: IOException -> L11
    L14:
        return new LogBytes(r5, r4[0]);
    L11:
        e = move-exception;
        Logger.f().e("A problem occurred while reading the Crashlytics log file.", e);
        goto L14
    }

    private void h() {
        if (this.f42250c != null) goto L11;
        this.f42250c = new QueueFile(this.f42248a);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        Logger.f().e("Could not open log file: " + this.f42248a, e);
        return;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public byte[] a() {
        LogBytes r3 = g();
        if (r3 != null) goto L6;
        return null;
    L6:
        int r4 = r3.f42255b;
        byte[] r5 = new byte[r4];
        System.arraycopy(r3.f42254a, 0, r5, 0, r4);
        return r5;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void b() {
        d();
        this.f42248a.delete();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void c(long r3, String r4) {
        h();
        f(r3, r4);
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void d() {
        CommonUtils.f(this.f42250c, "There was a problem closing the Crashlytics log file.");
        this.f42250c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public String e() {
        byte[] r3 = a();
        if (r3 != null) goto L5;
        return null;
    L5:
        return new String(r3, f42247d);
    }
}
