package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class UncaughtExceptionHandlers {

    @VisibleForTesting
    static final class Exiter implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Logger f38353b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runtime f38354a;

        static {
            f38353b = Logger.getLogger(Exiter.class.getName());
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread r6, Throwable r7) {
            f38353b.log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", new Object[]{r6}), r7);     // Catch: Throwable -> L6 Throwable -> L8 RuntimeException -> L10
        L4:
            this.f38354a.exit(1);
            return;
        L6:
            th = move-exception;
            this.f38354a.exit(1);
            throw th;
        L8:
            e = move-exception;
            System.err.println(r7.getMessage());     // Catch: Throwable -> L6
            System.err.println(e.getMessage());     // Catch: Throwable -> L6
            goto L4
        }
    }
}
