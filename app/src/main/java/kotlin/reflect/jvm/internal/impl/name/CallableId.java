package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class CallableId {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Companion f89284e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Name f89285f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FqName f89286g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f89287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f89288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Name f89289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FqName f89290d;

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f89284e = new Companion(null);
        Name r3 = SpecialNames.f89321m;
        f89285f = r3;
        FqName r4 = FqName.k(r3);
        Intrinsics.g(r4, "topLevel(LOCAL_NAME)");
        f89286g = r4;
    }

    public CallableId(FqName r3, FqName r4, Name r5, FqName r6) {
        Intrinsics.h(r3, "packageName");
        Intrinsics.h(r5, "callableName");
        this.f89287a = r3;
        this.f89288b = r4;
        this.f89289c = r5;
        this.f89290d = r6;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CallableId) == true) goto L8;
        return false;
    L8:
        CallableId r6 = (CallableId) r5;
        if (Intrinsics.c(this.f89287a, r6.f89287a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f89288b, r6.f89288b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f89289c, r6.f89289c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f89290d, r6.f89290d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r3 = this.f89287a.hashCode() * 31;
        FqName r4 = this.f89288b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (((r3 + r6) * 31) + this.f89289c.hashCode()) * 31;
        FqName r8 = this.f89290d;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        String r4 = this.f89287a.b();
        Intrinsics.g(r4, "packageName.asString()");
        r3.append(StringsKt.T(r4, '.', '/', false, 4, null));
        r3.append("/");
        FqName r5 = this.f89288b;
        if (r5 == null) goto L5;
        r3.append(r5);
        r3.append(".");
    L5:
        r3.append(this.f89289c);
        String r6 = r3.toString();
        Intrinsics.g(r6, "StringBuilder().apply(builderAction).toString()");
        return r6;
    }

    public /* synthetic */ CallableId(FqName r3, FqName r4, Name r5, FqName r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 8) == 0) goto L5;
        r6 = null;
    L5:
        this(r3, r4, r5, r6);
    }

    public CallableId(FqName r9, Name r10) {
        Intrinsics.h(r9, "packageName");
        Intrinsics.h(r10, "callableName");
        FqName r3 = null;
        FqName r5 = null;
        this(r9, r3, r10, r5, 8, null);
    }
}
