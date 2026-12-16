package com.facebook.ads.redexgen.X;

import androidx.media3.common.C;
import com.facebook.ads.redexgen.X.AbstractC1229Sl;
import com.facebook.ads.redexgen.X.C1116Nq;
import com.facebook.ads.redexgen.X.C1233Sp;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1228Sk<I extends C1233Sp, O extends AbstractC1229Sl, E extends C1116Nq> implements InterfaceC1115Np<I, O, E> {
    public static byte[] A0D;
    public static String[] A0E;
    public int A00;
    public int A01;
    public int A02;
    public E A03;
    public I A04;
    public boolean A05;
    public boolean A06;
    public final Object A07;
    public final Thread A08;
    public final ArrayDeque<I> A09;
    public final ArrayDeque<O> A0A;
    public final I[] A0B;
    public final O[] A0C;

    public static String A0O(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0D, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 33);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0S() {
        A0D = new byte[]{99, 94, 73, 118, 74, 71, 95, 67, 84, 28, 117, 79, 75, 86, 74, 67, 98, 67, 69, 73, 66, 67, 84};
    }

    public abstract E A0Y(I r3, O r4, boolean r5);

    public abstract E A0Z(Throwable r3);

    public abstract I A0a();

    public abstract O A0c();

    static {
        A0E = new String[]{"LiMbrZrxgqvrqbbhcxFecVRDGQl0hH56", "CXrJ7Nl2e7W2f6ed8jTwq1UpPKm31Gts", "W1", "bvJgcWNcgq6CFCJh7KPx29P1dH9QLRq7", "MIZEPeQYvyhWZ9LkvvGzioGy", "pettZvx6n2KjMYwnuigGERh0", "aKaVpTy2g7yxz9M5kZakEXjMZxRMe38K", "UhI0y1JQsaMMJodinZvSJKL8t5OGrxZk"};
        A0S();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    public AbstractC1228Sk(I[] r4, O[] r5) {
        this.A07 = new Object();
        this.A09 = new ArrayDeque();
        this.A0A = new ArrayDeque();
        this.A0B = r4;
        this.A00 = r4.length;
        int r3 = 0;
    L4:
        if (r3 >= this.A00) goto L6;
        ((I[]) this.A0B)[r3] = A0a();
        r3 = r3 + 1;
        goto L4
    L6:
        this.A0C = r5;
        this.A01 = r5.length;
        int r6 = 0;
    L8:
        if (r6 >= this.A01) goto L10;
        ((O[]) this.A0C)[r6] = A0c();
        r6 = r6 + 1;
        goto L8
    L10:
        this.A08 = new C1120Nu(this, A0O(0, 23, 7));
        this.A08.start();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private final I A0N() throws C1116Nq {
        Object r3 = this.A07;
        monitor-enter(r3);
        A0Q();     // Catch: Throwable -> L15
        if (this.A04 != null) goto L7;
        boolean r4 = true;
    L8:
        AbstractC1062Ln.A08(r4);     // Catch: Throwable -> L15
        if (this.A00 != 0) goto L11;
        I r5 = null;
    L12:
        this.A04 = r5;     // Catch: Throwable -> L15
        I r6 = this.A04;     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        return r6;
    L11:
        I[] r7 = this.A0B;     // Catch: Throwable -> L15
        int r8 = this.A00 - 1;     // Catch: Throwable -> L15
        this.A00 = r8;     // Catch: Throwable -> L15
        r5 = r7[r8];     // Catch: Throwable -> L15
        goto L12
    L7:
        r4 = false;
    L15:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0P() {
        if (A0W() == false) goto L6;
        this.A07.notify();
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0Q() throws C1116Nq {
        E exception = this.A03;
        if (exception != null) goto L5;
        return;
    L5:
        throw exception;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0R() {
    L9:
        if (A0X() == true) goto L9;
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0T(I inputBuffer) {
        inputBuffer.A0A();
        I[] r3 = this.A0B;
        int r4 = this.A00;
        this.A00 = r4 + 1;
        r3[r4] = inputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private void A0U(O outputBuffer) {
        outputBuffer.A0A();
        O[] r3 = this.A0C;
        int r4 = this.A01;
        this.A01 = r4 + 1;
        r3[r4] = outputBuffer;
    }

    public static /* synthetic */ void A0V(AbstractC1228Sk r3) {
        r3.A0R();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private boolean A0W() {
        if (this.A09.isEmpty() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A01 <= 0) goto L8;
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    private boolean A0X() throws InterruptedException {
        Object r6 = this.A07;
        monitor-enter(r6);
    L63:
    L56:
        th = move-exception;
        throw th;
    L5:
        if (this.A06 == true) goto L10;
        if (A0W() == true) goto L10;
        this.A07.wait();     // Catch: Throwable -> L56
    L10:
        if (this.A06 == false) goto L13;
        monitor-exit(r6);     // Catch: Throwable -> L56
        return false;
    L13:
        I r3 = this.A09.removeFirst();     // Catch: Throwable -> L56
        O[] r4 = this.A0C;     // Catch: Throwable -> L56
        int r5 = this.A01 - 1;     // Catch: Throwable -> L56
        this.A01 = r5;     // Catch: Throwable -> L56
        O r7 = r4[r5];     // Catch: Throwable -> L56
        boolean r8 = this.A05;     // Catch: Throwable -> L56
        this.A05 = false;     // Catch: Throwable -> L56
        monitor-exit(r6);     // Catch: Throwable -> L56
        if (r3.A05() == false) goto L22;
        r7.A00(4);
    L18:
        Object r9 = this.A07;
        monitor-enter(r9);
    L47:
        th = move-exception;
        throw th;
    L37:
        if (this.A05 == false) goto L43;
        r7.A0B();     // Catch: Throwable -> L47
    L39:
        A0T(r3);     // Catch: Throwable -> L47
        monitor-exit(r9);     // Catch: Throwable -> L47
        return true;
    L43:
        if (r7.A04() == false) goto L45;
        this.A02++;     // Catch: Throwable -> L47
        r7.A0B();     // Catch: Throwable -> L47
        goto L39
    L45:
        r7.A00 = this.A02;     // Catch: Throwable -> L47
        this.A02 = 0;     // Catch: Throwable -> L47
        this.A0A.addLast(r7);     // Catch: Throwable -> L47
        goto L39
    L22:
        if (r3.A04() == false) goto L25;
        r7.A00(Integer.MIN_VALUE);
    L25:
        if (r3.A06() == false) goto L64;
        r7.A00(C.BUFFER_FLAG_FIRST_SAMPLE);
    L64:
        E r10 = (E) A0Y(r3, r7, r8);
    L32:
        if (r10 == null) goto L18;
        Object r11 = this.A07;
        monitor-enter(r11);
        this.A03 = r10;     // Catch: Throwable -> L53
        monitor-exit(r11);     // Catch: Throwable -> L53
        return false;
    L53:
        th = move-exception;
        throw th;
    L28:
        e = move-exception;
        r10 = (E) A0Z(e);
    L30:
        e = move-exception;
        r10 = (E) A0Z(e);
        goto L32
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    public final O A0b() throws C1116Nq {
        Object r3 = this.A07;
        monitor-enter(r3);
        A0Q();     // Catch: Throwable -> L12
        if (this.A0A.isEmpty() == false) goto L9;
        monitor-exit(r3);     // Catch: Throwable -> L12
        return null;
    L9:
        O r4 = this.A0A.removeFirst();     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return r4;
    L12:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    public final void A0d(int r6) {
        int r4 = 0;
        if (this.A00 != this.A0B.length) goto L10;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        I[] r5 = this.A0B;
        String[] r7 = A0E;
        String r8 = r7[7];
        String r9 = r7[3];
        if (r8.charAt(15) == r9.charAt(15)) goto L13;
        String[] r10 = A0E;
        r10[7] = "G5wcfQu8CQyAgdnQ0nJ39YTIdqDVR8Fl";
        r10[3] = "yfiizmEB7eKXM6IZdGu4FnKopr0Pba24";
        int r11 = r5.length;
    L8:
        if (r4 >= r11) goto L11;
        r5[r4].A0C(r6);
        r4 = r4 + 1;
        goto L8
    L11:
        return;
    L13:
        throw new RuntimeException();
    L10:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    public final void A0e(I inputBuffer) throws C1116Nq {
        Object r3 = this.A07;
        monitor-enter(r3);
        A0Q();     // Catch: Throwable -> L11
        if (inputBuffer != this.A04) goto L7;
        boolean r4 = true;
    L8:
        AbstractC1062Ln.A07(r4);     // Catch: Throwable -> L11
        this.A09.addLast(inputBuffer);     // Catch: Throwable -> L11
        A0P();     // Catch: Throwable -> L11
        this.A04 = null;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L7:
        r4 = false;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    public void A0f(O outputBuffer) {
        Object r3 = this.A07;
        monitor-enter(r3);
        A0U(outputBuffer);     // Catch: Throwable -> L7
        A0P();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1115Np
    public final /* bridge */ /* synthetic */ Object A6Q() throws C1116Nq {
        return A0N();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1115Np
    public final /* bridge */ /* synthetic */ Object A6S() throws C1116Nq {
        return A0b();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1115Np
    public final /* bridge */ /* synthetic */ void AIX(Object r3) throws C1116Nq {
        A0e((C1233Sp) r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1115Np
    public final void AIq() {
        Object r3 = this.A07;
        monitor-enter(r3);
        this.A06 = true;     // Catch: Throwable -> L10
        this.A07.notify();     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        this.A08.join();     // Catch: InterruptedException -> L8
        return;
    L8:
        Thread.currentThread().interrupt();
        return;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Sk != com.facebook.ads.androidx.media3.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Sp, O extends com.facebook.ads.redexgen.X.Sl, E extends com.facebook.ads.redexgen.X.Nq> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1115Np
    public final void flush() {
        Object r3 = this.A07;
        monitor-enter(r3);
        this.A05 = true;     // Catch: Throwable -> L16
        this.A02 = 0;     // Catch: Throwable -> L16
        if (this.A04 == null) goto L9;
        A0T(this.A04);     // Catch: Throwable -> L16
        this.A04 = null;     // Catch: Throwable -> L16
    L9:
        if (this.A09.isEmpty() == true) goto L12;
        A0T(this.A09.removeFirst());     // Catch: Throwable -> L16
    L12:
        if (this.A0A.isEmpty() == true) goto L14;
        this.A0A.removeFirst().A0B();     // Catch: Throwable -> L16
        goto L12
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
