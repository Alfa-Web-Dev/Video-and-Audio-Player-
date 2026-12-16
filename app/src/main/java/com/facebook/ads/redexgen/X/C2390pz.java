package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2390pz implements InvocationHandler {
    public static byte[] A03;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2097lA A01;
    public final /* synthetic */ LinkedBlockingQueue A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 63);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{16, 14, 23, 14, 27, 18, 12, 21, 19, 34, 1, 30, 26, 23, 34, -4, 15, 27, 19, 29, 27, 42, 10, 47, 38, 27, -75, -77, -62, -92, -81, -70, -61, -77, 40, 39, -4, 33, 30, 28, 36, 44, 46, 38, 44, 11, 30, 26, 29, 50};
    }

    public C2390pz(int r3, LinkedBlockingQueue r4, C2097lA r5) {
        this.A00 = r3;
        this.A02 = r4;
        this.A01 = r5;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r10, Method r11, Object[] r12) throws Throwable {
    L19:
        t = move-exception;
        InterfaceC2127le r5 = this.A01.A08();
        int r4 = AbstractC2128lf.A1G;
        C2129lg r3 = new C2129lg(t);
        r5.ABz(A00(0, 7, 106), r4, r3);
    L21:
        return null;
    L4:
        if (r11.getName().equals(A00(34, 16, 122)) == false) goto L21;
        if (r12.length != 1) goto L21;
        if ((r12[0] instanceof List) == false) goto L21;
        Iterator r8 = ((List) r12[0]).iterator();     // Catch: Throwable -> L19
    L11:
        if (r8.hasNext() == false) goto L18;
        Object c3 = r8.next();     // Catch: Throwable -> L19
        String r7 = (String) c3.getClass().getMethod(A00(7, 12, 111), new Class[0]).invoke(c3, new Object[0]);     // Catch: Throwable -> L19
        int r6 = ((Integer) c3.getClass().getMethod(A00(19, 7, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), new Class[0]).invoke(c3, new Object[0])).intValue();     // Catch: Throwable -> L19
        if (r7 != null) goto L11;
        if (r6 != this.A00) goto L11;
        byte[] value = (byte[]) c3.getClass().getMethod(A00(26, 8, 15), new Class[0]).invoke(c3, new Object[0]);     // Catch: Throwable -> L19
        this.A02.put(value);     // Catch: Throwable -> L19
        return null;
    L18:
        this.A02.put(null);     // Catch: Throwable -> L19
        goto L21
    }
}
