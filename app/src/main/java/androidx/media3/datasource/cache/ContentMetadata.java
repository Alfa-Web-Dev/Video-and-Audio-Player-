package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ContentMetadata {
    public static final String KEY_CONTENT_LENGTH = "exo_len";
    public static final String KEY_CUSTOM_PREFIX = "custom_";
    public static final String KEY_REDIRECTED_URI = "exo_redir";

    static long getContentLength(ContentMetadata r3) {
        return r3.get(KEY_CONTENT_LENGTH, -1);
    }

    @Nullable
    static Uri getRedirectedUri(ContentMetadata r3) {
        String r4 = r3.get(KEY_REDIRECTED_URI, null);
        if (r4 != null) goto L6;
        return null;
    L6:
        return Uri.parse(r4);
    }

    boolean contains(String r3);

    long get(String r3, long r4);

    @Nullable
    String get(String r3, @Nullable String r4);

    @Nullable
    byte[] get(String r3, @Nullable byte[] r4);
}
