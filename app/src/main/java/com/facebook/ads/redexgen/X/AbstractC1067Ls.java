package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.IBinder;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1067Ls {
    public static Method A00;
    public static byte[] A01;
    public static String[] A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE;
        String[] r9 = A02;
        String r10 = r9[2];
        String r11 = r9[0];
        if (r10.length() == r11.length()) goto L9;
        A02[1] = "nYOMXcFf94ybqm7";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A03() {
        A01 = new byte[]{118, 65, 90, 80, 88, 81, 97, 64, 93, 88, 109, 74, 66, 71, 78, 79, 11, 95, 68, 11, 66, 69, 93, 68, 64, 78, 11, 76, 78, 95, 98, 105, 66, 69, 79, 78, 89, 11, 93, 66, 74, 11, 89, 78, 77, 71, 78, 72, 95, 66, 68, 69, 71, 96, 104, 109, 100, 101, 33, 117, 110, 33, 115, 100, 117, 115, 104, 100, 119, 100, 33, 102, 100, 117, 72, 67, 104, 111, 101, 100, 115, 33, 108, 100, 117, 105, 110, 101, 26, 24, 9, 52, 63, 20, 19, 25, 24, 15};
    }

    static {
        A02 = new String[]{"Ew43nY4XtVoC5zlDtkt2ZWcN1dsEGxa", "fn2q5rJwxjNsJISI", "4R0AbhH5RA3TlqK9gDIiy", "VfnXVFOu7PusRmCJEAqAZxiewZgMCJeR", "4q53lVY6OzLtolmL0oLZ86FUrdMd1", "DSFwamS7NgBawa1FfsKE3t3M6ZVZ6", "hwUNrRKyYm9d1FcTsZtGT6Jy3Iu78Lug", "C875yeeqymeyePPFGyiScmxWvDpzbWmg"};
        A03();
    }

    public static IBinder A00(Bundle r3, String r4) {
        if (N1.A02 < 18) goto L7;
        return r3.getBinder(r4);
    L7:
        return A01(r3, r4);
    }

    public static IBinder A01(Bundle r8, String r9) {
        Method r3 = A00;
        String r4 = A02(0, 10, 72);
        if (r3 != null) goto L20;
        Method getIBinder = Bundle.class.getMethod(A02(88, 10, 1), new Class[]{String.class});     // Catch: NoSuchMethodException -> L6
        A00 = getIBinder;     // Catch: NoSuchMethodException -> L6
        Method getIBinder2 = A00;     // Catch: NoSuchMethodException -> L6
        getIBinder2.setAccessible(true);     // Catch: NoSuchMethodException -> L6
        r3 = A00;
    L6:
        e = move-exception;
        MV.A09(r4, A02(52, 36, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE), e);
        return null;
    L20:
        return (IBinder) r3.invoke(r8, new Object[]{r9});
    L11:
        e = move-exception;
        MV.A09(r4, A02(10, 42, 87), e);
        return null;
    }
}
