package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1299Vg extends Enum<EnumC1299Vg> implements Iterator<Object> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1299Vg[] A01 = null;
    public static final EnumC1299Vg A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 97);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-58, -53, -48, -47, -66, -53, -64, -62};
    }

    static {
        A01();
        A02 = new EnumC1299Vg(A00(0, 8, 28), 0);
        A01 = A02();
    }

    public EnumC1299Vg(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static /* synthetic */ EnumC1299Vg[] A02() {
        return new EnumC1299Vg[]{A02};
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1316Vz.A04(false);
    }

    public static EnumC1299Vg valueOf(String name) {
        return (EnumC1299Vg) Enum.valueOf(EnumC1299Vg.class, name);
    }

    public static EnumC1299Vg[] values() {
        return (EnumC1299Vg[]) A01.clone();
    }
}
