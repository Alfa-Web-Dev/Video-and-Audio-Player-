package org.chromium.net;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkTrafficAnnotationTag {
    public static final NetworkTrafficAnnotationTag MISSING_TRAFFIC_ANNOTATION = null;
    public static final NetworkTrafficAnnotationTag NO_TRAFFIC_ANNOTATION_YET = null;
    public static final NetworkTrafficAnnotationTag TRAFFIC_ANNOTATION_FOR_TESTS = null;
    private final int mHashCode;

    static {
        NO_TRAFFIC_ANNOTATION_YET = createComplete(AdError.UNDEFINED_DOMAIN, "Nothing here yet.");
        MISSING_TRAFFIC_ANNOTATION = createComplete(AdError.UNDEFINED_DOMAIN, "Function called without traffic annotation.");
        TRAFFIC_ANNOTATION_FOR_TESTS = createComplete("test", "Traffic annotation for unit, browser and other tests");
    }

    private NetworkTrafficAnnotationTag(String r3) {
        this.mHashCode = iterativeHash(r3);
    }

    public static NetworkTrafficAnnotationTag createComplete(String r3, String r4) {
        return new NetworkTrafficAnnotationTag(r3);
    }

    @VisibleForTesting
    static int iterativeHash(String r7) {
        byte[] r8 = r7.getBytes(StandardCharsets.UTF_8);
        int r3 = r8.length;
        int r4 = 0;
        long r5 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r5 = ((r5 * 31) + ((long) r8[r4])) % 138003713;
        r4 = r4 + 1;
        goto L3
    L6:
        return (int) r5;
    }

    public int getHashCode() {
        return this.mHashCode;
    }
}
