package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class W6<K, V> implements Iterator<Map.Entry<K, Collection<V>>> {
    public static byte[] A03;
    public static String[] A04;

    @CheckForNull
    public Collection<V> A00;
    public final Iterator<Map.Entry<K, Collection<V>>> A01;
    public final /* synthetic */ C07689z A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 83);
        if (A04[6].length() != 8) goto L8;
        A04[0] = "rtYdStCWptzd2rFz40hYv";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{-1, 0, -79, -12, -14, -3, -3, 4, -79, 5, 0, -79, -1, -10, 9, 5, -71, -70, -79, 4, -6, -1, -12, -10, -79, 5, -7, -10, -79, -3, -14, 4, 5, -79, -12, -14, -3, -3, -79, 5, 0, -79, 3, -10, -2, 0, 7, -10, -71, -70};
    }

    static {
        A04 = new String[]{"qnpirAx6MqcwV1MznVPIu", "AxbEXkXYMtquaeTuLy6iRh1o6DhLbVNq", "aCmE6L9wNUQFF0B1nfGpZ", "vdFPNqWog399btLSF5wwWxtStBk8kybP", "ZTqxpCSf9ZeFXCRQw4WiYCHgxS0jSuW6", "4B", "X1MtfOFW", "lo7xs8ZIRE6Gn4ZbSYrRx7P5Tt9BQWC8"};
        A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W6 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap$AsMapIterator */
    public W6(final C07689z this$1) {
        this.A02 = this$1;
        this.A01 = this.A02.A00.entrySet().iterator();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W6 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap$AsMapIterator */
    private final Map.Entry<K, Collection<V>> A01() {
        Map.Entry<K, Collection<V>> r3 = this.A01.next();
        this.A00 = r3.getValue();
        Map.Entry<K, Collection<V>> entry = this.A02.A0A(r3);
        return entry;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W6 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap$AsMapIterator */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A01.hasNext();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W6 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap$AsMapIterator */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W6 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$AsMap$AsMapIterator */
    @Override // java.util.Iterator
    public final void remove() {
        if (this.A00 == null) goto L7;
        boolean r3 = true;
    L5:
        WZ.A0F(r3, A00(0, 50, 62));
        this.A01.remove();
        AbstractC06344e.A03(this.A02.A01, this.A00.size());
        this.A00.clear();
        this.A00 = null;
        return;
    L7:
        r3 = false;
        goto L5
    }
}
