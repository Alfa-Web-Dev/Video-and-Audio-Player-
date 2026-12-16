package androidx.webkit.internal;

import android.os.Looper;
import android.webkit.TracingController;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import androidx.webkit.TracingConfig;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(28)
public class ApiHelperForP {
    private ApiHelperForP() {
    }

    public static TracingController getTracingControllerInstance() {
        return q.a();
    }

    public static ClassLoader getWebViewClassLoader() {
        return o.a();
    }

    public static Looper getWebViewLooper(WebView r3) {
        return m.a(r3);
    }

    public static boolean isTracing(TracingController r3) {
        return n.a(r3);
    }

    public static void setDataDirectorySuffix(String r3) {
        p.a(r3);
    }

    public static void start(TracingController r3, TracingConfig r4) {
        k.a(r3, u.a(t.a(s.a(r.a(l.a(), new int[]{r4.getPredefinedCategories()}), r4.getCustomIncludedCategories()), r4.getTracingMode())));
    }

    public static boolean stop(TracingController r3, OutputStream r4, Executor r5) {
        return j.a(r3, r4, r5);
    }
}
