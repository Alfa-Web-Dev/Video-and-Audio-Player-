package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class IdManager implements InstallIdProvider {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f42149g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f42150h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InstallerPackageNameProvider f42151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f42152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseInstallationsApi f42154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DataCollectionArbiter f42155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InstallIdProvider.InstallIds f42156f;

    static {
        f42149g = Pattern.compile("[^\\p{Alnum}]");
        f42150h = Pattern.quote("/");
    }

    public IdManager(Context r3, String r4, FirebaseInstallationsApi r5, DataCollectionArbiter r6) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.f42152b = r3;
        this.f42153c = r4;
        this.f42154d = r5;
        this.f42155e = r6;
        this.f42151a = new InstallerPackageNameProvider();
        return;
    L8:
        throw new IllegalArgumentException("appIdentifier must not be null");
    L10:
        throw new IllegalArgumentException("appContext must not be null");
    }

    private synchronized String b(String r5, SharedPreferences r6) {
        monitor-enter(this);
        String r3 = e(UUID.randomUUID().toString());     // Catch: Throwable -> L6
        Logger.f().i("Created new Crashlytics installation ID: " + r3 + " for FID: " + r5);     // Catch: Throwable -> L6
        r6.edit().putString("crashlytics.installation.id", r3).putString("firebase.installation.id", r5).apply();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private static String e(String r3) {
        return f42149g.matcher(r3).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.startsWith("SYN_") == false) goto L9;
        return true;
    L9:
        return false;
    }

    private String l(SharedPreferences r3) {
        return r3.getString("crashlytics.installation.id", null);
    }

    private String m(String r3) {
        return r3.replaceAll(f42150h, "");
    }

    private boolean n() {
        InstallIdProvider.InstallIds r3 = this.f42156f;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.e() == null) goto L7;
        return false;
    L7:
        if (this.f42155e.d() == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    public synchronized InstallIdProvider.InstallIds a() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (n() == true) goto L10;
        InstallIdProvider.InstallIds r3 = this.f42156f;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L10:
        Logger.f().i("Determining Crashlytics installation ID...");     // Catch: Throwable -> L8
        SharedPreferences r4 = CommonUtils.q(this.f42152b);     // Catch: Throwable -> L8
        String r5 = r4.getString("firebase.installation.id", null);     // Catch: Throwable -> L8
        Logger.f().i("Cached Firebase Installation ID: " + r5);     // Catch: Throwable -> L8
        if (this.f42155e.d() == false) goto L24;
        FirebaseInstallationId r6 = d(false);     // Catch: Throwable -> L8
        Logger.f().i("Fetched Firebase Installation ID: " + r6.b());     // Catch: Throwable -> L8
        if (r6.b() != null) goto L20;
        if (r5 != null) goto L17;
        String r7 = c();     // Catch: Throwable -> L8
    L18:
        r6 = new FirebaseInstallationId(r7, null);     // Catch: Throwable -> L8
        goto L20
    L17:
        r7 = r5;
    L20:
        if (Objects.equals(r6.b(), r5) == false) goto L22;
        this.f42156f = InstallIdProvider.InstallIds.a(l(r4), r6);     // Catch: Throwable -> L8
    L27:
        Logger.f().i("Install IDs: " + this.f42156f);     // Catch: Throwable -> L8
        InstallIdProvider.InstallIds r8 = this.f42156f;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r8;
    L22:
        this.f42156f = InstallIdProvider.InstallIds.a(b(r6.b(), r4), r6);     // Catch: Throwable -> L8
        goto L27
    L24:
        if (k(r5) == false) goto L26;
        this.f42156f = InstallIdProvider.InstallIds.b(l(r4));     // Catch: Throwable -> L8
        goto L27
    L26:
        this.f42156f = InstallIdProvider.InstallIds.b(b(c(), r4));     // Catch: Throwable -> L8
        goto L27
    }

    public FirebaseInstallationId d(boolean r6) {
        CrashlyticsWorkers.e();
        String r3 = null;
        if (r6 == true) goto L15;
    L8:
        String r7 = null;
    L17:
        r3 = (String) Tasks.await(this.f42154d.getId(), 10000, TimeUnit.MILLISECONDS);     // Catch: Exception -> L11
    L14:
        return new FirebaseInstallationId(r3, r7);
    L11:
        e = move-exception;
        Logger.f().l("Error getting Firebase installation id.", e);
        goto L14
    L15:
        r7 = ((InstallationTokenResult) Tasks.await(this.f42154d.a(false), 10000, TimeUnit.MILLISECONDS)).b();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        Logger.f().l("Error getting Firebase authentication token.", e);
        goto L8
    }

    public String f() {
        return this.f42153c;
    }

    public String g() {
        return this.f42151a.a(this.f42152b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", new Object[]{m(Build.MANUFACTURER), m(Build.MODEL)});
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
