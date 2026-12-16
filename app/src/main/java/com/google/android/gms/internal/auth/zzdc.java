package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdc {
    private static final Object zza = null;
    public static final /* synthetic */ int zzd = 0;

    @Nullable
    private static volatile zzda zze = null;
    private static volatile boolean zzf = false;
    private static final AtomicReference zzg = null;
    private static final zzde zzh = null;
    private static final AtomicInteger zzi = null;
    final zzcz zzb;
    final String zzc;
    private final Object zzj;
    private volatile int zzk;
    private volatile Object zzl;

    static {
        zza = new Object();
        zzg = new AtomicReference();
        zzh = new zzde(zzcu.zza);
        zzi = new AtomicInteger();
    }

    /* synthetic */ zzdc(zzcz r3, String r4, Object r5, boolean r6, zzdb r7) {
        this.zzk = -1;
        if (r3.zza == null) goto L7;
        this.zzb = r3;
        this.zzc = r4;
        this.zzj = r5;
        return;
    L7:
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzc() {
        zzi.incrementAndGet();
    }

    public static void zzd(final Context r3) {
        if (zze != null) goto L31;
        if (r3 == null) goto L35;
        Object r4 = zza;
        monitor-enter(r4);
    L25:
        th = move-exception;
        throw th;
    L9:
        if (zze != null) goto L27;
        monitor-enter(r4);     // Catch: Throwable -> L25
        zzda r5 = zze;     // Catch: Throwable -> L18
        Context r6 = r3.getApplicationContext();     // Catch: Throwable -> L18
        if (r6 == null) goto L14;
        r3 = r6;
    L14:
        if (r5 != null) goto L16;
    L20:
        zzcg.zzd();     // Catch: Throwable -> L18
        zzdd.zzc();     // Catch: Throwable -> L18
        zzco.zze();     // Catch: Throwable -> L18
        zze = new zzcd(r3, zzdo.zza(new zzct(r3)));     // Catch: Throwable -> L18
        zzi.incrementAndGet();     // Catch: Throwable -> L18
    L21:
        monitor-exit(r4);     // Catch: Throwable -> L18
    L16:
        if (r5.zza() == r3) goto L21;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L27:
        monitor-exit(r4);     // Catch: Throwable -> L25
        return;
    L35:
        return;
    }

    abstract Object zza(Object r3);

    public final Object zzb() {
        int r3 = zzi.get();
        if (this.zzk >= r3) goto L55;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L6:
        if (this.zzk >= r3) goto L50;
        zzda r4 = zze;     // Catch: Throwable -> L12
        zzdh r5 = zzdh.zzc();     // Catch: Throwable -> L12
        Object r6 = null;
        if (r4 == null) goto L14;
        r5 = (zzdh) r4.zzb().zza();     // Catch: Throwable -> L12
        if (r5.zzb() == false) goto L14;
        zzci r7 = (zzci) r5.zza();     // Catch: Throwable -> L12
        zzcz r8 = this.zzb;     // Catch: Throwable -> L12
        String r9 = r7.zza(r8.zza, null, r8.zzc, this.zzc);     // Catch: Throwable -> L12
    L16:
        if (r4 == null) goto L49;
        Uri r10 = this.zzb.zza;     // Catch: Throwable -> L12
        if (r10 != null) goto L20;
        zzcl r11 = zzdd.zza(r4.zza(), null, zzcs.zza);     // Catch: Throwable -> L12
    L24:
        if (r11 == null) goto L28;
        Object r12 = r11.zzb(this.zzc);     // Catch: Throwable -> L12
        if (r12 == null) goto L28;
        Object r13 = zza(r12);     // Catch: Throwable -> L12
    L29:
        if (r13 != null) goto L43;
        if (this.zzb.zzd == true) goto L39;
        zzco r14 = zzco.zza(r4.zza());     // Catch: Throwable -> L12
        if (this.zzb.zzd == false) goto L35;
        String r15 = null;
    L36:
        String r16 = r14.zzc(r15);     // Catch: Throwable -> L12
        if (r16 == null) goto L39;
        r6 = zza(r16);     // Catch: Throwable -> L12
        goto L39
    L35:
        r15 = this.zzc;     // Catch: Throwable -> L12
    L39:
        if (r6 != null) goto L41;
        r13 = this.zzj;     // Catch: Throwable -> L12
        goto L43
    L41:
        r13 = r6;
    L43:
        if (r5.zzb() == false) goto L47;
        if (r9 != null) goto L46;
        r13 = this.zzj;     // Catch: Throwable -> L12
        goto L47
    L46:
        r13 = zza(r9);     // Catch: Throwable -> L12
    L47:
        this.zzl = r13;     // Catch: Throwable -> L12
        this.zzk = r3;     // Catch: Throwable -> L12
    L28:
        r13 = null;
        goto L29
    L20:
        if (zzcq.zza(r4.zza(), r10) == false) goto L22;
        r11 = zzcg.zza(r4.zza().getContentResolver(), this.zzb.zza, zzcs.zza);     // Catch: Throwable -> L12
        goto L24
    L22:
        r11 = null;
        goto L24
    L49:
        throw new IllegalStateException("Must call PhenotypeFlag.init() first");     // Catch: Throwable -> L12
    L14:
        r9 = null;
    L50:
        monitor-exit(this);     // Catch: Throwable -> L12
    L55:
        return this.zzl;
    }
}
