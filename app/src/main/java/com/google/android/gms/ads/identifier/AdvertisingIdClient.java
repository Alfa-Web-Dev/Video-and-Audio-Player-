package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@ParametersAreNonnullByDefault
public class AdvertisingIdClient {

    @Nullable
    @GuardedBy
    BlockingServiceConnection zza;

    @Nullable
    @GuardedBy
    zzf zzb;

    @GuardedBy
    boolean zzc;
    final Object zzd;

    @Nullable
    @GuardedBy
    zzb zze;
    final long zzf;

    @GuardedBy
    private final Context zzg;

    @KeepForSdkWithMembers
    public static final class Info {

        @Nullable
        private final String zza;
        private final boolean zzb;

        @Deprecated
        public Info(@Nullable String r3, boolean r4) {
            this.zza = r3;
            this.zzb = r4;
        }

        @Nullable
        public String getId() {
            return this.zza;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.zzb;
        }

        @NonNull
        public String toString() {
            String r3 = this.zza;
            boolean r4 = this.zzb;
            StringBuilder r5 = new StringBuilder(String.valueOf(r3).length() + 7);
            r5.append("{");
            r5.append(r3);
            r5.append("}");
            r5.append(r4);
            return r5.toString();
        }
    }

    @KeepForSdk
    public AdvertisingIdClient(@NonNull Context r7) {
        this(r7, 30000, false, false);
    }

    @NonNull
    @KeepForSdk
    public static Info getAdvertisingIdInfo(@NonNull Context r9) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        AdvertisingIdClient r3 = new AdvertisingIdClient(r9, -1, true, false);
        long r4 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L6
        r3.zzb(false);     // Catch: Throwable -> L6
        Info r10 = r3.zzd(-1);     // Catch: Throwable -> L6
        r3.zzc(r10, true, 0.0f, SystemClock.elapsedRealtime() - r4, "", null);     // Catch: Throwable -> L6
        r3.zza();
        return r10;
    L6:
        th = move-exception;
        r3.zzc(null, true, 0.0f, -1, "", th);     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r3.zza();
        throw th;
    }

    @KeepForSdk
    public static boolean getIsAdIdFakeForDebugLogging(@NonNull Context r7) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        AdvertisingIdClient r3 = new AdvertisingIdClient(r7, -1, false, false);
        r3.zzb(false);     // Catch: Throwable -> L37
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");     // Catch: Throwable -> L37
        monitor-enter(r3);     // Catch: Throwable -> L37
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L6:
        if (r3.zzc == true) goto L31;
        Object r4 = r3.zzd;     // Catch: Throwable -> L20
        monitor-enter(r4);     // Catch: Throwable -> L20
        zzb r5 = r3.zze;     // Catch: Throwable -> L25
        if (r5 == null) goto L28;
        if (r5.zzb == false) goto L28;
        monitor-exit(r4);     // Catch: Throwable -> L25
        r3.zzb(false);     // Catch: Throwable -> L20 Exception -> L22
    L16:
        if (r3.zzc == true) goto L31;
        throw new IOException("AdvertisingIdClient cannot reconnect.");     // Catch: Throwable -> L20
    L22:
        e = move-exception;
        throw new IOException("AdvertisingIdClient cannot reconnect.", e);     // Catch: Throwable -> L20
    L28:
        throw new IOException("AdvertisingIdClient is not connected.");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L31:
        Preconditions.checkNotNull(r3.zza);     // Catch: Throwable -> L20
        Preconditions.checkNotNull(r3.zzb);     // Catch: Throwable -> L20
        boolean r8 = r3.zzb.zzd();     // Catch: Throwable -> L20 RemoteException -> L39
        monitor-exit(r3);     // Catch: Throwable -> L20
        r3.zze();     // Catch: Throwable -> L37
        r3.zza();
        return r8;
    L39:
        e = move-exception;
        Log.i("AdvertisingIdClient", "GMS remote exception ", e);     // Catch: Throwable -> L20
        throw new IOException("Remote exception");     // Catch: Throwable -> L20
    L37:
        th = move-exception;
        r3.zza();
        throw th;
    }

    @ShowFirstParty
    @KeepForSdk
    public static void setShouldSkipGmsCoreVersionCheck(boolean r3) {
    }

    private final Info zzd(int r4) throws IOException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L31;
        Object r5 = this.zzd;     // Catch: Throwable -> L20
        monitor-enter(r5);     // Catch: Throwable -> L20
        zzb r3 = this.zze;     // Catch: Throwable -> L25
        if (r3 == null) goto L28;
        if (r3.zzb == false) goto L28;
        monitor-exit(r5);     // Catch: Throwable -> L25
        zzb(false);     // Catch: Throwable -> L20 Exception -> L22
    L16:
        if (this.zzc == true) goto L31;
        throw new IOException("AdvertisingIdClient cannot reconnect.");     // Catch: Throwable -> L20
    L22:
        e = move-exception;
        throw new IOException("AdvertisingIdClient cannot reconnect.", e);     // Catch: Throwable -> L20
    L28:
        throw new IOException("AdvertisingIdClient is not connected.");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L31:
        Preconditions.checkNotNull(this.zza);     // Catch: Throwable -> L20
        Preconditions.checkNotNull(this.zzb);     // Catch: Throwable -> L20
        Info r6 = new Info(this.zzb.zzc(), this.zzb.zze(true));     // Catch: Throwable -> L20 RemoteException -> L36
        monitor-exit(this);     // Catch: Throwable -> L20
        zze();
        return r6;
    L36:
        e = move-exception;
        Log.i("AdvertisingIdClient", "GMS remote exception ", e);     // Catch: Throwable -> L20
        throw new IOException("Remote exception");     // Catch: Throwable -> L20
    }

    private final void zze() {
        Object r3 = this.zzd;
        monitor-enter(r3);
        zzb r4 = this.zze;     // Catch: Throwable -> L9
        if (r4 == null) goto L11;
        r4.zza.countDown();     // Catch: Throwable -> L9
        this.zze.join();     // Catch: Throwable -> L9 InterruptedException -> L18
    L11:
        long r5 = this.zzf;     // Catch: Throwable -> L9
        if (r5 <= 0) goto L14;
        this.zze = new zzb(this, r5);     // Catch: Throwable -> L9
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected final void finalize() throws Throwable {
        zza();
        super.finalize();
    }

    @NonNull
    @KeepForSdk
    public Info getInfo() throws IOException {
        return zzd(-1);
    }

    @KeepForSdk
    public void start() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        zzb(true);
    }

    public final void zza() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
            monitor-enter(r3)
            android.content.Context r0 = r3.zzg     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L33
            com.google.android.gms.common.BlockingServiceConnection r0 = r3.zza     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto Lf
            goto L33
        Lf:
            boolean r0 = r3.zzc     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L27
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()     // Catch: java.lang.Throwable -> L1f
            android.content.Context r1 = r3.zzg     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.common.BlockingServiceConnection r2 = r3.zza     // Catch: java.lang.Throwable -> L1f
            r0.unbindService(r1, r2)     // Catch: java.lang.Throwable -> L1f
            goto L27
        L1f:
            r0 = move-exception
            java.lang.String r1 = "AdvertisingIdClient"
            java.lang.String r2 = "AdvertisingIdClient unbindService failed."
            android.util.Log.i(r1, r2, r0)     // Catch: java.lang.Throwable -> L31
        L27:
            r0 = 0
            r3.zzc = r0     // Catch: java.lang.Throwable -> L31
            r0 = 0
            r3.zzb = r0     // Catch: java.lang.Throwable -> L31
            r3.zza = r0     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            return
        L31:
            r0 = move-exception
            goto L35
        L33:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            return
        L35:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zza():void");
    }

    @VisibleForTesting
    protected final void zzb(boolean r6) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L9;
        zza();     // Catch: Throwable -> L7
    L9:
        Context r3 = this.zzg;     // Catch: Throwable -> L7
        r3.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Throwable -> L7 PackageManager.NameNotFoundException -> L38
        int r4 = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(r3, 12451000);     // Catch: Throwable -> L7
        if (r4 != 0) goto L14;
    L18:
        BlockingServiceConnection r5 = new BlockingServiceConnection();     // Catch: Throwable -> L7
        Intent r7 = new Intent("com.google.android.gms.ads.identifier.service.START");     // Catch: Throwable -> L7
        r7.setPackage("com.google.android.gms");     // Catch: Throwable -> L7
        if (ConnectionTracker.getInstance().bindService(r3, r7, r5, 1) == false) goto L34;
        this.zza = r5;     // Catch: Throwable -> L7
        this.zzb = zze.zza(r5.getServiceWithTimeout(10000, TimeUnit.MILLISECONDS));     // Catch: Throwable -> L7
        this.zzc = true;     // Catch: Throwable -> L7
        if (r6 == false) goto L26;
        zze();     // Catch: Throwable -> L7
    L26:
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L28:
        th = move-exception;
        throw new IOException(th);     // Catch: Throwable -> L7
    L32:
        throw new IOException("Interrupted exception");     // Catch: Throwable -> L7
    L34:
        throw new IOException("Connection failure");     // Catch: Throwable -> L7
    L35:
        th = move-exception;
        throw new IOException(th);     // Catch: Throwable -> L7
    L14:
        if (r4 == 2) goto L18;
        throw new IOException("Google Play services not available");     // Catch: Throwable -> L7
    L39:
        throw new GooglePlayServicesNotAvailableException(9);     // Catch: Throwable -> L7
    }

    @VisibleForTesting
    final boolean zzc(@Nullable Info r3, boolean r4, float r5, long r6, String r8, @Nullable Throwable r9) {
        if (Math.random() > 0.0d) goto L16;
        HashMap r7 = new HashMap();
        String r10 = "1";
        r7.put("app_context", "1");
        if (r3 != null) goto L7;
    L12:
        if (r9 == null) goto L14;
        r7.put("error", r9.getClass().getName());
    L14:
        r7.put(ViewHierarchyConstants.TAG_KEY, "AdvertisingIdClient");
        r7.put("time_spent", Long.toString(r6));
        new zza(this, r7).start();
        return true;
    L7:
        if (true == r3.isLimitAdTrackingEnabled()) goto L9;
        r10 = "0";
    L9:
        r7.put("limit_ad_tracking", r10);
        String r11 = r3.getId();
        if (r11 == null) goto L12;
        r7.put("ad_id_size", Integer.toString(r11.length()));
        goto L12
    L16:
        return false;
    }

    @VisibleForTesting
    public AdvertisingIdClient(@NonNull Context r3, long r4, boolean r5, boolean r6) {
        this.zzd = new Object();
        Preconditions.checkNotNull(r3);
        if (r5 == false) goto L7;
        Context r7 = r3.getApplicationContext();
        if (r7 == null) goto L7;
        r3 = r7;
    L7:
        this.zzg = r3;
        this.zzc = false;
        this.zzf = r4;
    }
}
