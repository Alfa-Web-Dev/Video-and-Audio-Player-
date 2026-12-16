package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ClassLiteralValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClassId f89721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89722b;

    public ClassLiteralValue(ClassId r3, int r4) {
        Intrinsics.h(r3, "classId");
        this.f89721a = r3;
        this.f89722b = r4;
    }

    public final ClassId a() {
        return this.f89721a;
    }

    public final int b() {
        return this.f89722b;
    }

    public final int c() {
        return this.f89722b;
    }

    public final ClassId d() {
        return this.f89721a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClassLiteralValue) == true) goto L8;
        return false;
    L8:
        ClassLiteralValue r6 = (ClassLiteralValue) r5;
        if (Intrinsics.c(this.f89721a, r6.f89721a) == true) goto L12;
        return false;
    L12:
        if (this.f89722b == r6.f89722b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f89721a.hashCode() * 31) + Integer.hashCode(this.f89722b);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        int r4 = this.f89722b;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3.append("kotlin/Array<");
        r6 = r6 + 1;
        goto L3
    L5:
        r3.append(this.f89721a);
        int r7 = this.f89722b;
    L6:
        if (r5 >= r7) goto L8;
        r3.append(">");
        r5 = r5 + 1;
        goto L6
    L8:
        String r8 = r3.toString();
        Intrinsics.g(r8, "StringBuilder().apply(builderAction).toString()");
        return r8;
    }
}
