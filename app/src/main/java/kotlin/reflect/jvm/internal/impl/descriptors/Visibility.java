package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Visibility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f87439b;

    protected Visibility(String r3, boolean r4) {
        Intrinsics.h(r3, "name");
        this.f87438a = r3;
        this.f87439b = r4;
    }

    public Integer a(Visibility r3) {
        Intrinsics.h(r3, "visibility");
        return Visibilities.f87426a.a(this, r3);
    }

    public String b() {
        return this.f87438a;
    }

    public final boolean c() {
        return this.f87439b;
    }

    public Visibility d() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
