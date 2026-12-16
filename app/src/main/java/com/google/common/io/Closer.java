package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class Closer implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Suppressor f37618d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Suppressor f37619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque f37620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Throwable f37621c;

    @VisibleForTesting
    static final class LoggingSuppressor implements Suppressor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LoggingSuppressor f37622a = null;

        static {
            f37622a = new LoggingSuppressor();
        }

        LoggingSuppressor() {
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void a(Closeable r4, Throwable r5, Throwable r6) {
            Closeables.f37617a.log(Level.WARNING, "Suppressing exception thrown when closing " + r4, r6);
        }
    }

    @VisibleForTesting
    static final class SuppressingSuppressor implements Suppressor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f37623a;

        private SuppressingSuppressor(Method r3) {
            this.f37623a = r3;
        }

        static SuppressingSuppressor b() {
            return new SuppressingSuppressor(Throwable.class.getMethod("addSuppressed", new Class[]{Throwable.class}));
        L6:
            return null;
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void a(Closeable r3, Throwable r4, Throwable r5) {
            if (r4 != r5) goto L8;
            return;
        L8:
            this.f37623a.invoke(r4, new Object[]{r5});     // Catch: Throwable -> L6
            return;
        L6:
            LoggingSuppressor.f37622a.a(r3, r4, r5);
        }
    }

    @VisibleForTesting
    interface Suppressor {
        void a(Closeable r3, Throwable r4, Throwable r5);
    }

    static {
        Suppressor r3 = SuppressingSuppressor.b();
        if (r3 != null) goto L5;
        r3 = LoggingSuppressor.f37622a;
    L5:
        f37618d = r3;
    }

    Closer(Suppressor r3) {
        this.f37620b = new ArrayDeque(4);
        this.f37619a = (Suppressor) Preconditions.t(r3);
    }

    public static Closer d() {
        return new Closer(f37618d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable r3 = this.f37621c;
    L4:
        if (this.f37620b.isEmpty() == true) goto L13;
        Closeable r4 = (Closeable) this.f37620b.removeFirst();
        r4.close();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        if (r3 == null) goto L10;
        this.f37619a.a(r4, r3, th);
        goto L4
    L10:
        r3 = th;
        goto L4
    L13:
        if (this.f37621c != null) goto L18;
        if (r3 == null) goto L28;
        Throwables.m(r3, IOException.class);
        throw new AssertionError(r3);
    L28:
        return;
    }

    public Closeable e(Closeable r3) {
        if (r3 == null) goto L4;
        this.f37620b.addFirst(r3);
    L4:
        return r3;
    }

    public RuntimeException g(Throwable r3) {
        Preconditions.t(r3);
        this.f37621c = r3;
        Throwables.m(r3, IOException.class);
        throw new RuntimeException(r3);
    }
}
