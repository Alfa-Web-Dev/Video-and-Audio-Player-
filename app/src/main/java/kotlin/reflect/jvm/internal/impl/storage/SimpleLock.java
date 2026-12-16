package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public interface SimpleLock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f90193a = null;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f90194a = null;

        static {
            f90194a = new Companion();
        }

        private Companion() {
        }

        public final DefaultSimpleLock a(Runnable r3, Function1 r4) {
            if (r3 == null) goto L7;
            if (r4 == null) goto L7;
            return new CancellableSimpleLock(r3, r4);
        L7:
            return new DefaultSimpleLock(null, 1, null);
        }
    }

    static {
        f90193a = Companion.f90194a;
    }

    void lock();

    void unlock();
}
