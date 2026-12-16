package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
class FileBackedNativeSessionFile implements NativeSessionFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f42144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42146c;

    FileBackedNativeSessionFile(String r3, String r4, File r5) {
        this.f42145b = r3;
        this.f42146c = r4;
        this.f42144a = r5;
    }

    private byte[] c() {
        byte[] r3 = new byte[8192];
        InputStream r4 = getStream();     // Catch: IOException -> L42
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L12
        GZIPOutputStream r6 = new GZIPOutputStream(r5);     // Catch: Throwable -> L14
        if (r4 != null) goto L45;
        r6.close();     // Catch: Throwable -> L14
        r5.close();     // Catch: Throwable -> L12
        if (r4 == null) goto L11;
        r4.close();     // Catch: IOException -> L42
    L11:
        return null;
    L45:
        int r7 = r4.read(r3);     // Catch: Throwable -> L19
        if (r7 <= 0) goto L21;
        r6.write(r3, 0, r7);     // Catch: Throwable -> L19
        goto L45
    L21:
        r6.finish();     // Catch: Throwable -> L19
        byte[] r8 = r5.toByteArray();     // Catch: Throwable -> L19
        r6.close();     // Catch: Throwable -> L14
        r5.close();     // Catch: Throwable -> L12
        r4.close();     // Catch: IOException -> L42
        return r8;
    L19:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L28
    L30:
        throw th;     // Catch: Throwable -> L14
    L28:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L33
    L35:
        throw th;     // Catch: Throwable -> L12
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        if (r4 != null) goto L51;
    L41:
        throw th;     // Catch: IOException -> L42
    L51:
        r4.close();     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L42
    L42:
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public String a() {
        return this.f42146c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public CrashlyticsReport.FilesPayload.File b() {
        byte[] r3 = c();
        if (r3 != null) goto L5;
        return null;
    L5:
        return CrashlyticsReport.FilesPayload.File.a().b(r3).c(this.f42145b).a();
    }

    @Override // com.google.firebase.crashlytics.internal.common.NativeSessionFile
    public InputStream getStream() {
        if (this.f42144a.exists() == true) goto L5;
    L9:
        return null;
    L5:
        if (this.f42144a.isFile() == false) goto L9;
        return new FileInputStream(this.f42144a);
    }
}
