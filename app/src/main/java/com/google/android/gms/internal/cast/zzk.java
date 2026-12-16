package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Preconditions;
import com.vungle.ads.internal.protos.Sdk;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
@MainThread
public final class zzk {
    private static final Logger zza = null;
    private final zzf zzb;
    private final zzm zzc;
    private final zzh zzd;
    private final Runnable zze;
    private final Handler zzf;
    private final SharedPreferences zzg;

    @Nullable
    private zzl zzh;

    @Nullable
    private CastSession zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        zza = new Logger("ApplicationAnalytics");
    }

    public zzk(SharedPreferences r3, zzf r4, Bundle r5, String r6) {
        this.zzg = r3;
        this.zzb = r4;
        this.zzc = new zzm(r5, r6);
        this.zzd = new zzh(this);
        this.zzf = new zzdy(Looper.getMainLooper());
        this.zze = new zzg(this);
    }

    static /* bridge */ /* synthetic */ SharedPreferences zza(zzk r3) {
        return r3.zzg;
    }

    static /* bridge */ /* synthetic */ zzf zzb(zzk r3) {
        return r3.zzb;
    }

    static /* bridge */ /* synthetic */ zzl zzd(zzk r3) {
        return r3.zzh;
    }

    static /* bridge */ /* synthetic */ zzm zze(zzk r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ Logger zzf() {
        return zza;
    }

    public static /* synthetic */ void zzg(zzk r3) {
        zzl r4 = r3.zzh;
        if (r4 == null) goto L5;
        zzmq r5 = r3.zzc.zza(r4);
        r3.zzb.zzd(r5, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
    L5:
        r3.zzw();
    }

    static /* bridge */ /* synthetic */ void zzh(zzk r3, zzl r4) {
        r3.zzh = null;
    }

    static /* bridge */ /* synthetic */ void zzi(zzk r3, CastSession r4) {
        r3.zzi = r4;
    }

    static /* bridge */ /* synthetic */ void zzj(zzk r3, boolean r4) {
        r3.zzk = r4;
    }

    static /* bridge */ /* synthetic */ void zzk(zzk r3) {
        r3.zzt();
    }

    static /* bridge */ /* synthetic */ void zzl(zzk r3) {
        r3.zzu();
    }

    static /* bridge */ /* synthetic */ void zzm(zzk r3) {
        r3.zzv();
    }

    static /* bridge */ /* synthetic */ void zzn(zzk r3, int r4) {
        zza.d("log session ended with error = %d", new Object[]{Integer.valueOf(r4)});
        r3.zzu();
        zzmq r5 = r3.zzc.zze(r3.zzh, r4);
        r3.zzb.zzd(r5, 228);
        r3.zzt();
        if (r3.zzk == true) goto L6;
        r3.zzh = null;
        return;
    }

    static /* bridge */ /* synthetic */ void zzo(zzk r3, SharedPreferences r4, String r5) {
        boolean r6 = false;
        if (r3.zzz(r5) == false) goto L6;
        zza.d("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
        Preconditions.checkNotNull(r3.zzh);
        return;
    L6:
        r3.zzh = zzl.zzb(r4);
        if (r3.zzz(r5) == false) goto L10;
        zza.d("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
        Preconditions.checkNotNull(r3.zzh);
        zzl.zza = r3.zzh.zzd + 1;
        return;
    L10:
        zza.d("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
        zzl r7 = zzl.zza(r3.zzj);
        r3.zzh = r7;
        zzl r8 = (zzl) Preconditions.checkNotNull(r7);
        CastSession r9 = r3.zzi;
        if (r9 != null) goto L13;
    L15:
        r8.zzj = r6;
        zzl r10 = (zzl) Preconditions.checkNotNull(r3.zzh);
        r10.zzb = zzs();
        ((zzl) Preconditions.checkNotNull(r3.zzh)).zzf = r5;
        return;
    L13:
        if (r9.zzj() == false) goto L15;
        r6 = true;
        goto L15
    }

    static /* bridge */ /* synthetic */ void zzp(zzk r3) {
        r3.zzh.zzc(r3.zzg);
    }

    static /* bridge */ /* synthetic */ void zzq(zzk r3) {
        r3.zzw();
    }

    static /* bridge */ /* synthetic */ void zzr(zzk r3, boolean r4) {
        Logger r5 = zza;
        if (true == r4) goto L5;
        String r6 = "foreground";
    L6:
        r5.d("update app visibility to %s", new Object[]{r6});
        r3.zzj = r4;
        zzl r7 = r3.zzh;
        if (r7 == null) goto L10;
        r7.zzi = r4;
        return;
    L10:
        return;
    L5:
        r6 = "background";
        goto L6
    }

    @Pure
    private static String zzs() {
        return ((CastContext) Preconditions.checkNotNull(CastContext.getSharedInstance())).getCastOptions().getReceiverApplicationId();
    }

    private final void zzt() {
        this.zzf.removeCallbacks(this.zze);
    }

    @EnsuresNonNull
    private final void zzu() {
        if (zzy() == false) goto L14;
        CastSession r3 = this.zzi;
        if (r3 == null) goto L7;
        CastDevice r4 = r3.getCastDevice();
    L8:
        if (r4 != null) goto L10;
    L12:
        Preconditions.checkNotNull(this.zzh);
        return;
    L10:
        if (TextUtils.equals(this.zzh.zzc, r4.zzc()) == true) goto L12;
        zzx(r4);
        goto L12
    L7:
        r4 = null;
        goto L8
    L14:
        zza.w("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]);
        zzv();
    }

    @EnsuresNonNull
    private final void zzv() {
        int r3 = 0;
        zza.d("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        zzl r4 = zzl.zza(this.zzj);
        this.zzh = r4;
        zzl r5 = (zzl) Preconditions.checkNotNull(r4);
        CastSession r6 = this.zzi;
        if (r6 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        r5.zzj = r7;
        ((zzl) Preconditions.checkNotNull(this.zzh)).zzb = zzs();
        CastSession r8 = this.zzi;
        if (r8 != null) goto L11;
        CastDevice r9 = null;
    L12:
        if (r9 == null) goto L14;
        zzx(r9);
    L14:
        zzl r10 = (zzl) Preconditions.checkNotNull(this.zzh);
        CastSession r11 = this.zzi;
        if (r11 == null) goto L18;
        r3 = r11.zzk();
    L18:
        r10.zzk = r3;
        Preconditions.checkNotNull(this.zzh);
        return;
    L11:
        r9 = r8.getCastDevice();
        goto L12
    L5:
        if (r6.zzj() == false) goto L7;
        r7 = true;
        goto L8
    }

    private final void zzw() {
        ((Handler) Preconditions.checkNotNull(this.zzf)).postDelayed((Runnable) Preconditions.checkNotNull(this.zze), 300000);
    }

    private final void zzx(CastDevice r3) {
        zzl r4 = this.zzh;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.zzc = r3.zzc();
        r4.zzg = r3.zza();
        r4.zzh = r3.getModelName();
    }

    @EnsuresNonNullIf
    private final boolean zzy() {
        if (this.zzh != null) goto L6;
        zza.d("The analytics session is null when matching with application ID.", new Object[0]);
        return false;
    L6:
        String r3 = zzs();
        if (r3 == null) goto L15;
        String r4 = this.zzh.zzb;
        if (r4 == null) goto L15;
        if (TextUtils.equals(r4, r3) == false) goto L15;
        Preconditions.checkNotNull(this.zzh);
        return true;
    L15:
        zza.d("The analytics session doesn't match the application ID %s", new Object[]{r3});
        return false;
    }

    private final boolean zzz(String r4) {
        if (zzy() == true) goto L5;
        return false;
    L5:
        Preconditions.checkNotNull(this.zzh);
        if (r4 == null) goto L14;
        String r3 = this.zzh.zzf;
        if (r3 == null) goto L14;
        if (TextUtils.equals(r3, r4) == false) goto L14;
        return true;
    L14:
        zza.d("The analytics session doesn't match the receiver session ID %s.", new Object[]{r4});
        return false;
    }

    public final zzh zzc() {
        return this.zzd;
    }
}
