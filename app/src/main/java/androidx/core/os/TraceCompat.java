package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class TraceCompat {
    private static final String TAG = "TraceCompat";
    private static Method sAsyncTraceBeginMethod;
    private static Method sAsyncTraceEndMethod;
    private static Method sIsTagEnabledMethod;
    private static Method sTraceCounterMethod;
    private static long sTraceTagApp;

    @RequiresApi(29)
    static class Api29Impl {
        private Api29Impl() {
        }

        static void beginAsyncSection(String r3, int r4) {
            Trace.beginAsyncSection(r3, r4);
        }

        static void endAsyncSection(String r3, int r4) {
            Trace.endAsyncSection(r3, r4);
        }

        static boolean isEnabled() {
            return Trace.isEnabled();
        }

        static void setCounter(String r3, long r4) {
            Trace.setCounter(r3, r4);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) goto L11;
        sTraceTagApp = Trace.class.getField("TRACE_TAG_APP").getLong(null);     // Catch: Exception -> L6
        Class r3 = Long.TYPE;     // Catch: Exception -> L6
        sIsTagEnabledMethod = Trace.class.getMethod("isTagEnabled", new Class[]{r3});     // Catch: Exception -> L6
        Class r4 = Integer.TYPE;     // Catch: Exception -> L6
        sAsyncTraceBeginMethod = Trace.class.getMethod("asyncTraceBegin", new Class[]{r3, String.class, r4});     // Catch: Exception -> L6
        sAsyncTraceEndMethod = Trace.class.getMethod("asyncTraceEnd", new Class[]{r3, String.class, r4});     // Catch: Exception -> L6
        sTraceCounterMethod = Trace.class.getMethod("traceCounter", new Class[]{r3, String.class, r4});     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.i(TAG, "Unable to initialize via reflection.", e);
        return;
    }

    private TraceCompat() {
    }

    public static void beginAsyncSection(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L10;
        Api29Impl.beginAsyncSection(r3, r4);
        return;
    L10:
        sAsyncTraceBeginMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r3, Integer.valueOf(r4)});     // Catch: Exception -> L8
        return;
    L8:
        Log.v(TAG, "Unable to invoke asyncTraceBegin() via reflection.");
    }

    public static void beginSection(@NonNull String r3) {
        Trace.beginSection(r3);
    }

    public static void endAsyncSection(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L10;
        Api29Impl.endAsyncSection(r3, r4);
        return;
    L10:
        sAsyncTraceEndMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r3, Integer.valueOf(r4)});     // Catch: Exception -> L8
        return;
    L8:
        Log.v(TAG, "Unable to invoke endAsyncSection() via reflection.");
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static boolean isEnabled() {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        return ((Boolean) sIsTagEnabledMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp)})).booleanValue();
    L8:
        Log.v(TAG, "Unable to invoke isTagEnabled() via reflection.");
        return false;
    L5:
        return Api29Impl.isEnabled();
    }

    public static void setCounter(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L10;
        Api29Impl.setCounter(r3, r4);
        return;
    L10:
        sTraceCounterMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r3, Integer.valueOf(r4)});     // Catch: Exception -> L8
        return;
    L8:
        Log.v(TAG, "Unable to invoke traceCounter() via reflection.");
    }
}
