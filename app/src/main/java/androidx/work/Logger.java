package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class Logger {
    private static final int MAX_PREFIXED_TAG_LENGTH = 20;
    private static final int MAX_TAG_LENGTH = 23;
    private static final String TAG_PREFIX = "WM-";
    private static final Object sLock = null;
    private static volatile Logger sLogger;

    public static class LogcatLogger extends Logger {
        private final int mLoggingLevel;

        public LogcatLogger(int r3) {
            super(r3);
            this.mLoggingLevel = r3;
        }

        @Override // androidx.work.Logger
        public void debug(@NonNull String r3, @NonNull String r4) {
            if (this.mLoggingLevel > 3) goto L6;
            Log.d(r3, r4);
            return;
        }

        @Override // androidx.work.Logger
        public void error(@NonNull String r3, @NonNull String r4) {
            if (this.mLoggingLevel > 6) goto L6;
            Log.e(r3, r4);
            return;
        }

        @Override // androidx.work.Logger
        public void info(@NonNull String r3, @NonNull String r4) {
            if (this.mLoggingLevel > 4) goto L6;
            Log.i(r3, r4);
            return;
        }

        @Override // androidx.work.Logger
        public void verbose(@NonNull String r3, @NonNull String r4) {
            if (this.mLoggingLevel > 2) goto L6;
            Log.v(r3, r4);
            return;
        }

        @Override // androidx.work.Logger
        public void warning(@NonNull String r3, @NonNull String r4) {
            if (this.mLoggingLevel > 5) goto L6;
            Log.w(r3, r4);
            return;
        }

        @Override // androidx.work.Logger
        public void debug(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
            if (this.mLoggingLevel > 3) goto L6;
            Log.d(r3, r4, r5);
            return;
        }

        @Override // androidx.work.Logger
        public void error(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
            if (this.mLoggingLevel > 6) goto L6;
            Log.e(r3, r4, r5);
            return;
        }

        @Override // androidx.work.Logger
        public void info(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
            if (this.mLoggingLevel > 4) goto L6;
            Log.i(r3, r4, r5);
            return;
        }

        @Override // androidx.work.Logger
        public void verbose(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
            if (this.mLoggingLevel > 2) goto L6;
            Log.v(r3, r4, r5);
            return;
        }

        @Override // androidx.work.Logger
        public void warning(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
            if (this.mLoggingLevel > 5) goto L6;
            Log.w(r3, r4, r5);
            return;
        }
    }

    static {
        sLock = new Object();
    }

    public Logger(int r3) {
    }

    @NonNull
    public static Logger get() {
        Object r3 = sLock;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (sLogger != null) goto L9;
        sLogger = new LogcatLogger(3);     // Catch: Throwable -> L7
    L9:
        Logger r4 = sLogger;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    }

    public static void setLogger(@NonNull Logger r3) {
        Object r4 = sLock;
        monitor-enter(r4);
        sLogger = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static String tagWithPrefix(@NonNull String r3) {
        int r4 = r3.length();
        StringBuilder r5 = new StringBuilder(23);
        r5.append(TAG_PREFIX);
        int r6 = MAX_PREFIXED_TAG_LENGTH;
        if (r4 < r6) goto L5;
        r5.append(r3.substring(0, r6));
    L7:
        return r5.toString();
    L5:
        r5.append(r3);
        goto L7
    }

    public abstract void debug(@NonNull String r3, @NonNull String r4);

    public abstract void debug(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5);

    public abstract void error(@NonNull String r3, @NonNull String r4);

    public abstract void error(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5);

    public abstract void info(@NonNull String r3, @NonNull String r4);

    public abstract void info(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5);

    public abstract void verbose(@NonNull String r3, @NonNull String r4);

    public abstract void verbose(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5);

    public abstract void warning(@NonNull String r3, @NonNull String r4);

    public abstract void warning(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5);
}
