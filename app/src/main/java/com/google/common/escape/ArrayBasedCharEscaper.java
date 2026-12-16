package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ArrayBasedCharEscaper extends CharEscaper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[][] f37247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char f37249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f37250e;

    protected ArrayBasedCharEscaper(Map r3, char r4, char r5) {
        this(ArrayBasedEscaperMap.a(r3), r4, r5);
    }

    @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
    public final String a(String r4) {
        Preconditions.t(r4);
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L21;
        char r5 = r4.charAt(r3);
        if (r5 >= this.f37248c) goto L10;
        if (this.f37247b[r5] == null) goto L10;
    L16:
        return c(r4, r3);
    L10:
        if (r5 > this.f37250e) goto L16;
        if (r5 < this.f37249d) goto L16;
        r3 = r3 + 1;
        goto L4
    L21:
        return r4;
    }

    @Override // com.google.common.escape.CharEscaper
    protected final char[] b(char r3) {
        if (r3 >= this.f37248c) goto L8;
        char[] r4 = this.f37247b[r3];
        if (r4 == null) goto L8;
        return r4;
    L8:
        if (r3 < this.f37249d) goto L14;
        if (r3 > this.f37250e) goto L14;
        return null;
    L14:
        return e(r3);
    }

    protected abstract char[] e(char r3);

    protected ArrayBasedCharEscaper(ArrayBasedEscaperMap r3, char r4, char r5) {
        Preconditions.t(r3);
        char[][] r6 = r3.c();
        this.f37247b = r6;
        this.f37248c = r6.length;
        if (r5 >= r4) goto L5;
        r5 = 0;
        r4 = 65535;
    L5:
        this.f37249d = r4;
        this.f37250e = r5;
    }
}
