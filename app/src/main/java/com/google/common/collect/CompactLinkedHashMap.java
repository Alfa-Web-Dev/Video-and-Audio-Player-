package com.google.common.collect;

import androidx.media3.muxer.MuxerUtil;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    transient long[] f36242k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient int f36243l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient int f36244m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f36245n;

    CompactLinkedHashMap() {
        this(3);
    }

    public static CompactLinkedHashMap d0() {
        return new CompactLinkedHashMap();
    }

    public static CompactLinkedHashMap e0(int r3) {
        return new CompactLinkedHashMap(r3);
    }

    private int f0(int r3) {
        return ((int) (g0(r3) >>> 32)) - 1;
    }

    private long g0(int r4) {
        return h0()[r4];
    }

    private long[] h0() {
        long[] r3 = this.f36242k;
        Objects.requireNonNull(r3);
        return r3;
    }

    private void i0(int r3, long r4) {
        h0()[r3] = r4;
    }

    private void j0(int r5, int r6) {
        i0(r5, (g0(r5) & MuxerUtil.UNSIGNED_INT_MAX_VALUE) | (((long) (r6 + 1)) << 32));
    }

    private void k0(int r3, int r4) {
        if (r3 != (-2)) goto L5;
        this.f36243l = r4;
    L6:
        if (r4 != (-2)) goto L9;
        this.f36244m = r3;
        return;
    L9:
        j0(r4, r3);
        return;
    L5:
        l0(r3, r4);
        goto L6
    }

    private void l0(int r7, int r8) {
        i0(r7, (g0(r7) & (-4294967296L)) | (((long) (r8 + 1)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE));
    }

    @Override // com.google.common.collect.CompactHashMap
    int C() {
        return this.f36243l;
    }

    @Override // com.google.common.collect.CompactHashMap
    int D(int r3) {
        return ((int) g0(r3)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    void H(int r3) {
        super.H(r3);
        this.f36243l = -2;
        this.f36244m = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    void I(int r3, Object r4, Object r5, int r6, int r7) {
        super.I(r3, r4, r5, r6, r7);
        k0(this.f36244m, r3);
        k0(r3, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    void M(int r3, int r4) {
        int r5 = size() - 1;
        super.M(r3, r4);
        k0(f0(r3), D(r3));
        if (r3 >= r5) goto L5;
        k0(f0(r5), r3);
        k0(r3, D(r5));
    L5:
        i0(r5, 0);
    }

    @Override // com.google.common.collect.CompactHashMap
    void T(int r3) {
        super.T(r3);
        this.f36242k = Arrays.copyOf(h0(), r3);
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (N() == false) goto L5;
        return;
    L5:
        this.f36243l = -2;
        this.f36244m = -2;
        long[] r3 = this.f36242k;
        if (r3 == null) goto L8;
        Arrays.fill(r3, 0, size(), 0);
    L8:
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    void p(int r3) {
        if (this.f36245n == false) goto L6;
        k0(f0(r3), D(r3));
        k0(this.f36244m, r3);
        k0(r3, -2);
        F();
        return;
    }

    @Override // com.google.common.collect.CompactHashMap
    int q(int r3, int r4) {
        if (r3 < size()) goto L5;
        return r4;
    L5:
        return r3;
    }

    @Override // com.google.common.collect.CompactHashMap
    int r() {
        int r3 = super.r();
        this.f36242k = new long[r3];
        return r3;
    }

    @Override // com.google.common.collect.CompactHashMap
    Map s() {
        Map r3 = super.s();
        this.f36242k = null;
        return r3;
    }

    @Override // com.google.common.collect.CompactHashMap
    Map v(int r4) {
        return new LinkedHashMap(r4, 1.0f, this.f36245n);
    }

    CompactLinkedHashMap(int r3) {
        this(r3, false);
    }

    CompactLinkedHashMap(int r3, boolean r4) {
        super(r3);
        this.f36245n = r4;
    }
}
