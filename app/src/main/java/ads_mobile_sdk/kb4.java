package ads_mobile_sdk;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class kb4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup.LayoutParams f8497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f8499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f8500d;

    public kb4(ViewGroup.LayoutParams r3, int r4, ViewGroup r5, Context r6) {
        Intrinsics.h(r3, "layoutParams");
        Intrinsics.h(r5, "parent");
        Intrinsics.h(r6, "originalContext");
        this.f8497a = r3;
        this.f8498b = r4;
        this.f8499c = r5;
        this.f8500d = r6;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof kb4) == true) goto L8;
        return false;
    L8:
        kb4 r6 = (kb4) r5;
        if (Intrinsics.c(this.f8497a, r6.f8497a) == true) goto L12;
        return false;
    L12:
        if (this.f8498b == r6.f8498b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f8499c, r6.f8499c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f8500d, r6.f8500d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f8497a.hashCode() * 31;
        int r4 = b2.a(this.f8498b, r3, 31);
        int r5 = (this.f8499c.hashCode() + r4) * 31;
        return this.f8500d.hashCode() + r5;
    }

    public final String toString() {
        return "WebViewParentLayoutInfo(layoutParams=" + this.f8497a + ", index=" + this.f8498b + ", parent=" + this.f8499c + ", originalContext=" + this.f8500d + ")";
    }
}
