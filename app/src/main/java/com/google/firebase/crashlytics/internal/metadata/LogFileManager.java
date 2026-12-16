package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class LogFileManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NoopLogStore f42225c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileStore f42226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileLogStore f42227b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.metadata.LogFileManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class NoopLogStore implements FileLogStore {
        private NoopLogStore() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public byte[] a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void b() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void c(long r3, String r4) {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void d() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public String e() {
            return null;
        }

        /* synthetic */ NoopLogStore(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        f42225c = new NoopLogStore(null);
    }

    public LogFileManager(FileStore r3) {
        this.f42226a = r3;
        this.f42227b = f42225c;
    }

    private File d(String r3) {
        return this.f42226a.q(r3, "userlog");
    }

    public void a() {
        this.f42227b.b();
    }

    public byte[] b() {
        return this.f42227b.a();
    }

    public String c() {
        return this.f42227b.e();
    }

    public final void e(String r3) {
        this.f42227b.d();
        this.f42227b = f42225c;
        if (r3 != null) goto L5;
        return;
    L5:
        f(d(r3), 65536);
    }

    void f(File r3, int r4) {
        this.f42227b = new QueueFileLogStore(r3, r4);
    }

    public void g(long r3, String r4) {
        this.f42227b.c(r3, r4);
    }

    public LogFileManager(FileStore r3, String r4) {
        this(r3);
        e(r4);
    }
}
