package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class LongAddables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Supplier f36044a = null;

    private static final class PureJavaLongAddable extends AtomicLong implements LongAddable {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.cache.LongAddable
        public void add(long r3) {
            getAndAdd(r3);
        }

        @Override // com.google.common.cache.LongAddable
        public void d() {
            getAndIncrement();
        }

        /* synthetic */ PureJavaLongAddable(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        new LongAdder();     // Catch: Throwable -> L4
        Supplier<LongAddable> r3 = new AnonymousClass1();     // Catch: Throwable -> L4
    L5:
        f36044a = r3;
        return;
    L4:
        r3 = new AnonymousClass2();
        goto L5
    }

    public static LongAddable a() {
        return (LongAddable) f36044a.get();
    }
}
