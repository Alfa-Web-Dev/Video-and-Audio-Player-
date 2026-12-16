package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Qe {
    public a others;
    public a wifi;

    public static final class a {
        private int maxBatchSize;
        private int minBatchSize;
        private long retryInterval;

        public a() {
        }

        public final void a(long r3) {
            this.retryInterval = r3;
        }

        public final int b() {
            return this.minBatchSize;
        }

        public final long c() {
            return this.retryInterval;
        }

        public final int a() {
            return this.maxBatchSize;
        }

        public final void b(int r3) {
            this.maxBatchSize = r3;
        }

        public final void c(int r3) {
            this.minBatchSize = r3;
        }

        public final boolean a(int r6) {
            int r3 = this.maxBatchSize;
            if (r3 <= r6) goto L5;
            return false;
        L5:
            if (this.retryInterval <= 0) goto L14;
            if (r3 <= 0) goto L15;
            int r7 = this.minBatchSize;
            if (r7 <= 0) goto L16;
            if (r7 > r3) goto L17;
            return true;
        L17:
            return false;
        L16:
            return false;
        L15:
            return false;
        L14:
            return false;
        }
    }

    public Qe() {
    }
}
