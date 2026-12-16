package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0O, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C0O<E> extends AbstractC05490a<E> implements RandomAccess {
    public static byte[] A03;
    public int A00;
    public final int A01;
    public final AbstractC05490a<E> A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 57);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{15, 10, 16, 23};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0O(AbstractC05490a<? extends E> r4, int r5, int r6) {
        C1g.A09(r4, A00(0, 4, 90));
        this.A02 = r4;
        this.A01 = r5;
        AbstractC05490a.A02.A05(this.A01, r6, this.A02.size());
        this.A00 = r6 - this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05730y
    public final int A0C() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05490a, java.util.List
    public final E get(int r3) {
        AbstractC05490a.A02.A03(r3, this.A00);
        return this.A02.get(this.A01 + r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC05490a, java.util.List
    public final List<E> subList(int r5, int r6) {
        AbstractC05490a.A02.A05(r5, r6, this.A00);
        return new C0O(this.A02, this.A01 + r5, this.A01 + r6);
    }
}
