package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1331Wq {
    public static String[] A01;
    public final CopyOnWriteArrayList<C1330Wp> A00;

    static {
        A01 = new String[]{"Ilr9gHOH6rJnBZPHccRCHXAqybiAM1RI", "x6pIZ358WfS0lhDCOXxzRJWlcNjzra9k", "4pxQtA", "8VwWJMk84w", "qzCPUrg1bDvNLfbmAuEAp4r0p", "ANtoJo0rT6iy0bD4Wd7Xj1UHyfB8Fh2H", "45yS3SUbCh", "s0DnHkzvGPze"};
    }

    public C1331Wq() {
        this.A00 = new CopyOnWriteArrayList();
    }

    public final void A00(int r4, long r5, long r7) {
        Iterator<C1330Wp> r3 = this.A00.iterator();
        if (r3.hasNext() == false) goto L10;
        r3.next();
        if (A01[7].length() != 12) goto L7;
        A01[7] = "a4enDbv9DREK";
        C1330Wp.A02(null);
        throw null;
    L7:
        throw new RuntimeException();
    }
}
