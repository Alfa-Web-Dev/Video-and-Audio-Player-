package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ne extends oe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gg f10771a;

    public ne(gg r3) {
        Intrinsics.h(r3, "adapterProxy");
        super(0);
        this.f10771a = r3;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ne) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f10771a, ((ne) r4).f10771a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f10771a.hashCode();
    }

    public final String toString() {
        return "Success(adapterProxy=" + this.f10771a + ")";
    }
}
