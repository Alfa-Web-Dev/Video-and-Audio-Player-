package androidx.test.platform.tracing;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.Checks;
import com.google.errorprone.annotations.MustBeClosed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Tracing {
    private static final String TAG = "Tracing";
    private static final Tracing singleton = null;
    private final List<Tracer> tracers;

    /* JADX INFO: renamed from: androidx.test.platform.tracing.Tracing$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    class TracerSpan implements Tracer.Span {
        private final Map<Tracer, Tracer.Span> spans;
        final /* synthetic */ Tracing this$0;

        /* synthetic */ TracerSpan(Tracing r3, Map r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // androidx.test.platform.tracing.Tracer.Span
        @NonNull
        public Tracer.Span beginChildSpan(@NonNull String r6) {
            Checks.checkNotNull(r6);
            List r3 = Tracing.access$100(this.this$0);
            monitor-enter(r3);
            HashMap r4 = new HashMap(Tracing.access$100(this.this$0).size());     // Catch: Throwable -> L10
            Iterator r5 = Tracing.access$100(this.this$0).iterator();     // Catch: Throwable -> L10
        L6:
            if (r5.hasNext() == false) goto L12;
            Tracer r7 = (Tracer) r5.next();     // Catch: Throwable -> L10
            Tracer.Span r8 = this.spans.get(r7);     // Catch: Throwable -> L10
            if (r8 == null) goto L6;
            r4.put(r7, Tracing.access$200(r8, r6));     // Catch: Throwable -> L10
            goto L6
        L12:
            monitor-exit(r3);     // Catch: Throwable -> L10
            return new TracerSpan(this.this$0, r4);
        L10:
            th = move-exception;
            throw th;
        }

        @Override // androidx.test.platform.tracing.Tracer.Span, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<Tracer.Span> r3 = this.spans.values().iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            r3.next().close();
            goto L4
        }

        private TracerSpan(@NonNull Tracing r3, Map<Tracer, Tracer.Span> r4) {
            this.this$0 = r3;
            this.spans = r4;
        }
    }

    static {
        singleton = new Tracing();
    }

    private Tracing() {
        this.tracers = Collections.synchronizedList(new ArrayList());
        registerTracer(new AndroidXTracer().enableTracing());
    }

    static /* synthetic */ List access$100(Tracing r3) {
        return r3.tracers;
    }

    static /* synthetic */ Tracer.Span access$200(Tracer.Span r3, String r4) {
        return createUnmanagedChildSpan(r3, r4);
    }

    private static Tracer.Span createUnmanagedChildSpan(Tracer.Span r3, String r4) {
        return r3.beginChildSpan(r4);
    }

    private static Tracer.Span createUnmanagedSpan(Tracer r3, String r4) {
        return r3.beginSpan(r4);
    }

    @NonNull
    public static Tracing getInstance() {
        return singleton;
    }

    @NonNull
    @MustBeClosed
    public Tracer.Span beginSpan(@NonNull String r6) {
        Checks.checkNotNull(r6);
        List<Tracer> r3 = this.tracers;
        monitor-enter(r3);
        HashMap r4 = new HashMap(this.tracers.size());     // Catch: Throwable -> L8
        Iterator<Tracer> r5 = this.tracers.iterator();     // Catch: Throwable -> L8
    L6:
        if (r5.hasNext() == false) goto L10;
        Tracer r7 = r5.next();     // Catch: Throwable -> L8
        r4.put(r7, createUnmanagedSpan(r7, r6));     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return new TracerSpan(this, r4, null);
    L8:
        th = move-exception;
        throw th;
    }

    public void registerTracer(@NonNull Tracer r4) {
        Checks.checkNotNull(r4, "Tracer cannot be null.");
        if (this.tracers.contains(r4) == false) goto L6;
        Log.w(TAG, "Tracer already present: " + r4.getClass());
        return;
    L6:
        Log.i(TAG, "Tracer added: " + r4.getClass());
        this.tracers.add(r4);
    }

    public void unregisterTracer(Tracer r4) {
        this.tracers.remove(r4);
        String r3 = TAG;
        StringBuilder r5 = new StringBuilder();
        r5.append("Tracer removed: ");
        if (r4 != null) goto L5;
        Class<?> r6 = null;
    L6:
        r5.append(r6);
        Log.i(r3, r5.toString());
        return;
    L5:
        r6 = r4.getClass();
        goto L6
    }
}
