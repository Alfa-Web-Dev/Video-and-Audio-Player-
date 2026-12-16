package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzmb extends zzg {

    @VisibleForTesting
    protected zzlu zza;
    private volatile zzlu zzb;
    private volatile zzlu zzc;
    private final Map zzd;

    @GuardedBy("activityLock")
    private com.google.android.gms.internal.measurement.zzdf zze;

    @GuardedBy("activityLock")
    private volatile boolean zzf;
    private volatile zzlu zzg;
    private zzlu zzh;

    @GuardedBy("activityLock")
    private boolean zzi;
    private final Object zzj;

    public zzmb(zzic r3) {
        super(r3);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    @WorkerThread
    private final void zzA(zzlu r5, boolean r6, long r7) {
        zzic r3 = this.zzu;
        r3.zzw().zzc(r3.zzaZ().elapsedRealtime());
        if (r5 != null) goto L5;
    L7:
        boolean r4 = false;
    L9:
        if (r3.zzh().zzb.zzd(r4, r6, r7) == false) goto L13;
        if (r5 == null) goto L14;
        r5.zzd = false;
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r5.zzd == false) goto L7;
        r4 = true;
        goto L9
    }

    @MainThread
    private final zzlu zzB(@NonNull com.google.android.gms.internal.measurement.zzdf r7) {
        Preconditions.checkNotNull(r7);
        Integer r3 = Integer.valueOf(r7.zza);
        Map r4 = this.zzd;
        zzlu r5 = (zzlu) r4.get(r3);
        if (r5 != null) goto L6;
        zzlu r6 = new zzlu(null, zzi(r7.zzb, "Activity"), this.zzu.zzk().zzd());
        r4.put(r3, r6);
        r5 = r6;
    L6:
        if (this.zzg != null) goto L8;
        return r5;
    L8:
        return this.zzg;
    }

    @MainThread
    private final void zzy(String r13, zzlu r14, boolean r15) {
        if (this.zzb != null) goto L5;
        zzlu r3 = this.zzc;
    L7:
        if (r14.zzb != null) goto L13;
        if (r13 == null) goto L11;
        String r4 = zzi(r13, "Activity");
    L10:
        String r6 = r4;
        zzlu r5 = new zzlu(r14.zza, r6, r14.zzc, r14.zze, r14.zzf);
    L14:
        this.zzc = this.zzb;
        this.zzb = r5;
        zzic r7 = this.zzu;
        long r8 = r7.zzaZ().elapsedRealtime();
        r7.zzaW().zzj(new zzlw(this, r5, r3, r8, r15));
        return;
    L11:
        r4 = null;
        goto L10
    L13:
        r5 = r14;
        goto L14
    L5:
        r3 = this.zzb;
        goto L7
    }

    @WorkerThread
    private final void zzz(zzlu r15, zzlu r16, long r17, boolean r19, Bundle r20) {
        zzg();
        boolean r5 = false;
        if (r16 != null) goto L5;
    L10:
        boolean r7 = true;
    L12:
        if (r19 == true) goto L14;
    L16:
        if (r7 == false) goto L50;
        if (r20 == null) goto L20;
        Bundle r8 = new Bundle(r20);
    L19:
        Bundle r13 = r8;
        zzpp.zzav(r15, r13, true);
        if (r16 == null) goto L31;
        String r4 = r16.zza;
        if (r4 == null) goto L26;
        r13.putString("_pn", r4);
    L26:
        String r6 = r16.zzb;
        if (r6 == null) goto L29;
        r13.putString("_pc", r6);
    L29:
        r13.putLong("_pi", r16.zzc);
    L31:
        if (r5 == false) goto L35;
        zzoa r3 = this.zzu.zzh().zzb;
        long r9 = r17 - r3.zzb;
        r3.zzb = r17;
        if (r9 <= 0) goto L35;
        this.zzu.zzk().zzak(r13, r9);
    L35:
        zzic r10 = this.zzu;
        if (r10.zzc().zzv() == true) goto L38;
        r13.putLong("_mst", 1);
    L38:
        boolean r11 = r15.zze;
        if (true == r11) goto L41;
        String r12 = "auto";
    L42:
        long r14 = r10.zzaZ().currentTimeMillis();
        if (r11 == false) goto L48;
        long r18 = r15.zzf;
        if (r18 == 0) goto L48;
        long r110 = r18;
    L49:
        this.zzu.zzj().zzG(r12, "_vs", r110, r13);
    L48:
        r110 = r14;
        goto L49
    L41:
        r12 = MBridgeConstans.DYNAMIC_VIEW_WX_APP;
        goto L42
    L20:
        r8 = new Bundle();
    L50:
        if (r5 == false) goto L52;
        zzA(this.zza, true, r17);
    L52:
        this.zza = r15;
        if (r15.zze == false) goto L55;
        this.zzh = r15;
    L55:
        this.zzu.zzt().zzG(r15);
        return;
    L14:
        if (this.zza == null) goto L16;
        r5 = true;
        goto L16
    L5:
        if (r16.zzc != r15.zzc) goto L10;
        if (Objects.equals(r16.zzb, r15.zzb) == false) goto L10;
        if (Objects.equals(r16.zza, r15.zza) == false) goto L10;
        r7 = false;
        goto L12
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zze() {
        return false;
    }

    @WorkerThread
    public final zzlu zzh(boolean r3) {
        zzb();
        zzg();
        if (r3 == false) goto L5;
        zzlu r4 = this.zza;
        if (r4 == null) goto L10;
        return r4;
    L10:
        return this.zzh;
    L5:
        return this.zza;
    }

    @VisibleForTesting
    final String zzi(String r5, String r6) {
        if (r5 != null) goto L5;
        return "Activity";
    L5:
        String[] r7 = r5.split("\\.");
        int r8 = r7.length;
        if (r8 <= 0) goto L8;
        String r9 = r7[r8 - 1];
    L9:
        zzic r10 = this.zzu;
        if (r9.length() > r10.zzc().zze(null, false)) goto L12;
        return r9;
    L12:
        return r9.substring(0, r10.zzc().zze(null, false));
    L8:
        r9 = "";
        goto L9
    }

    public final void zzj(Bundle r13, long r14) {
        Object r3 = this.zzj;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zzi == true) goto L11;
        this.zzu.zzaV().zzh().zza("Cannot log screen view event when the app is in the background.");     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L11:
        String r4 = r13.getString("screen_name");     // Catch: Throwable -> L9
        if (r4 != null) goto L14;
    L20:
        String r5 = r13.getString("screen_class");     // Catch: Throwable -> L9
        if (r5 != null) goto L23;
    L29:
        if (r5 != null) goto L34;
        com.google.android.gms.internal.measurement.zzdf r6 = this.zze;     // Catch: Throwable -> L9
        if (r6 == null) goto L33;
        r5 = zzi(r6.zzb, "Activity");     // Catch: Throwable -> L9
        goto L34
    L33:
        r5 = "Activity";
    L34:
        zzlu r7 = this.zzb;     // Catch: Throwable -> L9
        if (this.zzf == false) goto L43;
        if (r7 == null) goto L43;
        this.zzf = false;     // Catch: Throwable -> L9
        boolean r8 = Objects.equals(r7.zzb, r5);     // Catch: Throwable -> L9
        boolean r9 = Objects.equals(r7.zza, r4);     // Catch: Throwable -> L9
        if (r8 == false) goto L43;
        if (r9 == false) goto L43;
        this.zzu.zzaV().zzh().zza("Ignoring call to log screen view event with duplicate parameters.");     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L43:
        monitor-exit(r3);     // Catch: Throwable -> L9
        zzic r10 = this.zzu;
        zzgs r11 = r10.zzaV().zzk();
        if (r4 != null) goto L47;
        String r12 = "null";
    L48:
        if (r5 != null) goto L50;
        String r15 = "null";
    L51:
        r11.zzc("Logging screen view with name, class", r12, r15);
        if (this.zzb != null) goto L54;
        zzlu r16 = this.zzc;
    L55:
        zzlu r17 = new zzlu(r4, r5, r10.zzk().zzd(), true, r14);
        this.zzb = r17;
        this.zzc = r16;
        this.zzg = r17;
        long r18 = r10.zzaZ().elapsedRealtime();
        r10.zzaW().zzj(new zzlv(this, r13, r17, r16, r18));
        return;
    L54:
        r16 = this.zzb;
        goto L55
    L50:
        r15 = r5;
        goto L51
    L47:
        r12 = r4;
        goto L48
    L23:
        if (r5.length() > 0) goto L25;
    L26:
        this.zzu.zzaV().zzh().zzb("Invalid screen class length for screen view. Length", Integer.valueOf(r5.length()));     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L25:
        if (r5.length() <= this.zzu.zzc().zze(null, false)) goto L29;
    L14:
        if (r4.length() > 0) goto L16;
    L17:
        this.zzu.zzaV().zzh().zzb("Invalid screen name length for screen view. Length", Integer.valueOf(r4.length()));     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L16:
        if (r4.length() <= this.zzu.zzc().zze(null, false)) goto L20;
        goto L17
    }

    @Deprecated
    public final void zzk(@NonNull com.google.android.gms.internal.measurement.zzdf r8, @Size(max = 36, min = 1) String r9, @Size(max = 36, min = 1) String r10) {
        zzic r3 = this.zzu;
        if (r3.zzc().zzv() == true) goto L6;
        r3.zzaV().zzh().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
        return;
    L6:
        zzlu r4 = this.zzb;
        if (r4 != null) goto L10;
        r3.zzaV().zzh().zza("setCurrentScreen cannot be called while no activity active");
        return;
    L10:
        Map r5 = this.zzd;
        Integer r6 = Integer.valueOf(r8.zza);
        if (r5.get(r6) != null) goto L14;
        r3.zzaV().zzh().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
        return;
    L14:
        if (r10 != null) goto L16;
        r10 = zzi(r8.zzb, "Activity");
    L16:
        String r7 = r4.zzb;
        String r11 = r4.zza;
        boolean r12 = Objects.equals(r7, r10);
        boolean r13 = Objects.equals(r11, r9);
        if (r12 == false) goto L23;
        if (r13 == false) goto L23;
        r3.zzaV().zzh().zza("setCurrentScreen cannot be called with the same class and name");
        return;
    L23:
        if (r9 != null) goto L25;
    L31:
        if (r10 != null) goto L33;
    L39:
        zzgs r14 = r3.zzaV().zzk();
        if (r9 != null) goto L42;
        String r15 = "null";
    L43:
        r14.zzc("Setting current screen to name, class", r15, r10);
        zzlu r16 = new zzlu(r9, r10, r3.zzk().zzd());
        r5.put(r6, r16);
        zzy(r8.zzb, r16, true);
        return;
    L42:
        r15 = r9;
        goto L43
    L33:
        if (r10.length() > 0) goto L35;
    L37:
        r3.zzaV().zzh().zzb("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(r10.length()));
        return;
    L35:
        if (r10.length() > r3.zzc().zze(null, false)) goto L37;
    L25:
        if (r9.length() > 0) goto L27;
    L29:
        r3.zzaV().zzh().zzb("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(r9.length()));
        return;
    L27:
        if (r9.length() > r3.zzc().zze(null, false)) goto L29;
        goto L29
    }

    public final zzlu zzl() {
        return this.zzb;
    }

    @MainThread
    public final void zzm(com.google.android.gms.internal.measurement.zzdf r6, Bundle r7) {
        if (this.zzu.zzc().zzv() == false) goto L12;
        if (r7 == null) goto L10;
        Bundle r8 = r7.getBundle("com.google.app_measurement.screen_service");
        if (r8 == null) goto L11;
        zzlu r3 = new zzlu(r8.getString("name"), r8.getString("referrer_name"), r8.getLong("id"));
        this.zzd.put(Integer.valueOf(r6.zza), r3);
        return;
    L11:
        return;
    L10:
        return;
    }

    @MainThread
    public final void zzn(com.google.android.gms.internal.measurement.zzdf r5) {
        Object r3 = this.zzj;
        monitor-enter(r3);
        this.zzi = true;     // Catch: Throwable -> L14
        if (Objects.equals(r5, this.zze) == true) goto L19;
        monitor-enter(r3);     // Catch: Throwable -> L14
        this.zze = r5;     // Catch: Throwable -> L16
        this.zzf = false;     // Catch: Throwable -> L16
        monitor-exit(r3);     // Catch: Throwable -> L16
        zzic r4 = this.zzu;     // Catch: Throwable -> L14
        if (r4.zzc().zzv() == false) goto L19;
        this.zzg = null;     // Catch: Throwable -> L14
        r4.zzaW().zzj(new zzma(this));     // Catch: Throwable -> L14
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L19:
        monitor-exit(r3);     // Catch: Throwable -> L14
        zzic r6 = this.zzu;
        if (r6.zzc().zzv() == true) goto L24;
        this.zzb = this.zzg;
        r6.zzaW().zzj(new zzlx(this));
        return;
    L24:
        zzlu r7 = zzB(r5);
        zzy(r5.zzb, r7, false);
        zzd r8 = this.zzu.zzw();
        zzic r9 = r8.zzu;
        long r10 = r9.zzaZ().elapsedRealtime();
        r9.zzaW().zzj(new zzc(r8, r10));
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @MainThread
    public final void zzp(com.google.android.gms.internal.measurement.zzdf r6) {
        Object r3 = this.zzj;
        monitor-enter(r3);
        this.zzi = false;     // Catch: Throwable -> L13
        this.zzf = true;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        zzic r4 = this.zzu;
        long r5 = r4.zzaZ().elapsedRealtime();
        if (r4.zzc().zzv() == true) goto L11;
        this.zzb = null;
        r4.zzaW().zzj(new zzly(this, r5));
        return;
    L11:
        zzlu r7 = zzB(r6);
        this.zzc = this.zzb;
        this.zzb = null;
        r4.zzaW().zzj(new zzlz(this, r7, r5));
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @MainThread
    public final void zzq(com.google.android.gms.internal.measurement.zzdf r5, Bundle r6) {
        if (this.zzu.zzc().zzv() == false) goto L12;
        if (r6 == null) goto L10;
        zzlu r7 = (zzlu) this.zzd.get(Integer.valueOf(r5.zza));
        if (r7 == null) goto L11;
        Bundle r3 = new Bundle();
        r3.putLong("id", r7.zzc);
        r3.putString("name", r7.zza);
        r3.putString("referrer_name", r7.zzb);
        r6.putBundle("com.google.app_measurement.screen_service", r3);
        return;
    L11:
        return;
    L10:
        return;
    }

    @MainThread
    public final void zzs(com.google.android.gms.internal.measurement.zzdf r3) {
        Object r4 = this.zzj;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (Objects.equals(this.zze, r3) == false) goto L9;
        this.zze = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        if (this.zzu.zzc().zzv() == true) goto L13;
        return;
    L13:
        this.zzd.remove(Integer.valueOf(r3.zza));
    }

    final /* synthetic */ void zzt(Bundle r9, zzlu r10, zzlu r11, long r12) {
        r9.remove("screen_name");
        r9.remove("screen_class");
        zzz(r10, r11, r12, true, this.zzu.zzk().zzF(null, "screen_view", r9, null, false));
    }

    final /* synthetic */ void zzu(zzlu r8, zzlu r9, long r10, boolean r12, Bundle r13) {
        zzz(r8, r9, r10, r12, null);
    }

    final /* synthetic */ void zzv(zzlu r3, boolean r4, long r5) {
        zzA(r3, false, r5);
    }

    final /* synthetic */ zzlu zzw() {
        return this.zzh;
    }

    final /* synthetic */ void zzx(zzlu r3) {
        this.zzh = null;
    }
}
