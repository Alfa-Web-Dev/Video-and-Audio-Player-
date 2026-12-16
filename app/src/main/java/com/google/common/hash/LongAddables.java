package com.google.common.hash;

import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
final class LongAddables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Supplier f37481a = null;

    private static final class PureJavaLongAddable extends AtomicLong implements LongAddable {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.hash.LongAddable
        public void add(long r3) {
            getAndAdd(r3);
        }

        /* synthetic */ PureJavaLongAddable(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        new LongAdder();     // Catch: Throwable -> L4
        Supplier<LongAddable> r3 = new AnonymousClass1();     // Catch: Throwable -> L4
    L5:
        f37481a = r3;
        return;
    L4:
        r3 = new AnonymousClass2();
        goto L5
    }

    public static LongAddable a() {
        return (LongAddable) f37481a.get();
    }
}
