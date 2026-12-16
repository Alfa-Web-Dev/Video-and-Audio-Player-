package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2b, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2b {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C2b(AbstractC05801h r3) {
        this();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        byte[] r3 = {-7, -9, 6, -44, -13, 5, -9, -43, 1, 0, 6, -9, 10, 6, -70, -64, -64, -64, -69};
        if (A01[5].length() != 18) goto L5;
        A01[6] = "fVQMz";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"DduZffXA7K0ZQeQPuUImCqPPqjB5V8d3", "4HiSCw8wzKtTRjoKHfUVRxFJIEHqnII", "So5fKdRfupm4BsWVXPpB3", "F6GzKtrFQLkcuHFnjPs3fAjAO8UCjJE2", "7VghWjwBwSzDorhocWXjUz2fu2z51rHW", "uNLB6n7UJauVDXofWx", "pY2lX", "MuTYX4lHvN4rapxLqaXbvwI"};
        A03();
    }

    public C2b() {
    }

    private final Activity A00(Context r5) {
    L3:
        if ((r5 instanceof ContextWrapper) == false) goto L14;
        if ((r5 instanceof Activity) == true) goto L6;
        r5 = ((ContextWrapper) r5).getBaseContext();
        C1g.A08(r5, A02(0, 19, 80));
        goto L3
    L6:
        Activity r6 = (Activity) r5;
        if (A01[5].length() != 18) goto L9;
        A01[6] = "MjPXH";
        return r6;
    L9:
        throw new RuntimeException();
    L14:
        if (A01[0].charAt(22) == 'Y') goto L18;
        String[] r3 = A01;
        r3[1] = "PfZvvewQNm1JY2YuwiJRzNzfQskT4Nk";
        r3[7] = "TU26JCwkylDDlfCJVfxggYn";
        return null;
    L18:
        throw new RuntimeException();
    }

    public static final /* synthetic */ Activity A01(C2b r3, Context r4) {
        return r3.A00(r4);
    }
}
