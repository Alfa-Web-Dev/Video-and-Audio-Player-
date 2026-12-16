package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ConsumingQueueIterator<T> extends AbstractIterator<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f36265c;

    ConsumingQueueIterator(Queue r3) {
        this.f36265c = (Queue) Preconditions.t(r3);
    }

    @Override // com.google.common.collect.AbstractIterator
    protected Object b() {
        if (this.f36265c.isEmpty() == false) goto L7;
        return c();
    L7:
        return this.f36265c.remove();
    }
}
