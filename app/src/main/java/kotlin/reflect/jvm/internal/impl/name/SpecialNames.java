package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SpecialNames {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SpecialNames f89309a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Name f89310b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f89311c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Name f89312d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Name f89313e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Name f89314f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Name f89315g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Name f89316h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Name f89317i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Name f89318j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Name f89319k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Name f89320l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Name f89321m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Name f89322n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Name f89323o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Name f89324p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Name f89325q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Name f89326r = null;

    static {
        f89309a = new SpecialNames();
        Name r3 = Name.o("<no name provided>");
        Intrinsics.g(r3, "special(\"<no name provided>\")");
        f89310b = r3;
        Name r4 = Name.o("<root package>");
        Intrinsics.g(r4, "special(\"<root package>\")");
        f89311c = r4;
        Name r5 = Name.i("Companion");
        Intrinsics.g(r5, "identifier(\"Companion\")");
        f89312d = r5;
        Name r6 = Name.i("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.g(r6, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
        f89313e = r6;
        Name r7 = Name.o("<anonymous>");
        Intrinsics.g(r7, "special(ANONYMOUS_STRING)");
        f89314f = r7;
        Name r8 = Name.o("<unary>");
        Intrinsics.g(r8, "special(\"<unary>\")");
        f89315g = r8;
        Name r9 = Name.o("<unary-result>");
        Intrinsics.g(r9, "special(\"<unary-result>\")");
        f89316h = r9;
        Name r10 = Name.o("<this>");
        Intrinsics.g(r10, "special(\"<this>\")");
        f89317i = r10;
        Name r11 = Name.o("<init>");
        Intrinsics.g(r11, "special(\"<init>\")");
        f89318j = r11;
        Name r12 = Name.o("<iterator>");
        Intrinsics.g(r12, "special(\"<iterator>\")");
        f89319k = r12;
        Name r13 = Name.o("<destruct>");
        Intrinsics.g(r13, "special(\"<destruct>\")");
        f89320l = r13;
        Name r14 = Name.o("<local>");
        Intrinsics.g(r14, "special(\"<local>\")");
        f89321m = r14;
        Name r15 = Name.o("<unused var>");
        Intrinsics.g(r15, "special(\"<unused var>\")");
        f89322n = r15;
        Name r16 = Name.o("<set-?>");
        Intrinsics.g(r16, "special(\"<set-?>\")");
        f89323o = r16;
        Name r17 = Name.o("<array>");
        Intrinsics.g(r17, "special(\"<array>\")");
        f89324p = r17;
        Name r18 = Name.o("<receiver>");
        Intrinsics.g(r18, "special(\"<receiver>\")");
        f89325q = r18;
        Name r19 = Name.o("<get-entries>");
        Intrinsics.g(r19, "special(\"<get-entries>\")");
        f89326r = r19;
    }

    private SpecialNames() {
    }

    public static final Name b(Name r3) {
        if (r3 == null) goto L7;
        if (r3.k() == true) goto L7;
        return r3;
    L7:
        return f89313e;
    }

    public final boolean a(Name r3) {
        Intrinsics.h(r3, "name");
        String r4 = r3.d();
        Intrinsics.g(r4, "name.asString()");
        if (r4.length() > 0) goto L5;
        return false;
    L5:
        if (r3.k() == true) goto L10;
        return true;
    L10:
        return false;
    }
}
