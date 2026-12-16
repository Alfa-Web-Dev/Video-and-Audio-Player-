package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
class CrashlyticsAppQualitySessionsStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FilenameFilter f42047d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f42048e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileStore f42049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42051c;

    static {
        f42047d = new a();
        f42048e = new b();
    }

    CrashlyticsAppQualitySessionsStore(FileStore r3) {
        this.f42050b = null;
        this.f42051c = null;
        this.f42049a = r3;
    }

    public static /* synthetic */ boolean a(File r3, String r4) {
        return r4.startsWith("aqs.");
    }

    public static /* synthetic */ int b(File r3, File r4) {
        return Long.compare(r4.lastModified(), r3.lastModified());
    }

    private static void d(FileStore r3, String r4, String r5) {
        if (r4 == null) goto L11;
        if (r5 == null) goto L12;
        r3.q(r4, "aqs." + r5).createNewFile();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        Logger.f().l("Failed to persist App Quality Sessions session id.", e);
        return;
    L12:
        return;
    }

    static String e(FileStore r3, String r4) {
        List r5 = r3.r(r4, f42047d);
        if (r5.isEmpty() == false) goto L7;
        Logger.f().k("Unable to read App Quality Sessions session id.");
        return null;
    L7:
        return ((File) Collections.min(r5, f42048e)).getName().substring(4);
    }

    public synchronized String c(String r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (Objects.equals(this.f42050b, r3) == false) goto L10;
        String r4 = this.f42051c;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L10:
        String r5 = e(this.f42049a, r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r5;
    }

    public synchronized void f(String r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (Objects.equals(this.f42051c, r3) == true) goto L9;
        d(this.f42049a, this.f42050b, r3);     // Catch: Throwable -> L7
        this.f42051c = r3;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public synchronized void g(String r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (Objects.equals(this.f42050b, r3) == true) goto L9;
        d(this.f42049a, r3, this.f42051c);     // Catch: Throwable -> L7
        this.f42050b = r3;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }
}
