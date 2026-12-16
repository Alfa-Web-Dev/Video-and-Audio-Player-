package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcr {

    @VisibleForTesting
    final AtomicReference zza;
    public final AtomicReference zzb;

    @VisibleForTesting
    public final AtomicReference zzc;
    private final Application zzd;
    private final zzco zze;
    private final Executor zzf;
    private final boolean zzg;
    private final AtomicReference zzh;
    private final AtomicReference zzi;
    private final AtomicReference zzj;
    private final AtomicReference zzk;
    private final AtomicReference zzl;

    zzcr(zzad r3, Application r4, Executor r5, zzco r6, boolean r7) {
        this.zzh = new AtomicReference(new ArrayDeque());
        this.zzb = new AtomicReference(new ArrayDeque());
        this.zzi = new AtomicReference(new ArrayDeque());
        this.zzj = new AtomicReference(new ArrayDeque());
        this.zzk = new AtomicReference(new ArrayDeque());
        this.zzl = new AtomicReference(new ArrayDeque());
        this.zzc = new AtomicReference(new ArrayDeque());
        this.zzg = r7;
        this.zzd = r4;
        this.zze = r6;
        this.zzf = r5;
        this.zza = new AtomicReference(null);
    }

    public static /* synthetic */ void zza(zzcr r3) {
        r3.zzl();
    }

    @WorkerThread
    private final void zzl() {
        String r3 = (String) this.zza.get();
        if (r3 != null) goto L6;
        Log.w("UserMessagingPlatform", "Metrics reporting URL is not set yet.");
        return;
    L6:
        AtomicReference r4 = this.zzl;
        int r5 = ((Queue) r4.get()).size();
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L28;
        zzif r7 = (zzif) ((Queue) r4.get()).poll();
        if (r7 == null) goto L27;
        HttpURLConnection r8 = (HttpURLConnection) new URI(r3).toURL().openConnection();     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.zzd));     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setConnectTimeout(10000);     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setReadTimeout(30000);     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setDoOutput(true);     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setRequestMethod("POST");     // Catch: URISyntaxException -> L18 IOException -> L20
        r8.setRequestProperty("Content-Type", "application/protobuf");     // Catch: URISyntaxException -> L18 IOException -> L20
        r7.zzE(r8.getOutputStream());     // Catch: URISyntaxException -> L18 IOException -> L20
        int r9 = r8.getResponseCode();     // Catch: URISyntaxException -> L18 IOException -> L20
        if (r9 == 200) goto L27;
        if (r9 == 204) goto L27;
        if (r8.getErrorStream() == null) goto L22;
        String r10 = new Scanner(r8.getErrorStream()).useDelimiter("\\A").next();     // Catch: URISyntaxException -> L18 IOException -> L20
    L23:
        Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: Http error code - " + r9 + ".\n" + r10);     // Catch: URISyntaxException -> L18 IOException -> L20
        ((Queue) r4.get()).add(r7);     // Catch: URISyntaxException -> L18 IOException -> L20
        goto L27
    L22:
        r10 = null;
        goto L23
    L20:
        e = move-exception;
        Log.w("UserMessagingPlatform", "Fail to ping metrics reporting URL: ".concat(String.valueOf(e.getMessage())));
        ((Queue) this.zzl.get()).add(r7);
    L18:
        e = move-exception;
        Log.w("UserMessagingPlatform", "Metrics reporting URL " + r3 + " is not valid: " + e.getMessage());
    L27:
        r6 = r6 + 1;
        goto L7
    }

    private final void zzm(Queue r5, int r6, int r7, String r8) {
        Long r9 = (Long) r5.poll();
        if (r9 == null) goto L12;
        long r3 = System.currentTimeMillis() - r9.longValue();
        if (r8 == null) goto L7;
        r6 = r7;
    L7:
        AtomicReference r10 = this.zzl;
        ((Queue) r10.get()).add(this.zze.zza(r6, r8, r3));
        if (this.zzg == false) goto L10;
        ((ArrayDeque) this.zzc.get()).addAll((Collection) r10.get());
    L10:
        this.zzf.execute(new zzcq(this));
        return;
    }

    public final void zzb(String r4) {
        zzm((Queue) this.zzj.get(), 10, 11, r4);
    }

    public final void zzc() {
        ((Queue) this.zzj.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void zzd(String r4) {
        zzm((Queue) this.zzb.get(), 4, 5, r4);
    }

    public final void zze(String r4) {
        zzm((Queue) this.zzi.get(), 6, 7, r4);
    }

    public final void zzf() {
        ((Queue) this.zzi.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void zzg(String r4) {
        zzm((Queue) this.zzh.get(), 8, 9, r4);
    }

    public final void zzh() {
        ((Queue) this.zzh.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void zzi() {
        ((Queue) this.zzk.get()).add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void zzj() {
        zzm((Queue) this.zzk.get(), 3, 2, null);
    }

    public final void zzk(String r3) {
        this.zza.set(r3);
    }
}
