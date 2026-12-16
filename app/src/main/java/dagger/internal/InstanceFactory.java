package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes6.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f81604b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f81605a;

    static {
        f81604b = new InstanceFactory(null);
    }

    private InstanceFactory(Object r3) {
        this.f81605a = r3;
    }

    public static Factory a(Object r3) {
        return new InstanceFactory(Preconditions.c(r3, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f81605a;
    }
}
