package com.bumptech.glide.util.pool;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StateVerifier {

    /* JADX INFO: renamed from: com.bumptech.glide.util.pool.StateVerifier$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DebugStateVerifier extends StateVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile RuntimeException f25611a;

        @Override // com.bumptech.glide.util.pool.StateVerifier
        void b(boolean r3) {
            if (r3 == false) goto L5;
            this.f25611a = new RuntimeException("Released");
            return;
        L5:
            this.f25611a = null;
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public void c() {
            if (this.f25611a != null) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already released", this.f25611a);
        }
    }

    private static class DefaultStateVerifier extends StateVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f25612a;

        DefaultStateVerifier() {
            super(null);
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public void b(boolean r3) {
            this.f25612a = r3;
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        public void c() {
            if (this.f25612a == true) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already released");
        }
    }

    /* synthetic */ StateVerifier(AnonymousClass1 r3) {
        this();
    }

    public static StateVerifier a() {
        return new DefaultStateVerifier();
    }

    abstract void b(boolean r3);

    public abstract void c();

    private StateVerifier() {
    }
}
