package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ArrayBasedUnicodeEscaper extends UnicodeEscaper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[][] f37253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char f37257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final char f37258g;

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    public final String a(String r4) {
        Preconditions.t(r4);
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L21;
        char r5 = r4.charAt(r3);
        if (r5 >= this.f37254c) goto L10;
        if (this.f37253b[r5] == null) goto L10;
    L16:
        return d(r4, r3);
    L10:
        if (r5 > this.f37258g) goto L16;
        if (r5 < this.f37257f) goto L16;
        r3 = r3 + 1;
        goto L4
    L21:
        return r4;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    protected final char[] c(int r3) {
        if (r3 >= this.f37254c) goto L8;
        char[] r4 = this.f37253b[r3];
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (r3 < this.f37255d) goto L14;
        if (r3 > this.f37256e) goto L14;
        return null;
    L14:
        return g(r3);
    }

    @Override // com.google.common.escape.UnicodeEscaper
    protected final int f(CharSequence r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L13;
        char r6 = r3.charAt(r4);
        if (r6 >= this.f37254c) goto L8;
        if (this.f37253b[r6] != null) goto L13;
    L8:
        if (r6 > this.f37258g) goto L13;
        if (r6 < this.f37257f) goto L13;
        r4 = r4 + 1;
    L13:
        return r4;
    }

    protected abstract char[] g(int r3);
}
