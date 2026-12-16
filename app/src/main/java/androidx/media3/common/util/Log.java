package androidx.media3.common.util;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Log {
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_ERROR = 3;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_OFF = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_WARNING = 2;
    private static final Object lock = null;

    @GuardedBy("lock")
    private static int logLevel = 0;

    @GuardedBy("lock")
    private static boolean logStackTraces = true;

    @GuardedBy("lock")
    private static Logger logger;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    public interface Logger {
        public static final Logger DEFAULT = null;

        static {
            DEFAULT = new AnonymousClass1();
        }

        void d(String r3, String r4, @Nullable Throwable r5);

        void e(String r3, String r4, @Nullable Throwable r5);

        void i(String r3, String r4, @Nullable Throwable r5);

        void w(String r3, String r4, @Nullable Throwable r5);
    }

    static {
        lock = new Object();
        logger = Logger.DEFAULT;
    }

    private Log() {
    }

    @Pure
    public static String appendThrowableString(String r3, @Nullable Throwable r4) {
        String r5 = getThrowableString(r4);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return r3;
    L5:
        return r3 + "\n  " + r5.replace("\n", "\n  ") + '\n';
    }

    @Pure
    public static void d(@androidx.annotation.Size(max = 23) String r3, String r4) {
        Object r5 = lock;
        monitor-enter(r5);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel != 0) goto L9;
        logger.d(r3, r4, null);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r5);     // Catch: Throwable -> L7
    }

    @Pure
    public static void e(@androidx.annotation.Size(max = 23) String r3, String r4) {
        Object r5 = lock;
        monitor-enter(r5);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 3) goto L9;
        logger.e(r3, r4, null);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r5);     // Catch: Throwable -> L7
    }

    @Pure
    public static int getLogLevel() {
        Object r3 = lock;
        monitor-enter(r3);
        int r4 = logLevel;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    @Pure
    public static String getThrowableString(@Nullable Throwable r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Object r4 = lock;
        monitor-enter(r4);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (isCausedByUnknownHostException(r3) == false) goto L15;
        monitor-exit(r4);     // Catch: Throwable -> L12
        return "UnknownHostException (no network)";
    L15:
        if (logStackTraces == true) goto L19;
        String r5 = r3.getMessage();     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r5;
    L19:
        String r6 = android.util.Log.getStackTraceString(r3).trim().replace("\t", "    ");     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return r6;
    }

    @Pure
    public static void i(@androidx.annotation.Size(max = 23) String r3, String r4) {
        Object r5 = lock;
        monitor-enter(r5);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 1) goto L9;
        logger.i(r3, r4, null);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r5);     // Catch: Throwable -> L7
    }

    @Pure
    private static boolean isCausedByUnknownHostException(@Nullable Throwable r3) {
    L2:
        if (r3 == null) goto L8;
        if ((r3 instanceof UnknownHostException) == true) goto L5;
        r3 = r3.getCause();
        goto L2
    L5:
        return true;
    L8:
        return false;
    }

    public static void setLogLevel(int r3) {
        Object r4 = lock;
        monitor-enter(r4);
        logLevel = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setLogStackTraces(boolean r3) {
        Object r4 = lock;
        monitor-enter(r4);
        logStackTraces = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setLogger(Logger r3) {
        Object r4 = lock;
        monitor-enter(r4);
        logger = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void w(@androidx.annotation.Size(max = 23) String r3, String r4) {
        Object r5 = lock;
        monitor-enter(r5);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 2) goto L9;
        logger.w(r3, r4, null);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r5);     // Catch: Throwable -> L7
    }

    @Pure
    public static void d(@androidx.annotation.Size(max = 23) String r3, String r4, @Nullable Throwable r5) {
        Object r6 = lock;
        monitor-enter(r6);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel != 0) goto L9;
        logger.d(r3, r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r6);     // Catch: Throwable -> L7
    }

    @Pure
    public static void e(@androidx.annotation.Size(max = 23) String r3, String r4, @Nullable Throwable r5) {
        Object r6 = lock;
        monitor-enter(r6);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 3) goto L9;
        logger.e(r3, r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r6);     // Catch: Throwable -> L7
    }

    @Pure
    public static void i(@androidx.annotation.Size(max = 23) String r3, String r4, @Nullable Throwable r5) {
        Object r6 = lock;
        monitor-enter(r6);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 1) goto L9;
        logger.i(r3, r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r6);     // Catch: Throwable -> L7
    }

    @Pure
    public static void w(@androidx.annotation.Size(max = 23) String r3, String r4, @Nullable Throwable r5) {
        Object r6 = lock;
        monitor-enter(r6);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (logLevel > 2) goto L9;
        logger.w(r3, r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r6);     // Catch: Throwable -> L7
    }
}
