package com.google.common.collect;

import androidx.media3.muxer.MuxerUtil;
import com.google.common.annotations.GwtCompatible;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class ObjectCountLinkedHashMap<K> extends ObjectCountHashMap<K> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient long[] f36926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f36927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f36928k;

    ObjectCountLinkedHashMap(int r3) {
        this(r3, 1.0f);
    }

    private int E(int r4) {
        return (int) (this.f36926i[r4] >>> 32);
    }

    private int F(int r4) {
        return (int) this.f36926i[r4];
    }

    private void G(int r6, int r7) {
        long[] r3 = this.f36926i;
        r3[r6] = (r3[r6] & MuxerUtil.UNSIGNED_INT_MAX_VALUE) | (((long) r7) << 32);
    }

    private void H(int r3, int r4) {
        if (r3 != (-2)) goto L5;
        this.f36927j = r4;
    L6:
        if (r4 != (-2)) goto L9;
        this.f36928k = r3;
        return;
    L9:
        G(r4, r3);
        return;
    L5:
        I(r3, r4);
        goto L6
    }

    private void I(int r8, int r9) {
        long[] r3 = this.f36926i;
        r3[r8] = (r3[r8] & (-4294967296L)) | (((long) r9) & MuxerUtil.UNSIGNED_INT_MAX_VALUE);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    public void a() {
        super.a();
        this.f36927j = -2;
        this.f36928k = -2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int e() {
        int r3 = this.f36927j;
        if (r3 != (-2)) goto L6;
        return -1;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void n(int r3, float r4) {
        super.n(r3, r4);
        this.f36927j = -2;
        this.f36928k = -2;
        long[] r5 = new long[r3];
        this.f36926i = r5;
        Arrays.fill(r5, -1);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void o(int r3, Object r4, int r5, int r6) {
        super.o(r3, r4, r5, r6);
        H(this.f36928k, r3);
        H(r3, -2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void p(int r4) {
        int r3 = C() - 1;
        H(E(r4), F(r4));
        if (r4 >= r3) goto L5;
        H(E(r3), r4);
        H(r4, F(r3));
    L5:
        super.p(r4);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int s(int r3) {
        int r4 = F(r3);
        if (r4 != (-2)) goto L6;
        return -1;
    L6:
        return r4;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    int t(int r3, int r4) {
        if (r3 != C()) goto L5;
        return r4;
    L5:
        return r3;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    void y(int r5) {
        super.y(r5);
        long[] r3 = this.f36926i;
        int r4 = r3.length;
        long[] r6 = Arrays.copyOf(r3, r5);
        this.f36926i = r6;
        Arrays.fill(r6, r4, r5, -1);
    }

    ObjectCountLinkedHashMap(int r3, float r4) {
        super(r3, r4);
    }
}
