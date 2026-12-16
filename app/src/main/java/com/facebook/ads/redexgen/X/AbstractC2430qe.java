package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import java.util.Arrays;
import java.util.concurrent.Executor;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2430qe {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_TIMED_OUT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-9, 4, -6, 8, 5, -1, -6, -60, 5, 9, -60, -41, 9, 15, 4, -7, -22, -9, 9, 1};
    }

    @SafeVarargs
    public static <P, PR, R> AsyncTask<P, PR, R> A00(Executor r3, AsyncTask<P, PR, R> task, P... params) {
        task.executeOnExecutor(r3, params);
        return task;
    }

    public static void A02() {
        Class.forName(A01(0, 20, 32));     // Catch: Throwable -> L4
        return;
    }
}
