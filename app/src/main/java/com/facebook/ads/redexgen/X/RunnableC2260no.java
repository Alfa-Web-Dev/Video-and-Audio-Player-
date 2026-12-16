package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.no, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2260no implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C2097lA A00;
    public final /* synthetic */ C2263nr A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{3, 27, 5, 60, 61, 39, 32, 59, 38, 45, 89, 78, 91, 68, 89, 95, 66, 69, 76, 54, 33, 53, 49, 33, 55, 48, 27, 45, 32};
    }

    public RunnableC2260no(C2263nr r3, String r4, C2097lA r5) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L25;
        return;
    L25:
        C2129lg nvl = new C2129lg(A00(0, 3, 52));     // Catch: JSONException -> L22 Throwable -> L19
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L22 Throwable -> L19
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L22 Throwable -> L19
        r6.put(A00(3, 7, 45), r4);     // Catch: JSONException -> L22 Throwable -> L19
        r6.put(A00(19, 10, 61), this.A02);     // Catch: JSONException -> L22 Throwable -> L19
        List r3 = C2263nr.A02(this.A01);     // Catch: JSONException -> L22 Throwable -> L19
        monitor-enter(r3);     // Catch: JSONException -> L22 Throwable -> L19
        ArrayList r5 = new ArrayList(C2263nr.A02(this.A01));     // Catch: Throwable -> L15
        C2263nr.A02(this.A01).clear();     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        Iterator r9 = r5.iterator();     // Catch: JSONException -> L22 Throwable -> L19
    L12:
        if (r9.hasNext() == false) goto L14;
        C2262nq r7 = (C2262nq) r9.next();     // Catch: JSONException -> L22 Throwable -> L19
        r4.put(A00(0, 0, 60) + C2262nq.A00(r7) + ';' + C2262nq.A01(r7) + ';' + C2262nq.A02(r7));     // Catch: JSONException -> L22 Throwable -> L19
        goto L12
    L14:
        nvl.A07(r6);     // Catch: JSONException -> L22 Throwable -> L19
        nvl.A05(1);     // Catch: JSONException -> L22 Throwable -> L19
        this.A00.A08().AC0(A00(10, 9, 82), AbstractC2128lf.A2R, nvl);     // Catch: JSONException -> L22 Throwable -> L19
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: JSONException -> L22 Throwable -> L19
    L19:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    }
}
