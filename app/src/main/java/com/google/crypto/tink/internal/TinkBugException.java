package com.google.crypto.tink.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class TinkBugException extends RuntimeException {

    public interface ThrowingRunnable {
    }

    public interface ThrowingSupplier<T> {
        Object get();
    }

    public TinkBugException(Throwable r3) {
        super(r3);
    }

    public static Object a(ThrowingSupplier r3) {
        return r3.get();
    L4:
        e = move-exception;
        throw new TinkBugException(e);
    }
}
