package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1204Rm implements U3 {
    public static byte[] A08;
    public static String[] A09;
    public U2 A00;
    public final LS A01;
    public final NX A02;
    public final C07317x A03;
    public final C1688eQ A04;
    public final Executor A05;
    public volatile AbstractRunnableFutureC1087Mn<Void, IOException> A06;
    public volatile boolean A07;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A08, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A09[4].charAt(15) == 'I') goto L9;
        A09[6] = "Slz5Tcujx1hXAiSUBd8t0Pptghtdi2To";
        r7[r8] = (byte) ((r3 ^ r6) ^ 1);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A08 = new byte[]{57, 60, 60, 72, 74, 87, 91, 93, 93, 92, 87, 64, 72, 74, 83, 64};
    }

    public static /* synthetic */ void A04(C1204Rm r3, long r4, long r5, long r6) {
        r3.A03(r4, r5, r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.U3
    public final void A6c(U2 r4) throws IOException, InterruptedException {
        this.A00 = r4;
        if (0 != 0) goto L5;
        boolean r3 = false;
    L7:
        if (r3 == true) goto L33;
    L27:
        th = move-exception;
        ((AbstractRunnableFutureC1087Mn) AbstractC1062Ln.A01(this.A06)).A02();
        if (0 != 0) goto L31;
        throw th;
    L31:
        throw new NullPointerException(A01(10, 6, 36));
    L9:
        if (this.A07 == true) goto L33;
        this.A06 = new C1205Rn(this);     // Catch: Throwable -> L27
        if (0 != 0) goto L20;
        this.A05.execute(this.A06);     // Catch: Throwable -> L27
        this.A06.get();     // Catch: ExecutionException -> L15 Throwable -> L27
        r3 = true;
    L15:
        e = move-exception;
        Throwable r5 = (Throwable) AbstractC1062Ln.A01(e.getCause());     // Catch: Throwable -> L27
        if (0 != 0) goto L7;
        if ((r5 instanceof IOException) == true) goto L26;
        N1.A11(r5);     // Catch: Throwable -> L27
        throw null;     // Catch: Throwable -> L27
    L26:
        throw ((IOException) r5);     // Catch: Throwable -> L27
    L20:
        throw new NullPointerException(A01(3, 7, 57));     // Catch: Throwable -> L27
    L33:
        ((AbstractRunnableFutureC1087Mn) AbstractC1062Ln.A01(this.A06)).A02();
        if (0 != 0) goto L36;
        return;
    L36:
        throw new NullPointerException(A01(10, 6, 36));
    L5:
        throw new NullPointerException(A01(0, 3, 89));
    }

    static {
        A09 = new String[]{"Fuil6XcSvZoh5YEMbQexBfhaYnT", "aKI99LTRdQMjuQIS2y0YE3llhY5iAGor", "RvzI3qPdJuM0Xwf7WGfouIjGnaW1Fm8L", "J9tQuroy9SgA9qN5c5GTV3TEyVpbTCNY", "YKcNpXh8M7GbVkOJPQwPgzjg6nqLI4Dz", "KGrV31SYbiCORkSjiGtYy39LV2I", "84AjlOOCFCJr7F92ZY8I1M2ugPfxieP3", "dgJs6qMmh"};
        A02();
    }

    public C1204Rm(UX r6, MT r7, Executor r8) {
        this.A05 = (Executor) AbstractC1062Ln.A01(r8);
        AbstractC1062Ln.A01(r6.A03);
        this.A02 = new NU().A06(r6.A03.A00).A08(r6.A03.A04).A02(4).A09();
        this.A03 = r7.A07();
        InterfaceC1687eP r4 = new C1206Ro(this);
        this.A04 = new C1688eQ(this.A03, this.A02, null, r4);
        this.A01 = r7.A02();
    }

    public static /* synthetic */ C1688eQ A00(C1204Rm r3) {
        return r3.A04;
    }

    private void A03(long r9, long r11, long r13) {
        if (this.A00 != null) goto L6;
        return;
    L6:
        if (r9 != (-1)) goto L8;
    L9:
        float r7 = -1.0f;
    L10:
        this.A00.AGe(r9, r11, r7);
        return;
    L8:
        if (r9 == 0) goto L9;
        r7 = (r11 * 100.0f) / r9;
        goto L10
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mn != com.facebook.ads.androidx.media3.common.util.RunnableFutureTask<java.lang.Void, java.io.IOException> */
    @Override // com.facebook.ads.redexgen.X.U3
    public final void cancel() {
        this.A07 = true;
        AbstractRunnableFutureC1087Mn<Void, IOException> r3 = this.A06;
        if (r3 == null) goto L6;
        r3.cancel(true);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.U3
    public final void remove() {
        this.A03.A0E().AJm(this.A03.A0F().A5H(this.A02));
    }
}
