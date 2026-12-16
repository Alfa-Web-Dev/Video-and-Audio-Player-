package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ThreadFactoryC2432qg implements ThreadFactory {
    public static byte[] A03;
    public final AtomicInteger A00;
    public final /* synthetic */ ExecutorC2433qh A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 41);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{96, 103, 104, 28, 3, 85, 6, 5, 3, 66, 43, 55, 45, 58, 62, 59, 44, 0, 60, 48, 42, 49, 43, 58, 45, 0, 44, 55, 48, 45, 43, 0, 43, 62, 44, 52, 0, 58, 39, 58, 60, 42, 43, 48, 45};
    }

    public ThreadFactoryC2432qg(ExecutorC2433qh r3, String r4) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r6) {
        AbstractC2134ll.A00(A00(10, 35, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        return new Thread(r6, String.format(Locale.US, A00(0, 10, 15), new Object[]{this.A02, Integer.valueOf(this.A00.getAndIncrement())}));
    }
}
