package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Pj {
    public static String[] A02;
    public static final Pj A03 = null;
    public static final Pj A04 = null;
    public static final Pj A05 = null;
    public static final Pj A06 = null;
    public static final Pj A07 = null;
    public final long A00;
    public final long A01;

    static {
        A02 = new String[]{"SLZ5bt2", "TxmLMeH058DekG56M7wy4nR5KMq5pMPh", "eBbdgg1", "qYRnZmHlNNOmdhzPczecuBQTrVXdvPhL", "XHrw677fMneecKWCQwAKaoAXefA0whbX", "TfeBQ6bu34UKNE7Gc9tjiUBuIN8abPgz", "lPJVSIPfqeQvwQkHJHYX1ciyqzvm8k2w", "F39FrC2LczUQ7fzRYqAV4ggGr8hXBi6w"};
        A05 = new Pj(0, 0);
        A03 = new Pj(Long.MAX_VALUE, Long.MAX_VALUE);
        A07 = new Pj(Long.MAX_VALUE, 0);
        A06 = new Pj(0, Long.MAX_VALUE);
        A04 = A05;
    }

    public Pj(long r5, long r7) {
        boolean r3 = true;
        if (r5 < 0) goto L10;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A07(r4);
        if (r7 < 0) goto L9;
    L7:
        AbstractC1062Ln.A07(r3);
        this.A01 = r5;
        this.A00 = r7;
        return;
    L9:
        r3 = false;
        goto L7
    L10:
        r4 = false;
        goto L5
    }

    public final long A00(long minPositionUs, long r16, long r18) {
        if (this.A01 == 0) goto L5;
    L7:
        long r5 = N1.A0V(minPositionUs, this.A01, Long.MIN_VALUE);
        long r3 = N1.A0S(minPositionUs, this.A00, Long.MAX_VALUE);
        boolean r4 = true;
        if (r5 <= r16) goto L10;
    L22:
        boolean r6 = false;
    L13:
        if (r5 <= r18) goto L15;
    L21:
        r4 = false;
    L16:
        if (r6 == false) goto L24;
        if (r4 == false) goto L24;
        long r7 = Math.abs(r16 - minPositionUs);
        long maxPositionUs = Math.abs(r18 - minPositionUs);
        if (r7 > maxPositionUs) goto L23;
        return r16;
    L23:
        return r18;
    L24:
        if (r6 == false) goto L26;
        return r16;
    L26:
        if (r4 == false) goto L28;
        return r18;
    L28:
        return r5;
    L15:
        if (r18 > r3) goto L21;
    L10:
        if (r16 > r3) goto L22;
        r6 = true;
        goto L13
    L5:
        if (this.A00 != 0) goto L7;
        return minPositionUs;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (A02[4].charAt(13) == 'J') goto L19;
        String[] r3 = A02;
        r3[5] = "nyvPka8FxV5magz4P2aOgFXOCbZI4PbG";
        r3[3] = "SXRLMRY4P0Iz3ySZjOtsK8erpvbOKPV5";
        if (r7 != null) goto L10;
    L11:
        return false;
    L10:
        if (getClass() != r7.getClass()) goto L11;
        Pj r8 = (Pj) r7;
        if (this.A01 == r8.A01) goto L15;
    L17:
        return false;
    L15:
        if (this.A00 != r8.A00) goto L17;
        return true;
    L19:
        throw new RuntimeException();
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
