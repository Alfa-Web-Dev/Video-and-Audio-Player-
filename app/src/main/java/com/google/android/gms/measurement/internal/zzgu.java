package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgu extends zzjf {
    private char zza;
    private long zzb;

    @GuardedBy("this")
    private String zzc;
    private final zzgs zzd;
    private final zzgs zze;
    private final zzgs zzf;
    private final zzgs zzg;
    private final zzgs zzh;
    private final zzgs zzi;
    private final zzgs zzj;
    private final zzgs zzk;
    private final zzgs zzl;

    zzgu(zzic r4) {
        super(r4);
        this.zza = 0;
        this.zzb = -1;
        this.zzd = new zzgs(this, 6, false, false);
        this.zze = new zzgs(this, 6, true, false);
        this.zzf = new zzgs(this, 6, false, true);
        this.zzg = new zzgs(this, 5, false, false);
        this.zzh = new zzgs(this, 5, true, false);
        this.zzi = new zzgs(this, 5, false, true);
        this.zzj = new zzgs(this, 4, false, false);
        this.zzk = new zzgs(this, 3, false, false);
        this.zzl = new zzgs(this, 2, false, false);
    }

    protected static Object zzl(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new zzgt(r3);
    }

    static String zzo(boolean r3, String r4, Object r5, Object r6, Object r7) {
        String r8 = zzp(r3, r5);
        String r9 = zzp(r3, r6);
        String r10 = zzp(r3, r7);
        StringBuilder r11 = new StringBuilder();
        String r12 = "";
        if (r4 != null) goto L6;
        r4 = "";
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L8;
        r11.append(r4);
        r12 = ": ";
    L8:
        String r13 = ", ";
        if (TextUtils.isEmpty(r8) == true) goto L12;
        r11.append(r12);
        r11.append(r8);
        r12 = ", ";
    L12:
        if (TextUtils.isEmpty(r9) == true) goto L14;
        r11.append(r12);
        r11.append(r9);
    L16:
        if (TextUtils.isEmpty(r10) == true) goto L19;
        r11.append(r13);
        r11.append(r10);
    L19:
        return r11.toString();
    L14:
        r13 = r12;
        goto L16
    }

    @VisibleForTesting
    static String zzp(boolean r9, Object r10) {
        String r3 = "";
        if (r10 != null) goto L6;
        return "";
    L6:
        if ((r10 instanceof Integer) == false) goto L8;
        r10 = Long.valueOf(((Integer) r10).intValue());
    L8:
        int r4 = 0;
        if ((r10 instanceof Long) == false) goto L23;
        if (r9 == false) goto L12;
        Long r11 = (Long) r10;
        if (Math.abs(r11.longValue()) < 100) goto L16;
        char r12 = r10.toString().charAt(0);
        String r13 = String.valueOf(Math.abs(r11.longValue()));
        long r5 = Math.round(Math.pow(10.0d, r13.length() - 1));
        long r6 = Math.round(Math.pow(10.0d, r13.length()) - 1.0d);
        int r14 = String.valueOf(r5).length();
        if (r12 != '-') goto L20;
        r3 = "-";
    L20:
        int r15 = r3.length() + r14;
        StringBuilder r7 = new StringBuilder(((r15 + 3) + r3.length()) + String.valueOf(r6).length());
        r7.append(r3);
        r7.append(r5);
        r7.append("...");
        r7.append(r3);
        r7.append(r6);
        return r7.toString();
    L16:
        return r10.toString();
    L12:
        return r10.toString();
    L23:
        if ((r10 instanceof Boolean) == false) goto L27;
        return r10.toString();
    L27:
        if ((r10 instanceof Throwable) == false) goto L46;
        Throwable r16 = (Throwable) r10;
        if (r9 == false) goto L31;
        String r17 = r16.getClass().getName();
    L32:
        StringBuilder r8 = new StringBuilder(r17);
        String r18 = zzq(zzic.class.getCanonicalName());
        StackTraceElement[] r19 = r16.getStackTrace();
        int r20 = r19.length;
    L33:
        if (r4 >= r20) goto L44;
        StackTraceElement r21 = r19[r4];
        if (r21.isNativeMethod() == true) goto L42;
        String r22 = r21.getClassName();
        if (r22 == null) goto L42;
        if (zzq(r22).equals(r18) == false) goto L42;
        r8.append(": ");
        r8.append(r21);
    L42:
        r4 = r4 + 1;
    L44:
        return r8.toString();
    L31:
        r17 = r16.toString();
        goto L32
    L46:
        if ((r10 instanceof zzgt) == true) goto L48;
        if (r9 == false) goto L52;
        return "-";
    L52:
        return r10.toString();
    L48:
        return ((zzgt) r10).zza();
    }

    @VisibleForTesting
    static String zzq(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        int r4 = r3.lastIndexOf(46);
        if (r4 != (-1)) goto L9;
        return "";
    L9:
        return r3.substring(0, r4);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    protected final boolean zza() {
        return false;
    }

    public final zzgs zzb() {
        return this.zzd;
    }

    public final zzgs zzc() {
        return this.zze;
    }

    public final zzgs zzd() {
        return this.zzf;
    }

    public final zzgs zze() {
        return this.zzg;
    }

    public final zzgs zzf() {
        return this.zzh;
    }

    public final zzgs zzh() {
        return this.zzi;
    }

    public final zzgs zzi() {
        return this.zzj;
    }

    public final zzgs zzj() {
        return this.zzk;
    }

    public final zzgs zzk() {
        return this.zzl;
    }

    protected final void zzm(int r8, boolean r9, boolean r10, String r11, Object r12, Object r13, Object r14) {
        if (r9 == false) goto L4;
    L6:
        if (r10 == false) goto L8;
        return;
    L8:
        if (r8 < 5) goto L23;
        Preconditions.checkNotNull(r11);
        zzhz r15 = this.zzu.zzi();
        if (r15 != null) goto L14;
        Log.println(6, zzn(), "Scheduler not set. Not logging error/warn");
        return;
    L14:
        if (r15.zzv() == true) goto L18;
        Log.println(6, zzn(), "Scheduler not initialized. Not logging error/warn");
        return;
    L18:
        if (r8 < 9) goto L20;
        r8 = 8;
    L20:
        r15.zzj(new zzgr(this, r8, r11, r12, r13, r14));
        return;
    L23:
        return;
    L4:
        if (Log.isLoggable(zzn(), r8) == false) goto L6;
        String r16 = zzo(false, r11, r12, r13, r14);
        Log.println(r8, zzn(), r16);
        goto L6
    }

    @EnsuresNonNull
    @VisibleForTesting
    protected final String zzn() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc != null) goto L8;
        this.zzc = this.zzu.zzc().zzb();     // Catch: Throwable -> L6
    L8:
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L6
        String r3 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    }

    final /* synthetic */ char zzr() {
        return this.zza;
    }

    final /* synthetic */ void zzs(char r3) {
        this.zza = r3;
    }

    final /* synthetic */ long zzt() {
        return this.zzb;
    }

    final /* synthetic */ void zzu(long r3) {
        this.zzb = 133005;
    }
}
