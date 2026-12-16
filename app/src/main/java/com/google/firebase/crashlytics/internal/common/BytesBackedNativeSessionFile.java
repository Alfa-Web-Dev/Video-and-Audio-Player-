package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
class BytesBackedNativeSessionFile implements NativeSessionFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f42028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42030c;

    BytesBackedNativeSessionFile(String r3, String r4, byte[] r5) {
        this.f42029b = r3;
        this.f42030c = r4;
        this.f42028a = r5;
    }

    private byte[] c() {
        if (d() == false) goto L25;
        return null;
    L25:
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L24
        GZIPOutputStream r4 = new GZIPOutputStream(r3);     // Catch: Throwable -> L11
        r4.write(this.f42028a);     // Catch: Throwable -> L13
        r4.finish();     // Catch: Throwable -> L13
        byte[] r5 = r3.toByteArray();     // Catch: Throwable -> L13
        r4.close();     // Catch: Throwable -> L11
        r3.close();     // Catch: IOException -> L24
        return r5;
    L13:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L16
    L18:
        throw th;     // Catch: Throwable -> L11
    L16:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L21
    L23:
        throw th;     // Catch: IOException -> L24
    L21:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L24
    L24:
        return null;
    }

    private boolean d() {
        byte[] r3 = this.f42028a;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.length == 0) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public String a() {
        return this.f42030c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public CrashlyticsReport.FilesPayload.File b() {
        byte[] r3 = c();
        if (r3 != null) goto L7;
        return null;
    L7:
        return CrashlyticsReport.FilesPayload.File.a().b(r3).c(this.f42029b).a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        if (d() == false) goto L7;
        return null;
    L7:
        return new ByteArrayInputStream(this.f42028a);
    }
}
