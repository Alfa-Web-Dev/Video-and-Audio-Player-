package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Optional$1, reason: invalid class name */
    final class AnonymousClass1 implements Iterable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f35409a;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new C01681(this);
        }
    }

    Optional() {
    }

    public abstract Object d();

    public abstract boolean g();
}
