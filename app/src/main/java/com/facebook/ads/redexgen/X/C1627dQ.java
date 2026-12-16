package com.facebook.ads.redexgen.X;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1627dQ implements Comparator<File> {
    public C1627dQ() {
    }

    public /* synthetic */ C1627dQ(C1626dP r3) {
        this();
    }

    private int A00(long r3, long r4) {
        if (r3 >= r4) goto L7;
        return -1;
    L7:
        if (r3 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    private final int A01(File r5, File r6) {
        return A00(r5.lastModified(), r6.lastModified());
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(File r3, File r4) {
        return A01(r3, r4);
    }
}
