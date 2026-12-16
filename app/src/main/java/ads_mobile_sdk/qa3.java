package ads_mobile_sdk;

import android.graphics.Point;
import android.graphics.Rect;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qa3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final lz f12943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f12944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pair f12945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Pair f12946i;

    public qa3(int r3, int r4, int r5, int r6, boolean r7, lz r8, Rect r9, Pair r10, Pair r11) {
        Intrinsics.h(r8, "closeButtonPosition");
        Intrinsics.h(r9, "originalAdPosition");
        Intrinsics.h(r10, "activityWindowDimensions");
        Intrinsics.h(r11, "activityVerticalLimits");
        this.f12938a = r3;
        this.f12939b = r4;
        this.f12940c = r5;
        this.f12941d = r6;
        this.f12942e = r7;
        this.f12943f = r8;
        this.f12944g = r9;
        this.f12945h = r10;
        this.f12946i = r11;
    }

    public final Point a() {
        Rect r3 = this.f12944g;
        int r4 = r3.left + this.f12940c;
        int r5 = r3.top + this.f12941d;
        if (this.f12942e == true) goto L16;
        Pair r6 = this.f12946i;
        int r7 = ((Number) r6.d()).intValue();
        int r8 = ((Number) r6.g()).intValue();
        int r9 = ((Number) this.f12945h.d()).intValue();
        if (r4 >= 0) goto L7;
        r4 = 0;
    L10:
        if (r5 >= r7) goto L12;
        r5 = r7;
        goto L16
    L12:
        int r10 = this.f12939b;
        if ((r5 + r10) <= r8) goto L16;
        r5 = r8 - r10;
        goto L16
    L7:
        int r11 = this.f12938a;
        if ((r4 + r11) <= r9) goto L10;
        r4 = r9 - r11;
    L16:
        return new Point(r4, r5);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof qa3) == true) goto L8;
        return false;
    L8:
        qa3 r6 = (qa3) r5;
        if (this.f12938a == r6.f12938a) goto L12;
        return false;
    L12:
        if (this.f12939b == r6.f12939b) goto L15;
        return false;
    L15:
        if (this.f12940c == r6.f12940c) goto L18;
        return false;
    L18:
        if (this.f12941d == r6.f12941d) goto L21;
        return false;
    L21:
        if (this.f12942e == r6.f12942e) goto L24;
        return false;
    L24:
        if (this.f12943f == r6.f12943f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f12944g, r6.f12944g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f12945h, r6.f12945h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f12946i, r6.f12946i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final int hashCode() {
        int r3 = Integer.hashCode(this.f12938a) * 31;
        int r4 = b2.a(this.f12939b, r3, 31);
        int r5 = b2.a(this.f12940c, r4, 31);
        int r6 = b2.a(this.f12941d, r5, 31);
        boolean r7 = this.f12942e;
        ?? r8 = r7;
        if (r7 == false) goto L5;
        r8 = 1;
    L5:
        int r9 = (r6 + r8) * 31;
        int r10 = (this.f12943f.hashCode() + r9) * 31;
        int r11 = (this.f12944g.hashCode() + r10) * 31;
        int r12 = (this.f12945h.hashCode() + r11) * 31;
        return this.f12946i.hashCode() + r12;
    }

    public final String toString() {
        return "ResizeParams(widthDips=" + this.f12938a + ", heightDips=" + this.f12939b + ", offsetXDips=" + this.f12940c + ", offsetYDips=" + this.f12941d + ", allowOffScreen=" + this.f12942e + ", closeButtonPosition=" + this.f12943f + ", originalAdPosition=" + this.f12944g + ", activityWindowDimensions=" + this.f12945h + ", activityVerticalLimits=" + this.f12946i + ")";
    }
}
