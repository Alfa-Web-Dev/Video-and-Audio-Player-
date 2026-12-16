package dagger.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class DelegateFactory<T> implements Factory<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Provider f81600a;

    @Override // javax.inject.Provider
    public Object get() {
        Provider r3 = this.f81600a;
        if (r3 == null) goto L7;
        return r3.get();
    L7:
        throw new IllegalStateException();
    }
}
