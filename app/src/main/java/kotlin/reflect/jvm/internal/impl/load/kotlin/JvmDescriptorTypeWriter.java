package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public class JvmDescriptorTypeWriter<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JvmTypeFactory f88465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f88467c;

    public void a() {
    }

    public void b() {
        if (this.f88467c != null) goto L6;
        this.f88466b++;
        return;
    }

    public void c(Object r3) {
        Intrinsics.h(r3, "objectType");
        d(r3);
    }

    protected final void d(Object r5) {
        Intrinsics.h(r5, "type");
        if (this.f88467c == null) goto L5;
        return;
    L5:
        if (this.f88466b <= 0) goto L7;
        r5 = this.f88465a.a(StringsKt.Q("[", this.f88466b) + this.f88465a.e(r5));
    L7:
        this.f88467c = r5;
    }

    public void e(Name r3, Object r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "type");
        d(r4);
    }
}
