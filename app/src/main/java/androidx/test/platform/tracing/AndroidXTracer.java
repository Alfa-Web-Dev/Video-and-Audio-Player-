package androidx.test.platform.tracing;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.tracing.Trace;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
class AndroidXTracer implements Tracer {
    private static final int MAX_SECTION_NAME_LEN = 127;
    private static final String TAG = "AndroidXTracer";

    /* JADX INFO: renamed from: androidx.test.platform.tracing.AndroidXTracer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class AndroidXTracerSpan implements Tracer.Span {
        private final ArrayDeque<AndroidXTracerSpan> nestedSpans;

        private AndroidXTracerSpan() {
            this.nestedSpans = new ArrayDeque();
        }

        @Override // androidx.test.platform.tracing.Tracer.Span
        @NonNull
        public Tracer.Span beginChildSpan(@NonNull String r3) {
            Trace.beginSection(AndroidXTracer.access$100(r3));
            AndroidXTracerSpan r4 = new AndroidXTracerSpan();
            this.nestedSpans.add(r4);
            return r4;
        }

        @Override // androidx.test.platform.tracing.Tracer.Span, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        L2:
            AndroidXTracerSpan r3 = this.nestedSpans.pollLast();
            if (r3 == null) goto L5;
            r3.close();
            goto L2
        L5:
            Trace.endSection();
        }

        /* synthetic */ AndroidXTracerSpan(AnonymousClass1 r3) {
            this();
        }
    }

    static {
    }

    AndroidXTracer() {
    }

    static /* synthetic */ String access$100(String r3) {
        return sanitizeSpanName(r3);
    }

    @NonNull
    private static String sanitizeSpanName(@NonNull String r4) {
        if (r4.length() <= 127) goto L6;
        Log.w(TAG, "Span name exceeds limits: " + r4);
        return r4.substring(0, 127);
    L6:
        return r4;
    }

    @Override // androidx.test.platform.tracing.Tracer
    @NonNull
    public Tracer.Span beginSpan(@NonNull String r3) {
        Trace.beginSection(sanitizeSpanName(r3));
        return new AndroidXTracerSpan(null);
    }

    @CanIgnoreReturnValue
    public AndroidXTracer enableTracing() {
        Trace.forceEnableAppTracing();     // Catch: NoSuchMethodError -> L4 RuntimeException -> L6
        return this;
    L4:
        e = move-exception;
        Log.e(TAG, "enableTracing failed. You may need to upgrade your androidx.tracing:tracing version", e);
    L8:
        return this;
    L6:
        e = move-exception;
        Log.e(TAG, "enableTracing failed", e);
        goto L8
    }
}
