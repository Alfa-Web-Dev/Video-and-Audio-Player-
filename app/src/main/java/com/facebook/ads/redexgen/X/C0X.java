package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C0X extends AbstractC05650q {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 87);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{55, 127, 99, 98, 120, 53, 68, 95, 70, 70, 10, 73, 75, 68, 68, 69, 94, 10, 72, 79, 10, 73, 75, 89, 94, 10, 94, 69, 10, 68, 69, 68, 7, 68, 95, 70, 70, 10, 94, 83, 90, 79, 10, 65, 69, 94, 70, 67, 68, 4, 73, 69, 70, 70, 79, 73, 94, 67, 69, 68, 89, 4, 103, 75, 90, 22, 97, 10, 69, 76, 10, 65, 69, 94, 70, 67, 68, 4, 73, 69, 70, 70, 79, 73, 94, 67, 69, 68, 89, 4, 103, 75, 90, 89, 97, 94, 117, 117, 103, 75, 90, 89, 97, 94, 4, 79, 71, 90, 94, 83, 103, 75, 90, 6, 10, 124, 10, 69, 76, 10, 65, 69, 94, 70, 67, 68, 4, 73, 69, 70, 70, 79, 73, 94, 67, 69, 68, 89, 4, 103, 75, 90, 89, 97, 94, 117, 117, 103, 75, 90, 89, 97, 94, 4, 79, 71, 90, 94, 83, 103, 75, 90, 20, 116, 101, 109, 118, 119};
    }

    public static final <K, V> HashMap<K, V> A01(AnonymousClass26<? extends K, ? extends V>... r3) {
        C1g.A09(r3, A00(WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 5, 83));
        HashMap<K, V> r4 = new HashMap(AbstractC05650q.A05(r3.length));
        A04(r4, r3);
        return r4;
    }

    public static final <K, V> Map<K, V> A02() {
        C05670s r3 = C05670s.A02;
        C1g.A07(r3, A00(6, 157, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        return r3;
    }

    public static final <K, V> void A04(Map<? super K, ? super V> r4, AnonymousClass26<? extends K, ? extends V>[] r5) {
        C1g.A09(r4, A00(0, 6, 92));
        C1g.A09(r5, A00(WebmConstants.MkvEbmlElement.SIMPLE_BLOCK, 5, 83));
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        AnonymousClass26<? extends K, ? extends V> r7 = r5[r6];
        r4.put(r7.A02(), r7.A03());
        r6 = r6 + 1;
        goto L3
    }
}
