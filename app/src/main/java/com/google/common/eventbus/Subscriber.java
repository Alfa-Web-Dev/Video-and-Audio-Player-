package com.google.common.eventbus;

import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
class Subscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f37278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f37279b;

    /* JADX INFO: renamed from: com.google.common.eventbus.Subscriber$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @VisibleForTesting
    static final class SynchronizedSubscriber extends Subscriber {
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof Subscriber) == false) goto L10;
        Subscriber r5 = (Subscriber) r4;
        if (this.f37278a != r5.f37278a) goto L10;
        if (this.f37279b.equals(r5.f37279b) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return ((this.f37279b.hashCode() + 31) * 31) + System.identityHashCode(this.f37278a);
    }
}
