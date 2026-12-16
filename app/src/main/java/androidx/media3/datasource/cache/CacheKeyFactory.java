package androidx.media3.datasource.cache;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface CacheKeyFactory {
    public static final CacheKeyFactory DEFAULT = null;

    static {
        DEFAULT = new a();
    }

    static /* synthetic */ String a(DataSpec r3) {
        String r4 = r3.key;
        if (r4 == null) goto L6;
        return r4;
    L6:
        return r3.uri.toString();
    }

    String buildCacheKey(DataSpec r3);
}
