package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class W5<T> implements Iterator<T> {
    public static String[] A05;

    @CheckForNull
    public K A00;

    @CheckForNull
    public Collection<V> A01;
    public Iterator<V> A02;
    public final Iterator<Map.Entry<K, Collection<V>>> A03;
    public final /* synthetic */ AbstractC06344e A04;

    public abstract T A00(@ParametricNullness K key, @ParametricNullness V value);

    static {
        A05 = new String[]{"FZ9hK9E418XHHGwnL", "c6", "GBTpjSQBPchyHHEfcP5AiKMdMW", "Cse0xbaG4EUtFytROe6Pp4WD0", "wGwranj", "y1", "ggjoCPGGtGKjIoYpFlVbsxi8H8qXC7ty", "p1XSS7oB5tfod9lOm"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W5 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$Itr<T> */
    public W5(final AbstractC06344e this$0) {
        this.A04 = this$0;
        this.A03 = AbstractC06344e.A07(this$0).entrySet().iterator();
        this.A00 = null;
        this.A01 = null;
        this.A02 = AbstractC1298Vf.A02();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W5 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$Itr<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A03.hasNext() == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A02.hasNext() == true) goto L6;
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W5 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$Itr<T> */
    /* JADX WARN: Type inference failed for: r0v13, types: [K, java.lang.Object] */
    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        if (this.A02.hasNext() == true) goto L5;
        Map.Entry r3 = (Map.Entry) this.A03.next();
        this.A00 = r3.getKey();
        this.A01 = (Collection) r3.getValue();
        this.A02 = this.A01.iterator();
    L5:
        T r4 = A00(VW.A01(this.A00), this.A02.next());
        String[] r5 = A05;
        String r6 = r5[7];
        String r7 = r5[0];
        if (r6.length() != r7.length()) goto L8;
        String[] r8 = A05;
        r8[3] = "y6ObQrsTNoHI93vNJE9NtiPdr";
        r8[2] = "zLyrsYjwcLqrX0l3t5G08NIiCW";
        return r4;
    L8:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W5 != com.google.common.collect.AbstractMapBasedMultimap<K, V>$Itr<T> */
    @Override // java.util.Iterator
    public final void remove() {
        this.A02.remove();
        if (((Collection) Objects.requireNonNull(this.A01)).isEmpty() == false) goto L5;
        this.A03.remove();
    L5:
        AbstractC06344e.A01(this.A04);
    }
}
