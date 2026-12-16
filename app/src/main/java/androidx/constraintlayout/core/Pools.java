package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes.dex */
final class Pools {
    private static final boolean DEBUG = false;

    interface Pool<T> {
        T acquire();

        boolean release(T r3);

        void releaseAll(T[] r3, int r4);
    }

    static class SimplePool<T> implements Pool<T> {
        private final Object[] mPool;
        private int mPoolSize;

        SimplePool(int r3) {
            if (r3 <= 0) goto L7;
            this.mPool = new Object[r3];
            return;
        L7:
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean isInPool(T r4) {
            int r3 = 0;
        L4:
            if (r3 >= this.mPoolSize) goto L10;
            if (this.mPool[r3] == r4) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        public T acquire() {
            int r3 = this.mPoolSize;
            if (r3 <= 0) goto L6;
            int r4 = r3 - 1;
            Object[] r5 = this.mPool;
            T r6 = (T) r5[r4];
            r5[r4] = null;
            this.mPoolSize = r3 - 1;
            return r6;
        L6:
            return null;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        public boolean release(T r4) {
            int r3 = this.mPoolSize;
            Object[] r5 = this.mPool;
            if (r3 >= r5.length) goto L6;
            r5[r3] = r4;
            this.mPoolSize = r3 + 1;
            return true;
        L6:
            return false;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        public void releaseAll(T[] r6, int r7) {
            if (r7 <= r6.length) goto L5;
            r7 = r6.length;
        L5:
            int r3 = 0;
        L6:
            if (r3 >= r7) goto L11;
            T r4 = r6[r3];
            int r5 = this.mPoolSize;
            Object[] r8 = this.mPool;
            if (r5 >= r8.length) goto L10;
            r8[r5] = r4;
            this.mPoolSize = r5 + 1;
        L10:
            r3 = r3 + 1;
            goto L6
        }
    }

    private Pools() {
    }
}
