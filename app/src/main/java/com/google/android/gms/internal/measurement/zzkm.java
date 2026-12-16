package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzkm {
    public static final /* synthetic */ int zzc = 0;
    private static final Object zzd = null;

    @Nullable
    private static volatile zzkh zze = null;
    private static volatile boolean zzf = false;
    private static final AtomicInteger zzh = null;
    final zzkg zza;
    final String zzb;
    private Object zzg;
    private volatile int zzi;
    private volatile Object zzj;
    private volatile boolean zzk;

    static {
        zzd = new Object();
        new AtomicReference();
        Preconditions.u(zzkk.zza, "BuildInfo must be non-null");
        zzh = new AtomicInteger();
    }

    /* synthetic */ zzkm(zzkg r3, String r4, Object r5, boolean r6, byte[] r7) {
        this.zzi = -1;
        if (r3.zza == null) goto L7;
        this.zza = r3;
        this.zzb = r4;
        this.zzg = r5;
        this.zzk = false;
        return;
    L7:
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void zzb(final Context r3) {
        if (zze != null) goto L33;
        if (r3 == null) goto L37;
        Object r4 = zzd;
        monitor-enter(r4);
    L27:
        th = move-exception;
        throw th;
    L9:
        if (zze != null) goto L29;
        monitor-enter(r4);     // Catch: Throwable -> L27
        zzkh r5 = zze;     // Catch: Throwable -> L18
        Context r6 = r3.getApplicationContext();     // Catch: Throwable -> L18
        if (r6 == null) goto L14;
        r3 = r6;
    L14:
        if (r5 != null) goto L16;
    L20:
        if (r5 == null) goto L22;
        zzjr.zzd();     // Catch: Throwable -> L18
        zzko.zzb();     // Catch: Throwable -> L18
        zzjy.zzc();     // Catch: Throwable -> L18
    L22:
        zze = new zzjn(r3, Suppliers.a(new zzkl(r3)));     // Catch: Throwable -> L18
        zzh.incrementAndGet();     // Catch: Throwable -> L18
    L23:
        monitor-exit(r4);     // Catch: Throwable -> L18
    L16:
        if (r5.zza() == r3) goto L23;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L29:
        monitor-exit(r4);     // Catch: Throwable -> L27
        return;
    L37:
        return;
    }

    public static void zzc() {
        zzh.incrementAndGet();
    }

    @Nullable
    abstract Object zza(Object r3);

    public final Object zzd() {
        int r3 = zzh.get();
        if (this.zzi >= r3) goto L53;
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L6:
        if (this.zzi >= r3) goto L48;
        zzkh r4 = zze;     // Catch: Throwable -> L14
        Optional r5 = Optional.d();     // Catch: Throwable -> L14
        Object r6 = null;
        if (r4 != null) goto L10;
    L16:
        String r7 = null;
    L17:
        if (r4 == null) goto L19;
        boolean r8 = true;
    L20:
        Preconditions.A(r8, "Must call PhenotypeFlagInitializer.maybeInit() first");     // Catch: Throwable -> L14
        zzkg r9 = this.zza;     // Catch: Throwable -> L14
        Uri r10 = r9.zza;     // Catch: Throwable -> L14
        if (r10 != null) goto L23;
        zzjv r11 = zzko.zza(r4.zza(), (String) Preconditions.t(null), zzki.zza);     // Catch: Throwable -> L14
    L27:
        if (r11 == null) goto L31;
        Object r12 = r11.zze(this.zzb);     // Catch: Throwable -> L14
        if (r12 == null) goto L31;
        Object r13 = zza(r12);     // Catch: Throwable -> L14
    L32:
        if (r13 == null) goto L35;
    L43:
        if (r5.h() == false) goto L47;
        if (r7 != null) goto L46;
        r13 = this.zzg;     // Catch: Throwable -> L14
        goto L47
    L46:
        r13 = zza(r7);     // Catch: Throwable -> L14
    L47:
        this.zzj = r13;     // Catch: Throwable -> L14
        this.zzi = r3;     // Catch: Throwable -> L14
        goto L48
    L35:
        if (r9.zzd == true) goto L39;
        String r14 = zzjy.zza(r4.zza()).zzb(this.zzb);     // Catch: Throwable -> L14
        if (r14 == null) goto L39;
        r6 = zza(r14);     // Catch: Throwable -> L14
    L39:
        if (r6 != null) goto L41;
        r13 = this.zzg;     // Catch: Throwable -> L14
        goto L43
    L41:
        r13 = r6;
    L31:
        r13 = null;
        goto L32
    L23:
        if (zzka.zza(r4.zza(), r10) == false) goto L25;
        r11 = zzjr.zza(r4.zza().getContentResolver(), r10, zzkj.zza);     // Catch: Throwable -> L14
        goto L27
    L25:
        r11 = null;
        goto L27
    L19:
        r8 = false;
        goto L20
    L10:
        if (r4.zzb() == null) goto L16;
        r5 = (Optional) ((Supplier) Preconditions.t(r4.zzb())).get();     // Catch: Throwable -> L14
        if (r5.h() == false) goto L16;
        zzjt r15 = (zzjt) r5.g();     // Catch: Throwable -> L14
        zzkg r16 = this.zza;     // Catch: Throwable -> L14
        r7 = r15.zza(r16.zza, null, r16.zzc, this.zzb);     // Catch: Throwable -> L14
    L48:
        monitor-exit(this);     // Catch: Throwable -> L14
    L53:
        return this.zzj;
    }
}
