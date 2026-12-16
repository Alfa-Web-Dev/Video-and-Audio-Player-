package com.bytedance.sdk.openadsdk.core.mug.nf;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends lej implements Comparable<nf> {
    private final float qam;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mug.nf.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class qam {
        private lej.EnumC0101lej lej;
        private final float nf;
        private final String qam;
        private boolean sh;

        public qam(String r3, float r4) {
            this.lej = lej.EnumC0101lej.qam;
            this.sh = false;
            this.qam = r3;
            this.nf = r4;
        }

        public nf qam() {
            return new nf(this.nf, this.qam, this.lej, Boolean.valueOf(this.sh), null);
        }
    }

    /* synthetic */ nf(float r3, String r4, lej.EnumC0101lej r5, Boolean r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(nf r3) {
        return qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.mug.nf.lej
    public void p_() {
        super.p_();
    }

    public boolean qam(float r3) {
        if (this.qam <= r3) goto L5;
        return false;
    L5:
        if (sh() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        return super.toString();
    }

    private nf(float r3, String r4, lej.EnumC0101lej r5, Boolean r6) {
        super(r4, r5, r6);
        this.qam = r3;
    }

    public int qam(nf r3) {
        if (r3 == null) goto L12;
        float r4 = this.qam;
        float r5 = r3.qam;
        if (r4 <= r5) goto L7;
        return 1;
    L7:
        if (r4 >= r5) goto L10;
        return -1;
    L10:
        return 0;
    L12:
        return 1;
    }
}
