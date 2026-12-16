package org.junit.internal.runners.model;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReflectiveCallable {
    public ReflectiveCallable() {
    }

    public Object a() {
        return b();
    L4:
        e = move-exception;
        throw e.getTargetException();
    }

    protected abstract Object b();
}
