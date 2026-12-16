package dagger.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class Providers {
    public static Provider a(final javax.inject.Provider r3) {
        Preconditions.b(r3);
        if ((r3 instanceof Provider) == false) goto L7;
        return (Provider) r3;
    L7:
        return new AnonymousClass1(r3);
    }
}
