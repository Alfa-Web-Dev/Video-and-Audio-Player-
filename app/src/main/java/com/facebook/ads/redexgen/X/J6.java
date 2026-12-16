package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class J6 {
    public static byte[] A02;
    public final Intent A00;
    public final Bundle A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 55);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{103, 104, 98, 116, 105, 111, 98, 126, 40, 100, 116, 105, 113, 117, 99, 116, 40, 101, 115, 117, 114, 105, 107, 114, 103, 100, 117, 40, 99, 126, 114, 116, 103, 40, 66, 79, 85, 71, 68, 74, 67, 89, 68, 71, 69, 77, 65, 84, 73, 83, 72, 66, 89, 79, 72, 82, 67, 84, 71, 69, 82, 79, 73, 72};
    }

    public J6(Intent r3, Bundle r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public static boolean A02(Intent r3) {
        return !r3.getBooleanExtra(A00(0, 64, 49), false);
    }

    public final boolean A03(Activity r4, Uri r5) {
        this.A00.setData(r5);
        r4.startActivityForResult(this.A00, 94532, this.A01);     // Catch: ActivityNotFoundException -> L5
        return true;
    L5:
        return false;
    }
}
