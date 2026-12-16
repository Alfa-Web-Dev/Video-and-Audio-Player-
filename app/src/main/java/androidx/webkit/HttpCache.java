package androidx.webkit;

import androidx.annotation.IntRange;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import org.chromium.support_lib_boundary.HttpCacheBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpCache {
    private final HttpCacheBoundaryInterface mHttpCacheImpl;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public HttpCache(HttpCacheBoundaryInterface r3) {
        this.mHttpCacheImpl = r3;
    }

    @IntRange(from = 0)
    @UiThread
    public long getDefaultQuotaBytes() {
        return this.mHttpCacheImpl.getDefaultQuotaBytes();
    }

    @IntRange(from = 0)
    @UiThread
    public long getQuotaBytes() {
        return this.mHttpCacheImpl.getQuotaBytes();
    }

    @UiThread
    public boolean isUsingDefaultQuota() {
        return this.mHttpCacheImpl.isUsingDefaultQuota();
    }

    @UiThread
    public void setQuotaBytes(@IntRange(from = 0) long r3) {
        if (r3 < 0) goto L7;
        this.mHttpCacheImpl.setQuotaBytes(r3);
        return;
    L7:
        throw new IllegalArgumentException("Quota must be non-negative");
    }

    @UiThread
    public void useDefaultQuota() {
        this.mHttpCacheImpl.useDefaultQuota();
    }
}
