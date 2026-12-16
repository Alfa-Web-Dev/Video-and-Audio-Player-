package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [K] */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class W4<K> implements Iterator<K> {
    public static byte[] A03;
    public static String[] A04;

    @CheckForNull
    public Map.Entry<K, Collection<V>> A00;
    public final /* synthetic */ C06374h A01;
    public final /* synthetic */ Iterator A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 2);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        byte[] r3 = {108, 109, 34, 97, 99, 110, 110, 113, 34, 118, 109, 34, 108, 103, 122, 118, 42, 43, 34, 113, 107, 108, 97, 103, 34, 118, 106, 103, 34, 110, 99, 113, 118, 34, 97, 99, 110, 110, 34, 118, 109, 34, 112, 103, 111, 109, 116, 103, 42, 43};
        if (A04[4].length() == 3) goto L7;
        String[] r4 = A04;
        r4[0] = "fvjaigYM";
        r4[1] = "2";
        A03 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"Hv9sdafl", "2", "xAGtF", "1bNO3h1oxqIdlXbL1qMzM", "iESu8QW8sFakzmrGnD", "jHiSfJLuUZZF5CznZDUWbRhEPbHo61Wp", "vFfpqU37NJxtMDJp1vduOhmdNHzaOkms", "X"};
        A01();
    }

    public W4(final C06374h this$1, final Iterator val$entryIterator) {
        this.A02 = val$entryIterator;
        this.A01 = this$1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A02.hasNext();
    }

    @Override // java.util.Iterator
    @ParametricNullness
    public final K next() {
        this.A00 = (Map.Entry) this.A02.next();
        return this.A00.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.A00 == null) goto L7;
        boolean r3 = true;
    L5:
        WZ.A0F(r3, A00(0, 50, 0));
        Collection r4 = (Collection) this.A00.getValue();
        this.A02.remove();
        AbstractC06344e.A03(this.A01.A00, r4.size());
        r4.clear();
        this.A00 = null;
        return;
    L7:
        r3 = false;
        goto L5
    }
}
