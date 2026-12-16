package com.google.firebase.crashlytics.internal.metadata;

import ads_mobile_sdk.dh4;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class UserMetadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MetaDataStore f42259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CrashlyticsWorkers f42260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SerializeableKeysMap f42262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SerializeableKeysMap f42263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RolloutAssignmentList f42264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicMarkableReference f42265g;

    private class SerializeableKeysMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference f42266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference f42267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f42268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ UserMetadata f42269d;

        public SerializeableKeysMap(UserMetadata r3, boolean r4) {
            this.f42269d = r3;
            this.f42267b = new AtomicReference(null);
            this.f42268c = r4;
            if (r4 == false) goto L5;
            int r5 = 8192;
        L6:
            this.f42266a = new AtomicMarkableReference(new KeysMap(64, r5), false);
            return;
        L5:
            r5 = 1024;
            goto L6
        }

        public static /* synthetic */ void a(SerializeableKeysMap r3) {
            r3.f42267b.set(null);
            r3.d();
        }

        private void c() {
            Runnable r3 = new c(this);
            if (dh4.a(this.f42267b, null, r3) == false) goto L6;
            UserMetadata.c(this.f42269d).f42198b.d(r3);
            return;
        }

        private void d() {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.f42266a.isMarked() == false) goto L8;
            Map r3 = ((KeysMap) this.f42266a.getReference()).a();     // Catch: Throwable -> L6
            AtomicMarkableReference r4 = this.f42266a;     // Catch: Throwable -> L6
            r4.set((KeysMap) r4.getReference(), false);     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);     // Catch: Throwable -> L6
            if (r3 == null) goto L17;
            UserMetadata.e(this.f42269d).r(UserMetadata.d(this.f42269d), r3, this.f42268c);
            return;
        L17:
            return;
        L8:
            r3 = null;
            goto L9
        }

        public Map b() {
            return ((KeysMap) this.f42266a.getReference()).a();
        }

        public boolean e(String r3, String r4) {
            monitor-enter(this);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (((KeysMap) this.f42266a.getReference()).d(r3, r4) == false) goto L6;
            AtomicMarkableReference r5 = this.f42266a;     // Catch: Throwable -> L8
            r5.set((KeysMap) r5.getReference(), true);     // Catch: Throwable -> L8
            monitor-exit(this);     // Catch: Throwable -> L8
            c();
            return true;
        L6:
            monitor-exit(this);     // Catch: Throwable -> L8
            return false;
        }
    }

    public UserMetadata(String r4, FileStore r5, CrashlyticsWorkers r6) {
        this.f42262d = new SerializeableKeysMap(this, false);
        this.f42263e = new SerializeableKeysMap(this, true);
        this.f42264f = new RolloutAssignmentList(128);
        this.f42265g = new AtomicMarkableReference(null, false);
        this.f42261c = r4;
        this.f42259a = new MetaDataStore(r5);
        this.f42260b = r6;
    }

    public static /* synthetic */ void a(UserMetadata r3, List r4) {
        r3.f42259a.s(r3.f42261c, r4);
    }

    public static /* synthetic */ void b(UserMetadata r3, String r4, Map r5, List r6) {
        if (r3.i() == null) goto L6;
        r3.f42259a.t(r4, r3.i());
    L6:
        if (r5.isEmpty() == true) goto L9;
        r3.f42259a.q(r4, r5);
    L9:
        if (r6.isEmpty() == true) goto L12;
        r3.f42259a.s(r4, r6);
        return;
    }

    static /* synthetic */ CrashlyticsWorkers c(UserMetadata r3) {
        return r3.f42260b;
    }

    static /* synthetic */ String d(UserMetadata r3) {
        return r3.f42261c;
    }

    static /* synthetic */ MetaDataStore e(UserMetadata r3) {
        return r3.f42259a;
    }

    public static UserMetadata j(String r3, FileStore r4, CrashlyticsWorkers r5) {
        MetaDataStore r6 = new MetaDataStore(r4);
        UserMetadata r7 = new UserMetadata(r3, r4, r5);
        ((KeysMap) r7.f42262d.f42266a.getReference()).e(r6.i(r3, false));
        ((KeysMap) r7.f42263e.f42266a.getReference()).e(r6.i(r3, true));
        r7.f42265g.set(r6.k(r3), false);
        r7.f42264f.c(r6.j(r3));
        return r7;
    }

    public static String k(String r3, FileStore r4) {
        return new MetaDataStore(r4).k(r3);
    }

    public Map f(Map r8) {
        if (r8.isEmpty() == true) goto L5;
        HashMap r3 = new HashMap(this.f42262d.b());
        Iterator r9 = r8.entrySet().iterator();
        int r4 = 0;
    L8:
        if (r9.hasNext() == false) goto L16;
        Map.Entry r5 = (Map.Entry) r9.next();
        String r6 = KeysMap.c((String) r5.getKey(), 1024);
        if (r3.size() < 64) goto L15;
        if (r3.containsKey(r6) == true) goto L15;
        r4 = r4 + 1;
    L15:
        r3.put(r6, KeysMap.c((String) r5.getValue(), 1024));
        goto L8
    L16:
        if (r4 <= 0) goto L19;
        Logger.f().k("Ignored " + r4 + " keys when adding event specific keys. Maximum allowable: 1024");
    L19:
        return Collections.unmodifiableMap(r3);
    L5:
        return this.f42262d.b();
    }

    public Map g() {
        return this.f42263e.b();
    }

    public List h() {
        return this.f42264f.a();
    }

    public String i() {
        return (String) this.f42265g.getReference();
    }

    public boolean l(String r3, String r4) {
        return this.f42263e.e(r3, r4);
    }

    public void m(final String r6) {
        String r3 = this.f42261c;
        monitor-enter(r3);
        this.f42261c = r6;     // Catch: Throwable -> L7
        final Map r4 = this.f42262d.b();     // Catch: Throwable -> L7
        final List r5 = this.f42264f.b();     // Catch: Throwable -> L7
        this.f42260b.f42198b.d(new a(this, r6, r4, r5));     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean n(List r4) {
        RolloutAssignmentList r3 = this.f42264f;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f42264f.c(r4) == false) goto L7;
        final List r5 = this.f42264f.b();     // Catch: Throwable -> L9
        this.f42260b.f42198b.d(new b(this, r5));     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return true;
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    }
}
