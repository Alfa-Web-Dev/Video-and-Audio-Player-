package com.facebook.ads.redexgen.X;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC07559m<E> extends AbstractC1305Vm<E> {
    public static byte[] A03;
    public static String[] A04;
    public int A00;
    public boolean A01;
    public Object[] A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_BAD_SSL_CLIENT_AUTH_CERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{66, 71, 66, 77, 66, 58, 69, 28, 58, 73, 58, 60, 66, 77, 82};
    }

    static {
        A04 = new String[]{"5WA4o", "kLEm7uQrw7wXVeOTBlB901JKynqSVQKC", "92QNMMwB5tdcBroQcmhj13poNxwhGWqK", "4qtFDuytyeSziXURfqWjdFmUvI8NTbm7", "H6nlSewXnv5VCNeVwKxgWQjoP0FQ2GNY", "80AOtROsDD", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "eyu6VUc1NfxvoYaLMC3xI4ViJIkpz0xI"};
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9m != com.google.common.collect.ImmutableCollection$ArrayBasedBuilder<E> */
    public AbstractC07559m(int initialCapacity) {
        AbstractC1316Vz.A00(initialCapacity, A00(0, 15, 100));
        this.A02 = new Object[initialCapacity];
        this.A00 = 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9m != com.google.common.collect.ImmutableCollection$ArrayBasedBuilder<E> */
    private void A02(int newElements) {
        Object[] r3 = this.A02;
        int r4 = AbstractC1305Vm.A03(r3.length, this.A00 + newElements);
        if (r4 > r3.length) goto L8;
        boolean r5 = this.A01;
        int newCapacity = A04[3].charAt(24);
        if (newCapacity == 66) goto L11;
        A04[5] = "Z8cvLeIpo1";
        if (r5 == true) goto L8;
        return;
    L11:
        throw new RuntimeException();
    L8:
        Object[] contents = this.A02;
        this.A02 = Arrays.copyOf(contents, r4);
        this.A01 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9m != com.google.common.collect.ImmutableCollection$ArrayBasedBuilder<E> */
    public AbstractC07559m<E> A03(E element) {
        WZ.A04(element);
        A02(1);
        Object[] r3 = this.A02;
        int r4 = this.A00;
        this.A00 = r4 + 1;
        r3[r4] = element;
        return this;
    }
}
