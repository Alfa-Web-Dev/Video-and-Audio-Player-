package androidx.webkit.internal;

import android.webkit.TracingController;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class j {
    public static /* bridge */ /* synthetic */ boolean a(TracingController r3, OutputStream r4, Executor r5) {
        return r3.stop(r4, r5);
    }
}
