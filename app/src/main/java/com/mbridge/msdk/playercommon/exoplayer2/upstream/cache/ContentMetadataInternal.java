package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class ContentMetadataInternal {
    private static final String METADATA_NAME_CONTENT_LENGTH = "exo_len";
    private static final String METADATA_NAME_REDIRECTED_URI = "exo_redir";
    private static final String PREFIX = "exo_";

    private ContentMetadataInternal() {
    }

    public static long getContentLength(ContentMetadata r3) {
        return r3.get("exo_len", -1);
    }

    @Nullable
    public static Uri getRedirectedUri(ContentMetadata r3) {
        String r4 = r3.get("exo_redir", null);
        if (r4 != null) goto L6;
        return null;
    L6:
        return Uri.parse(r4);
    }

    public static void removeContentLength(ContentMetadataMutations r3) {
        r3.remove("exo_len");
    }

    public static void removeRedirectedUri(ContentMetadataMutations r3) {
        r3.remove("exo_redir");
    }

    public static void setContentLength(ContentMetadataMutations r3, long r4) {
        r3.set("exo_len", r4);
    }

    public static void setRedirectedUri(ContentMetadataMutations r3, Uri r4) {
        r3.set("exo_redir", r4.toString());
    }
}
