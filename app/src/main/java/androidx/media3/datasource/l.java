package androidx.media3.datasource;

import android.net.http.UploadDataProvider;
import android.net.http.UrlRequest;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ UrlRequest.Builder a(UrlRequest.Builder r3, UploadDataProvider r4, Executor r5) {
        return r3.setUploadDataProvider(r4, r5);
    }
}
