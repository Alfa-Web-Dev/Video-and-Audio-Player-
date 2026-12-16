package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: classes7.dex */
class SingleThreadValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f90195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f90196b;

    SingleThreadValue(Object r3) {
        this.f90195a = r3;
        this.f90196b = Thread.currentThread();
    }

    public Object a() {
        if (b() == false) goto L7;
        return this.f90195a;
    L7:
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        if (this.f90196b != Thread.currentThread()) goto L6;
        return true;
    L6:
        return false;
    }
}
