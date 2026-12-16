package androidx.tracing;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(18)
final class TraceApi18Impl {
    private TraceApi18Impl() {
    }

    public static void beginSection(@NonNull String r3) {
        android.os.Trace.beginSection(r3);
    }

    public static void endSection() {
        android.os.Trace.endSection();
    }
}
