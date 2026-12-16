package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SettableFuture<V> extends AbstractFuture.TrustedFuture<V> {
    private SettableFuture() {
    }

    public static SettableFuture F() {
        return new SettableFuture();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean B(Object r3) {
        return super.B(r3);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean C(Throwable r3) {
        return super.C(r3);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean D(ListenableFuture r3) {
        return super.D(r3);
    }
}
