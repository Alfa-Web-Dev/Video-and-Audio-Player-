package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w21 extends m21 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17238e;

    public w21(int r3, String r4, String r5) {
        super(jn1.f7980e, 0);
        this.f17236c = r3;
        this.f17237d = r4;
        this.f17238e = r5;
    }

    public final String d() {
        return this.f17237d;
    }

    public final int e() {
        return this.f17236c;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w21) == true) goto L8;
        return false;
    L8:
        w21 r6 = (w21) r5;
        if (this.f17236c == r6.f17236c) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f17237d, r6.f17237d) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f17238e, r6.f17238e) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final String f() {
        return this.f17238e;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f17236c) * 31;
        String r4 = this.f17237d;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.f17238e;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "WebError(errorCode=" + this.f17236c + ", description=" + this.f17237d + ", failingUrl=" + this.f17238e + ")";
    }
}
