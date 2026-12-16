package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class hf4 implements ff4 {
    public hf4() {
    }

    @Override // ads_mobile_sdk.ff4
    public final void a(int[] r3) {
    }

    @Override // ads_mobile_sdk.ff4
    public final byte a(se4 r3, int r4) {
        return r3.a(r4);
    }

    @Override // ads_mobile_sdk.ff4
    public final se4 a(se4 r3, int r4, int r5) {
        if (r4 < 0) goto L14;
        if (r4 > r5) goto L14;
        byte[] r6 = r3.f14438a;
        if (r5 > r6.length) goto L14;
        if (r4 > r5) goto L12;
        if (r5 > r6.length) goto L12;
        return new se4(se4.a(r6, r4, r5 - r4));
    L12:
        throw new IndexOutOfBoundsException();
    L14:
        throw new IndexOutOfBoundsException();
    }
}
