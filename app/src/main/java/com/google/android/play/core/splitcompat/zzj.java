package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class zzj implements zzl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f34669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzt f34670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ZipFile f34671c;

    zzj(zzn r3, Set r4, zzt r5, ZipFile r6) {
        this.f34669a = r4;
        this.f34670b = r5;
        this.f34671c = r6;
    }

    @Override // com.google.android.play.core.splitcompat.zzl
    public final void a(zzm r5, File r6, boolean r7) {
        this.f34669a.add(r6);
        if (r7 == true) goto L32;
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", new Object[]{this.f34670b.b(), r5.f34672a, this.f34670b.a().getAbsolutePath(), r5.f34673b.getName(), r6.getAbsolutePath()}));
        ZipFile r8 = this.f34671c;
        ZipEntry r9 = r5.f34673b;
        byte[] r3 = new byte[4096];
        if (r6.exists() == false) goto L7;
        r6.delete();
    L7:
        InputStream r10 = r8.getInputStream(r9);
        FileOutputStream r11 = new FileOutputStream(r6);     // Catch: Throwable -> L19
        zze.m(r6);     // Catch: Throwable -> L14
    L10:
        int r12 = r10.read(r3);     // Catch: Throwable -> L14
        if (r12 <= 0) goto L16;
        r11.write(r3, 0, r12);     // Catch: Throwable -> L14
    L16:
        r11.close();     // Catch: Throwable -> L19
        r10.close();
        return;
    L14:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L19
    L23:
        th = move-exception;
        zzf.a(th, th);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        if (r10 != null) goto L34;
    L31:
        throw th;
    L34:
        r10.close();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        zzf.a(th, th);
        goto L31
    }
}
