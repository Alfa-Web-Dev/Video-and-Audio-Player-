package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Function;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class AtomicLongMap<K> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f38087a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.AtomicLongMap$1, reason: invalid class name */
    class AnonymousClass1 implements Function<AtomicLong, Long> {
        public Long a(AtomicLong r3) {
            return Long.valueOf(r3.get());
        }

        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ Long apply(AtomicLong r3) {
            return a(r3);
        }
    }

    public String toString() {
        return this.f38087a.toString();
    }
}
