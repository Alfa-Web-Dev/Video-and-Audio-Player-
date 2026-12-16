package androidx.tracing;

import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(29)
final class TraceApi29Impl {
    private TraceApi29Impl() {
    }

    public static void beginAsyncSection(@NonNull String r3, int r4) {
        android.os.Trace.beginAsyncSection(r3, r4);
    }

    public static void endAsyncSection(@NonNull String r3, int r4) {
        android.os.Trace.endAsyncSection(r3, r4);
    }

    @DoNotInline
    public static boolean isEnabled() {
        return android.os.Trace.isEnabled();
    }

    public static void setCounter(@NonNull String r3, int r4) {
        android.os.Trace.setCounter(r3, r4);
    }
}
