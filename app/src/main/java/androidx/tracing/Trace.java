package androidx.tracing;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class Trace {
    static final int MAX_TRACE_LABEL_LENGTH = 127;
    static final String TAG = "Trace";
    private static Method sAsyncTraceBeginMethod;
    private static Method sAsyncTraceEndMethod;
    private static boolean sHasAppTracingEnabled;
    private static Method sIsTagEnabledMethod;
    private static Method sTraceCounterMethod;
    private static long sTraceTagApp;

    private Trace() {
    }

    public static void beginAsyncSection(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        TraceApi29Impl.beginAsyncSection(truncatedTraceSectionLabel(r3), r4);
        return;
    L6:
        beginAsyncSectionFallback(truncatedTraceSectionLabel(r3), r4);
    }

    private static void beginAsyncSectionFallback(@NonNull String r5, int r6) {
    L6:
        e = move-exception;
        handleException("asyncTraceBegin", e);
        return;
    L4:
        if (sAsyncTraceBeginMethod != null) goto L8;
        sAsyncTraceBeginMethod = android.os.Trace.class.getMethod("asyncTraceBegin", new Class[]{Long.TYPE, String.class, Integer.TYPE});     // Catch: Exception -> L6
    L8:
        sAsyncTraceBeginMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r5, Integer.valueOf(r6)});     // Catch: Exception -> L6
    }

    public static void beginSection(@NonNull String r3) {
        TraceApi18Impl.beginSection(truncatedTraceSectionLabel(r3));
    }

    public static void endAsyncSection(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        TraceApi29Impl.endAsyncSection(truncatedTraceSectionLabel(r3), r4);
        return;
    L6:
        endAsyncSectionFallback(truncatedTraceSectionLabel(r3), r4);
    }

    private static void endAsyncSectionFallback(@NonNull String r5, int r6) {
    L6:
        e = move-exception;
        handleException("asyncTraceEnd", e);
        return;
    L4:
        if (sAsyncTraceEndMethod != null) goto L8;
        sAsyncTraceEndMethod = android.os.Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});     // Catch: Exception -> L6
    L8:
        sAsyncTraceEndMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r5, Integer.valueOf(r6)});     // Catch: Exception -> L6
    }

    public static void endSection() {
        TraceApi18Impl.endSection();
    }

    public static void forceEnableAppTracing() {
        if (Build.VERSION.SDK_INT >= 31) goto L13;
    L8:
        e = move-exception;
        handleException("setAppTracingAllowed", e);
        return;
    L5:
        if (sHasAppTracingEnabled == true) goto L14;
        sHasAppTracingEnabled = true;     // Catch: Exception -> L8
        android.os.Trace.class.getMethod("setAppTracingAllowed", new Class[]{Boolean.TYPE}).invoke(null, new Object[]{Boolean.TRUE});     // Catch: Exception -> L8
        return;
    L14:
        return;
    }

    private static void handleException(@NonNull String r3, @NonNull Exception r4) {
        if ((r4 instanceof InvocationTargetException) == false) goto L10;
        Throwable r5 = r4.getCause();
        if ((r5 instanceof RuntimeException) == false) goto L9;
        throw ((RuntimeException) r5);
    L9:
        throw new RuntimeException(r5);
    L10:
        Log.v(TAG, "Unable to call " + r3 + " via reflection", r4);
    }

    public static boolean isEnabled() {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return TraceApi29Impl.isEnabled();
    L7:
        return isEnabledFallback();
    }

    private static boolean isEnabledFallback() {
    L6:
        e = move-exception;
        handleException("isTagEnabled", e);
        return false;
    L4:
        if (sIsTagEnabledMethod != null) goto L8;
        sTraceTagApp = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);     // Catch: Exception -> L6
        sIsTagEnabledMethod = android.os.Trace.class.getMethod("isTagEnabled", new Class[]{Long.TYPE});     // Catch: Exception -> L6
    L8:
        return ((Boolean) sIsTagEnabledMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp)})).booleanValue();
    }

    public static void setCounter(@NonNull String r3, int r4) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        TraceApi29Impl.setCounter(truncatedTraceSectionLabel(r3), r4);
        return;
    L6:
        setCounterFallback(truncatedTraceSectionLabel(r3), r4);
    }

    private static void setCounterFallback(@NonNull String r5, int r6) {
    L6:
        e = move-exception;
        handleException("traceCounter", e);
        return;
    L4:
        if (sTraceCounterMethod != null) goto L8;
        sTraceCounterMethod = android.os.Trace.class.getMethod("traceCounter", new Class[]{Long.TYPE, String.class, Integer.TYPE});     // Catch: Exception -> L6
    L8:
        sTraceCounterMethod.invoke(null, new Object[]{Long.valueOf(sTraceTagApp), r5, Integer.valueOf(r6)});     // Catch: Exception -> L6
    }

    @NonNull
    private static String truncatedTraceSectionLabel(@NonNull String r3) {
        if (r3.length() > 127) goto L6;
        return r3;
    L6:
        return r3.substring(0, 127);
    }
}
