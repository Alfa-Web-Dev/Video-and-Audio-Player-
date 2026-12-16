package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class lc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f9278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f9279c;

    public lc1(Integer r3, Integer r4, Integer r5) {
        this.f9277a = r3;
        this.f9278b = r4;
        this.f9279c = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof lc1) == true) goto L8;
        return false;
    L8:
        lc1 r6 = (lc1) r5;
        if (Intrinsics.c(this.f9277a, r6.f9277a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f9278b, r6.f9278b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f9279c, r6.f9279c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        Integer r3 = this.f9277a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Integer r7 = this.f9278b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Integer r10 = this.f9279c;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "ImpressionSequences(impressionSequence=" + this.f9277a + ", formatImpressionSequence=" + this.f9278b + ", slotFormatImpressionSequence=" + this.f9279c + ")";
    }
}
