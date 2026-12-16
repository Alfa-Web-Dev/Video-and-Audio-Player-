package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import com.google.android.play.core.splitcompat.SplitCompat;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class zzak implements com.google.android.play.core.splitinstall.zzh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.zze f34710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzam f34711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f34712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.zzs f34713e;

    public zzak(Context r3, Executor r4, zzam r5, com.google.android.play.core.splitcompat.zze r6, com.google.android.play.core.splitcompat.zzs r7) {
        this.f34709a = r3;
        this.f34710b = r6;
        this.f34711c = r5;
        this.f34712d = r4;
        this.f34713e = r7;
    }

    static /* bridge */ /* synthetic */ zzam b(zzak r3) {
        return r3.f34711c;
    }

    static /* bridge */ /* synthetic */ void c(zzak r3, List r4, com.google.android.play.core.splitinstall.zzf r5) {
        Integer r6 = r3.e(r4);
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.intValue() != 0) goto L9;
        r5.zzc();
        return;
    L9:
        r5.zzb(r6.intValue());
    }

    static /* bridge */ /* synthetic */ void d(zzak r3, com.google.android.play.core.splitinstall.zzf r4) {
        if (SplitCompat.e(zzbr.a(r3.f34709a)) == true) goto L7;
        Log.e("SplitCompat", "Emulating splits failed.");
        r4.zzb(-12);
        return;
    L7:
        Log.i("SplitCompat", "Splits installed.");
        r4.zza();
        return;
    L9:
        e = move-exception;
        Log.e("SplitCompat", "Error emulating splits.", e);
        r4.zzb(-12);
    }

    private final Integer e(List r13) {
        FileChannel r3 = new RandomAccessFile(this.f34710b.d(), "rw").getChannel();     // Catch: Exception -> L94
        Integer r4 = null;
        FileLock r5 = r3.tryLock();     // Catch: Throwable -> L7 OverlappingFileLockException -> L9
    L10:
        if (r5 != null) goto L122;
    L97:
        if (r3 == null) goto L99;
        r3.close();     // Catch: Exception -> L94
    L99:
        return r4;
    L122:
        Log.i("SplitCompat", "Copying splits.");     // Catch: Throwable -> L7 Exception -> L54
        Iterator r14 = r13.iterator();     // Catch: Throwable -> L7 Exception -> L54
    L12:
        int r6 = 0;
        if (r14.hasNext() == false) goto L62;
        Intent r7 = (Intent) r14.next();     // Catch: Throwable -> L7 Exception -> L54
        String r8 = r7.getStringExtra("split_id");     // Catch: Throwable -> L7 Exception -> L54
        AssetFileDescriptor r9 = this.f34709a.getContentResolver().openAssetFileDescriptor(r7.getData(), "r");     // Catch: Throwable -> L7 Exception -> L54
        File r10 = this.f34710b.e(r8);     // Catch: Throwable -> L20
        if (r10.exists() == false) goto L23;
        if (r10.length() == r9.getLength()) goto L23;
    L25:
        if (this.f34710b.g(r8).exists() == true) goto L51;
        BufferedInputStream r11 = new BufferedInputStream(r9.createInputStream());     // Catch: Throwable -> L20
        FileOutputStream r12 = new FileOutputStream(r10);     // Catch: Throwable -> L39
        byte[] r15 = new byte[4096];     // Catch: Throwable -> L34
    L30:
        int r16 = r11.read(r15);     // Catch: Throwable -> L34
        if (r16 <= 0) goto L36;
        r12.write(r15, 0, r16);     // Catch: Throwable -> L34
    L36:
        r12.close();     // Catch: Throwable -> L39
        r11.close();     // Catch: Throwable -> L20
    L34:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L43
    L45:
        throw th;     // Catch: Throwable -> L39
    L43:
        th = move-exception;
        zzai.a(th, th);     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L48
    L50:
        throw th;     // Catch: Throwable -> L20
    L48:
        th = move-exception;
        zzai.a(th, th);     // Catch: Throwable -> L20
    L51:
        if (r9 == null) goto L12;
        r9.close();     // Catch: Throwable -> L7 Exception -> L54
    L23:
        if (r10.exists() == true) goto L51;
    L20:
        th = move-exception;
        if (r9 != null) goto L102;
    L61:
        throw th;     // Catch: Throwable -> L7 Exception -> L54
    L102:
        r9.close();     // Catch: Throwable -> L59
    L59:
        th = move-exception;
        zzai.a(th, th);     // Catch: Throwable -> L7 Exception -> L54
        goto L61
    L62:
        Log.i("SplitCompat", "Splits copied.");     // Catch: Throwable -> L7 Exception -> L54
        File[] r17 = this.f34710b.b().listFiles();     // Catch: Throwable -> L7 IOException -> L84
    L118:
    L79:
        e = move-exception;
        Log.e("SplitCompat", "Error verifying splits.", e);     // Catch: Throwable -> L7
    L82:
        r6 = -11;
    L87:
        r4 = Integer.valueOf(r6);     // Catch: Throwable -> L7
        r5.release();     // Catch: Throwable -> L7
        goto L97
    L66:
        if (this.f34711c.c(r17) == false) goto L81;
        if (this.f34711c.a(r17) == false) goto L81;
        File[] r18 = this.f34710b.b().listFiles();     // Catch: Throwable -> L7 IOException -> L74
        Arrays.sort(r18);     // Catch: Throwable -> L7 IOException -> L74
        int r19 = r18.length;     // Catch: Throwable -> L7 IOException -> L74
    L70:
        r19 = r19 - 1;     // Catch: Throwable -> L7 IOException -> L74
        if (r19 < 0) goto L76;
        com.google.android.play.core.splitcompat.zze.m(r18[r19]);     // Catch: Throwable -> L7 IOException -> L74
        File r20 = r18[r19];     // Catch: Throwable -> L7 IOException -> L74
        r20.renameTo(this.f34710b.f(r20));     // Catch: Throwable -> L7 IOException -> L74
    L76:
        Log.i("SplitCompat", "Splits verified.");     // Catch: Throwable -> L7
    L74:
        e = move-exception;
        Log.e("SplitCompat", "Cannot write verified split.", e);     // Catch: Throwable -> L7
    L78:
        r6 = -13;
        goto L87
    L81:
        Log.e("SplitCompat", "Split verification failed.");     // Catch: Throwable -> L7
    L84:
        e = move-exception;
        Log.e("SplitCompat", "Cannot access directory for unverified splits.", e);     // Catch: Throwable -> L7
    L54:
        e = move-exception;
        Log.e("SplitCompat", "Error copying splits.", e);     // Catch: Throwable -> L7
    L9:
        r5 = null;
    L7:
        th = move-exception;
        if (r3 != null) goto L104;
    L96:
        throw th;     // Catch: Exception -> L94
    L104:
        r3.close();     // Catch: Throwable -> L92
    L92:
        th = move-exception;
        zzai.a(th, th);     // Catch: Exception -> L94
    L94:
        e = move-exception;
        Log.e("SplitCompat", "Error locking files.", e);
        return -13;
    }

    @Override // com.google.android.play.core.splitinstall.zzh
    public final void a(List r3, com.google.android.play.core.splitinstall.zzf r4) {
        if (SplitCompat.f() == false) goto L7;
        this.f34712d.execute(new zzaj(this, r3, r4));
        return;
    L7:
        throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
    }
}
