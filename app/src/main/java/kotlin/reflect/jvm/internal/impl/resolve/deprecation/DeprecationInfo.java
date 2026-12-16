package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    public DeprecationInfo() {
    }

    public int a(DeprecationInfo r3) {
        Intrinsics.h(r3, "other");
        int r4 = d().compareTo(r3.d());
        if (r4 == 0) goto L5;
    L10:
        return r4;
    L5:
        if (e() == true) goto L10;
        if (r3.e() == false) goto L10;
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(DeprecationInfo r3) {
        return a(r3);
    }

    public abstract DeprecationLevelValue d();

    public abstract boolean e();
}
