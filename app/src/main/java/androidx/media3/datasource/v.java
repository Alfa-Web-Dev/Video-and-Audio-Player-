package androidx.media3.datasource;

import android.net.http.HttpEngine;
import android.net.http.UrlRequest;
import android.net.http.UrlRequest$Callback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class v {
    public static /* bridge */ /* synthetic */ UrlRequest.Builder a(HttpEngine r3, String r4, Executor r5, UrlRequest$Callback r6) {
        return r3.newUrlRequestBuilder(r4, r5, r6);
    }
}
