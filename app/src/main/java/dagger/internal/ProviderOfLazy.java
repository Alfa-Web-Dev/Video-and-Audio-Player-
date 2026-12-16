package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes6.dex */
public final class ProviderOfLazy<T> implements Provider<Lazy<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f81613a;

    static {
    }

    public Lazy a() {
        return DoubleCheck.b(this.f81613a);
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
