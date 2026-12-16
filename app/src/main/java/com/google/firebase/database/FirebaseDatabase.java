package com.google.firebase.database;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.RepoManager;
import com.google.firebase.database.core.utilities.ParsedUrl;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.emulators.EmulatedServiceSettings;
import com.tiktok.util.UrlConst;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseApp f42854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RepoInfo f42855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DatabaseConfig f42856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EmulatedServiceSettings f42857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Repo f42858e;

    /* JADX INFO: renamed from: com.google.firebase.database.FirebaseDatabase$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FirebaseDatabase f42859a;

        @Override // java.lang.Runnable
        public void run() {
            FirebaseDatabase.a(this.f42859a).b0();
        }
    }

    FirebaseDatabase(FirebaseApp r3, RepoInfo r4, DatabaseConfig r5) {
        this.f42854a = r3;
        this.f42855b = r4;
        this.f42856c = r5;
    }

    static /* synthetic */ Repo a(FirebaseDatabase r3) {
        return r3.f42858e;
    }

    private synchronized void b() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.f42858e != null) goto L9;
        this.f42855b.a(this.f42857d);     // Catch: Throwable -> L7
        this.f42858e = RepoManager.c(this.f42856c, this.f42855b, this);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public static FirebaseDatabase c() {
        FirebaseApp r3 = FirebaseApp.l();
        if (r3 == null) goto L7;
        return d(r3);
    L7:
        throw new DatabaseException("You must call FirebaseApp.initialize() first.");
    }

    public static FirebaseDatabase d(FirebaseApp r3) {
        String r4 = r3.n().d();
        if (r4 != null) goto L10;
        if (r3.n().f() == null) goto L8;
        r4 = UrlConst.HTTPS + r3.n().f() + "-default-rtdb.firebaseio.com";
        goto L10
    L8:
        throw new DatabaseException("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
    L10:
        return e(r3, r4);
    }

    public static synchronized FirebaseDatabase e(FirebaseApp r4, String r5) {
        monitor-enter(FirebaseDatabase.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L16;
        Preconditions.checkNotNull(r4, "Provided FirebaseApp must not be null.");     // Catch: Throwable -> L11
        FirebaseDatabaseComponent r6 = (FirebaseDatabaseComponent) r4.j(FirebaseDatabaseComponent.class);     // Catch: Throwable -> L11
        Preconditions.checkNotNull(r6, "Firebase Database component is not present.");     // Catch: Throwable -> L11
        ParsedUrl r3 = Utilities.h(r5);     // Catch: Throwable -> L11
        if (r3.f43502b.isEmpty() == false) goto L14;
        FirebaseDatabase r7 = r6.a(r3.f43501a);     // Catch: Throwable -> L11
        monitor-exit(FirebaseDatabase.class);
        return r7;
    L14:
        throw new DatabaseException("Specified Database URL '" + r5 + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + r3.f43502b.toString());     // Catch: Throwable -> L11
    L16:
        throw new DatabaseException("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");     // Catch: Throwable -> L11
    }

    public static String h() {
        return "22.0.1";
    }

    public DatabaseReference f() {
        b();
        return new DatabaseReference(this.f42858e, Path.p());
    }

    public DatabaseReference g(String r3) {
        b();
        if (r3 == null) goto L7;
        Validation.f(r3);
        Path r4 = new Path(r3);
        return new DatabaseReference(this.f42858e, r4);
    L7:
        throw new NullPointerException("Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()");
    }
}
