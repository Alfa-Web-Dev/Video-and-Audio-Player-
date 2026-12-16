package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
public final class IncompatibleVersionErrorData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f89957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f89958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f89959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f89960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f89961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ClassId f89962f;

    public IncompatibleVersionErrorData(Object r3, Object r4, Object r5, Object r6, String r7, ClassId r8) {
        Intrinsics.h(r7, "filePath");
        Intrinsics.h(r8, "classId");
        this.f89957a = r3;
        this.f89958b = r4;
        this.f89959c = r5;
        this.f89960d = r6;
        this.f89961e = r7;
        this.f89962f = r8;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IncompatibleVersionErrorData) == true) goto L8;
        return false;
    L8:
        IncompatibleVersionErrorData r6 = (IncompatibleVersionErrorData) r5;
        if (Intrinsics.c(this.f89957a, r6.f89957a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f89958b, r6.f89958b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f89959c, r6.f89959c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f89960d, r6.f89960d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f89961e, r6.f89961e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f89962f, r6.f89962f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public int hashCode() {
        Object r3 = this.f89957a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Object r7 = this.f89958b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        Object r10 = this.f89959c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        Object r13 = this.f89960d;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return ((((r12 + r4) * 31) + this.f89961e.hashCode()) * 31) + this.f89962f.hashCode();
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f89957a + ", compilerVersion=" + this.f89958b + ", languageVersion=" + this.f89959c + ", expectedVersion=" + this.f89960d + ", filePath=" + this.f89961e + ", classId=" + this.f89962f + ')';
    }
}
