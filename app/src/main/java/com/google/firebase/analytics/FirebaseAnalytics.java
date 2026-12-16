package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallations;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f41746b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzfb f41747a;

    public static final enum ConsentStatus extends Enum<ConsentStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ConsentStatus f41748a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ConsentStatus f41749b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ ConsentStatus[] f41750c = null;

        static {
            ConsentStatus r3 = new ConsentStatus("GRANTED", 0);
            f41748a = r3;
            ConsentStatus r4 = new ConsentStatus("DENIED", 1);
            f41749b = r4;
            f41750c = new ConsentStatus[]{r3, r4};
        }

        private ConsentStatus(String r3, int r4) {
            super(r3, r4);
        }

        @NonNull
        public static ConsentStatus valueOf(@NonNull String r3) {
            return (ConsentStatus) Enum.valueOf(ConsentStatus.class, r3);
        }

        @NonNull
        public static ConsentStatus[] values() {
            return (ConsentStatus[]) f41750c.clone();
        }
    }

    public static final enum ConsentType extends Enum<ConsentType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ConsentType f41751a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ConsentType f41752b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ConsentType f41753c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ConsentType f41754d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ ConsentType[] f41755e = null;

        static {
            ConsentType r3 = new ConsentType("AD_STORAGE", 0);
            f41751a = r3;
            ConsentType r4 = new ConsentType("ANALYTICS_STORAGE", 1);
            f41752b = r4;
            ConsentType r5 = new ConsentType("AD_USER_DATA", 2);
            f41753c = r5;
            ConsentType r6 = new ConsentType("AD_PERSONALIZATION", 3);
            f41754d = r6;
            f41755e = new ConsentType[]{r3, r4, r5, r6};
        }

        private ConsentType(String r3, int r4) {
            super(r3, r4);
        }

        @NonNull
        public static ConsentType valueOf(@NonNull String r3) {
            return (ConsentType) Enum.valueOf(ConsentType.class, r3);
        }

        @NonNull
        public static ConsentType[] values() {
            return (ConsentType[]) f41755e.clone();
        }
    }

    public static class Event {
    }

    public static class Param {
    }

    public static class UserProperty {
    }

    public FirebaseAnalytics(zzfb r3) {
        Preconditions.checkNotNull(r3);
        this.f41747a = r3;
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context r3) {
        if (f41746b != null) goto L16;
        monitor-enter(FirebaseAnalytics.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f41746b != null) goto L11;
        f41746b = new FirebaseAnalytics(zzfb.zza(r3, null));     // Catch: Throwable -> L9
    L11:
        monitor-exit(FirebaseAnalytics.class);     // Catch: Throwable -> L9
    L16:
        return f41746b;
    }

    @Nullable
    @Keep
    public static zzlk getScionFrontendApiImplementation(Context r3, @Nullable Bundle r4) {
        zzfb r5 = zzfb.zza(r3, r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return new zzd(r5);
    }

    public void a(String r3, Bundle r4) {
        this.f41747a.zzh(r3, r4);
    }

    public void b(boolean r3) {
        this.f41747a.zzq(Boolean.valueOf(r3));
    }

    public void c(String r4, String r5) {
        this.f41747a.zzk(null, r4, r5, false);
    }

    final /* synthetic */ zzfb d() {
        return this.f41747a;
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        return (String) Tasks.await(FirebaseInstallations.p().getId(), 30000, TimeUnit.MILLISECONDS);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    L6:
        e = move-exception;
        throw new IllegalStateException(e.getCause());
    L11:
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    @Keep
    @MainThread
    @Deprecated
    public void setCurrentScreen(@NonNull Activity r3, @Nullable @Size(max = 36, min = 1) String r4, @Nullable @Size(max = 36, min = 1) String r5) {
        this.f41747a.zzp(zzdf.zza(r3), r4, r5);
    }
}
