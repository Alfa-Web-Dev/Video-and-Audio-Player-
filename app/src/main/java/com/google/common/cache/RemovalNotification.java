package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractMap;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class RemovalNotification<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RemovalCause f36051a;

    private RemovalNotification(Object r3, Object r4, RemovalCause r5) {
        super(r3, r4);
        this.f36051a = (RemovalCause) Preconditions.t(r5);
    }

    public static RemovalNotification a(Object r3, Object r4, RemovalCause r5) {
        return new RemovalNotification(r3, r4, r5);
    }
}
