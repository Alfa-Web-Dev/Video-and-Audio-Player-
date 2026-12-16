package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2i, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C2i {
    public static byte[] A01;
    public static String[] A02;
    public InterfaceC05892j A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 75);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        if (A02[4].charAt(25) != 'I') goto L5;
        A02[4] = "aB5IQswNDeQrinuF69zlZiT0LIjC4Anl";
        A01 = new byte[]{8, 27, 23, 41, 34, 33, 27, 32, 38, -2, 27, 24, 23, 21, 43, 21, 30, 23, -11, 33, 32, 38, 36, 33, 30, 30, 23, 36, -32, 37, 38, 19, 36, 38, 5, 21, 19, 32, -78, -59, -63, -45, -52, -53, -59, -54, -48, -88, -59, -62, -63, -65, -43, -65, -56, -63, -97, -53, -54, -48, -50, -53, -56, -56, -63, -50, -118, -49, -48, -53, -52, -81, -65, -67, -54};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"fbJZDruusr1r1ap", "K5pFJLc0dCE9hZa85uzgmQiRrPtoJfua", "FJelQoOdCs3YKhyd5FpIgqPUOMoiTrys", "PFy8N3xOTfc9qwZF2GiqcDtMHaON3zMI", "vV0e40TZvFhyRkNzV7GeEhVfGIfjztVM", "huecsYumwoqBHh4eLfJjz", "lFluhjrJnQkdQB9rQytU5L5djmFC242x", "dUhcMBg3SY8juvkeQQi8B85Avgd7ZzpC"};
        A01();
    }

    public C2i() {
    }

    public final void A03() {
        C2P.A01.A02(A00(0, 38, 103));
        InterfaceC05892j localOnLifecycleEventListener = this.A00;     // Catch: Throwable -> L7
        if (localOnLifecycleEventListener == null) goto L11;
        localOnLifecycleEventListener.onStart();     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A04() {
        C2P.A01.A02(A00(38, 37, 17));
        InterfaceC05892j localOnLifecycleEventListener = this.A00;     // Catch: Throwable -> L7
        if (localOnLifecycleEventListener == null) goto L11;
        localOnLifecycleEventListener.onStop();     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void A05(InterfaceC05892j r3) {
        this.A00 = r3;
    }
}
