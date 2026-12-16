package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ConstantValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f89723a;

    public ConstantValue(Object r3) {
        this.f89723a = r3;
    }

    public abstract KotlinType a(ModuleDescriptor r3);

    public Object b() {
        return this.f89723a;
    }

    public boolean equals(Object r4) {
        if (this == r4) goto L14;
        Object r3 = b();
        Object r5 = null;
        if ((r4 instanceof ConstantValue) == false) goto L6;
        ConstantValue r6 = (ConstantValue) r4;
    L7:
        if (r6 == null) goto L10;
        r5 = r6.b();
    L10:
        if (Intrinsics.c(r3, r5) == true) goto L16;
        return false;
    L16:
        return true;
    L6:
        r6 = null;
        goto L7
    L14:
        return true;
    }

    public int hashCode() {
        Object r3 = b();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.hashCode();
    }

    public String toString() {
        return String.valueOf(b());
    }
}
