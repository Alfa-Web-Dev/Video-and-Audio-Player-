package androidx.webkit;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ServiceWorkerClientCompat {
    public ServiceWorkerClientCompat() {
    }

    @WorkerThread
    public abstract WebResourceResponse shouldInterceptRequest(WebResourceRequest r3);
}
