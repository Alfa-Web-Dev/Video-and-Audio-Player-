package dagger.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleCheck<T> implements Provider<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f81618c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider f81619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f81620b;

    static {
        f81618c = new Object();
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object r3 = this.f81620b;
        if (r3 != f81618c) goto L10;
        Provider r4 = this.f81619a;
        if (r4 == null) goto L7;
        Object r5 = r4.get();
        this.f81620b = r5;
        this.f81619a = null;
        return r5;
    L7:
        return this.f81620b;
    L10:
        return r3;
    }
}
