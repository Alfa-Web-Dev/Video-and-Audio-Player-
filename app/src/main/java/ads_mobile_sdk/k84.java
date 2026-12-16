package ads_mobile_sdk;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k84 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m84 f8439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f8442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f8444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f8445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f8447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f8449k;

    public k84(m84 r3, boolean r4, int r5, Rect r6, boolean r7, Rect r8, Rect r9, boolean r10, Rect r11, boolean r12, Rect r13) {
        Intrinsics.h(r3, "viewabilityUpdateEvent");
        Intrinsics.h(r6, "adPosition");
        Intrinsics.h(r8, "screenPosition");
        Intrinsics.h(r9, "globalVisibleBox");
        Intrinsics.h(r11, "localVisibleBox");
        Intrinsics.h(r13, "hitRect");
        this.f8439a = r3;
        this.f8440b = r4;
        this.f8441c = r5;
        this.f8442d = r6;
        this.f8443e = r7;
        this.f8444f = r8;
        this.f8445g = r9;
        this.f8446h = r10;
        this.f8447i = r11;
        this.f8448j = r12;
        this.f8449k = r13;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k84) == true) goto L8;
        return false;
    L8:
        k84 r6 = (k84) r5;
        if (this.f8439a == r6.f8439a) goto L12;
        return false;
    L12:
        if (this.f8440b == r6.f8440b) goto L15;
        return false;
    L15:
        if (this.f8441c == r6.f8441c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f8442d, r6.f8442d) == true) goto L21;
        return false;
    L21:
        if (this.f8443e == r6.f8443e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f8444f, r6.f8444f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f8445g, r6.f8445g) == true) goto L30;
        return false;
    L30:
        if (this.f8446h == r6.f8446h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f8447i, r6.f8447i) == true) goto L36;
        return false;
    L36:
        if (this.f8448j == r6.f8448j) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f8449k, r6.f8449k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = this.f8439a.hashCode() * 31;
        boolean r4 = this.f8440b;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (this.f8442d.hashCode() + b2.a(this.f8441c, (r3 + r6) * 31, 31)) * 31;
        boolean r8 = this.f8443e;
        ?? r9 = r8;
        if (r8 == false) goto L8;
        r9 = 1;
    L8:
        int r10 = (this.f8445g.hashCode() + ((this.f8444f.hashCode() + ((r7 + r9) * 31)) * 31)) * 31;
        boolean r11 = this.f8446h;
        ?? r12 = r11;
        if (r11 == false) goto L11;
        r12 = 1;
    L11:
        int r13 = (this.f8447i.hashCode() + ((r10 + r12) * 31)) * 31;
        boolean r14 = this.f8448j;
        if (r14 == true) goto L16;
        r5 = r14;
    L16:
        return this.f8449k.hashCode() + ((r13 + r5) * 31);
    }

    public final String toString() {
        return "ViewabilityEvent(viewabilityUpdateEvent=" + this.f8439a + ", isVisible=" + this.f8440b + ", windowVisibility=" + this.f8441c + ", adPosition=" + this.f8442d + ", isAttachedToWindow=" + this.f8443e + ", screenPosition=" + this.f8444f + ", globalVisibleBox=" + this.f8445g + ", globalVisibleBoxVisible=" + this.f8446h + ", localVisibleBox=" + this.f8447i + ", localVisibleBoxVisible=" + this.f8448j + ", hitRect=" + this.f8449k + ")";
    }
}
