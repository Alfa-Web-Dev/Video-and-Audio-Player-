package com.facebook.ads.redexgen.X;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1875hU {
    public static String[] A00;

    public /* synthetic */ C1875hU(AbstractC05801h r3) {
        this();
    }

    static {
        A00 = new String[]{"hoB1igfVPU9JnNSBr9B", "BIJxr28k3OsQ1hbgnADBj7nTM43iNW2b", "XhbhJOOlToJAV6bLKe9xJE6rnjLDaXwB", "Ai7pO7q6fV1OXOdOzwWRl6", "RZggFUjvUewxLCFgLoN1ffQ31qPXerGd", "9UHWzlIgRO4GNquxTktW3gAE3r7Oi", "i0CXZzaqZr9eC6ppyRleN2q6vrKslV2O", "u1lwG8lV9aZVCFzTMPajgUqTKFLRd3mJ"};
    }

    public C1875hU() {
    }

    @JvmStatic
    public final boolean A00(float r6, float r7, int r8, int r9) {
        if (r8 <= 0) goto L5;
        if (r9 <= 0) goto L5;
        if (r6 >= 0.0f) goto L9;
    L18:
        return false;
    L9:
        if (r6 > r8) goto L18;
        String[] r3 = A00;
        if (r3[7].charAt(22) != r3[6].charAt(22)) goto L13;
        A00[5] = "el5JLUcfa1RVby6C1Xko";
        if (r7 < 0.0f) goto L18;
        if (r7 > r9) goto L18;
        return true;
    L13:
        throw new RuntimeException();
    L5:
        return false;
    }
}
