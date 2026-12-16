package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public abstract class HashCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f37457a = null;

    private static final class BytesHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f37458b;

        BytesHashCode(byte[] r3) {
            this.f37458b = (byte[]) Preconditions.t(r3);
        }

        @Override // com.google.common.hash.HashCode
        public byte[] d() {
            return (byte[]) this.f37458b.clone();
        }

        @Override // com.google.common.hash.HashCode
        public int g() {
            byte[] r3 = this.f37458b;
            if (r3.length < 4) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.C(r4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", r3.length);
            byte[] r5 = this.f37458b;
            return ((r5[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (((r5[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r5[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r5[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16));
        L5:
            r4 = false;
            goto L6
        }

        @Override // com.google.common.hash.HashCode
        public long h() {
            byte[] r3 = this.f37458b;
            if (r3.length < 8) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.C(r4, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", r3.length);
            return r();
        L5:
            r4 = false;
            goto L6
        }

        @Override // com.google.common.hash.HashCode
        public int i() {
            return this.f37458b.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        boolean j(HashCode r7) {
            if (this.f37458b.length == r7.o().length) goto L5;
            return false;
        L5:
            boolean r3 = true;
            int r4 = 0;
        L6:
            byte[] r5 = this.f37458b;
            if (r4 >= r5.length) goto L13;
            if (r5[r4] != r7.o()[r4]) goto L11;
            boolean r6 = true;
        L12:
            r3 = r3 & r6;
            r4 = r4 + 1;
            goto L6
        L11:
            r6 = false;
            goto L12
        L13:
            return r3;
        }

        @Override // com.google.common.hash.HashCode
        byte[] o() {
            return this.f37458b;
        }

        @Override // com.google.common.hash.HashCode
        void q(byte[] r3, int r4, int r5) {
            System.arraycopy(this.f37458b, 0, r3, r4, r5);
        }

        public long r() {
            long r3 = this.f37458b[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int r4 = 1;
        L4:
            if (r4 >= Math.min(this.f37458b.length, 8)) goto L6;
            r3 = r3 | ((((long) this.f37458b[r4]) & 255) << (r4 * 8));
            r4 = r4 + 1;
            goto L4
        L6:
            return r3;
        }
    }

    private static final class IntHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f37459b;

        IntHashCode(int r3) {
            this.f37459b = r3;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] d() {
            int r3 = this.f37459b;
            return new byte[]{(byte) r3, (byte) (r3 >> 8), (byte) (r3 >> 16), (byte) (r3 >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        public int g() {
            return this.f37459b;
        }

        @Override // com.google.common.hash.HashCode
        public long h() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        public int i() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        boolean j(HashCode r3) {
            if (this.f37459b != r3.g()) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.hash.HashCode
        void q(byte[] r5, int r6, int r7) {
            int r3 = 0;
        L3:
            if (r3 >= r7) goto L5;
            r5[r6 + r3] = (byte) (this.f37459b >> (r3 * 8));
            r3 = r3 + 1;
            goto L3
        }
    }

    private static final class LongHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f37460b;

        LongHashCode(long r3) {
            this.f37460b = r3;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] d() {
            long r3 = this.f37460b;
            return new byte[]{(byte) r3, (byte) (r3 >> 8), (byte) (r3 >> 16), (byte) (r3 >> 24), (byte) (r3 >> 32), (byte) (r3 >> 40), (byte) (r3 >> 48), (byte) (r3 >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        public int g() {
            return (int) this.f37460b;
        }

        @Override // com.google.common.hash.HashCode
        public long h() {
            return this.f37460b;
        }

        @Override // com.google.common.hash.HashCode
        public int i() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        boolean j(HashCode r5) {
            if (this.f37460b != r5.h()) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.common.hash.HashCode
        void q(byte[] r6, int r7, int r8) {
            int r3 = 0;
        L3:
            if (r3 >= r8) goto L5;
            r6[r7 + r3] = (byte) (this.f37460b >> (r3 * 8));
            r3 = r3 + 1;
            goto L3
        }
    }

    static {
        f37457a = "0123456789abcdef".toCharArray();
    }

    HashCode() {
    }

    static HashCode k(byte[] r3) {
        return new BytesHashCode(r3);
    }

    public static HashCode m(int r3) {
        return new IntHashCode(r3);
    }

    public static HashCode n(long r3) {
        return new LongHashCode(r3);
    }

    public abstract byte[] d();

    public final boolean equals(Object r4) {
        if ((r4 instanceof HashCode) == false) goto L10;
        HashCode r5 = (HashCode) r4;
        if (i() != r5.i()) goto L10;
        if (j(r5) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public abstract int g();

    public abstract long h();

    public final int hashCode() {
        if (i() >= 32) goto L5;
        byte[] r3 = o();
        int r4 = r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = 1;
    L8:
        if (r5 >= r3.length) goto L10;
        r4 = r4 | ((r3[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << (r5 * 8));
        r5 = r5 + 1;
        goto L8
    L10:
        return r4;
    L5:
        return g();
    }

    public abstract int i();

    abstract boolean j(HashCode r3);

    byte[] o() {
        return d();
    }

    public int p(byte[] r3, int r4, int r5) {
        int r6 = Ints.n(new int[]{r5, i() / 8});
        Preconditions.y(r4, r4 + r6, r3.length);
        q(r3, r4, r6);
        return r6;
    }

    abstract void q(byte[] r3, int r4, int r5);

    public final String toString() {
        byte[] r3 = o();
        StringBuilder r4 = new StringBuilder(r3.length * 2);
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L6;
        byte r7 = r3[r6];
        char[] r8 = f37457a;
        r4.append(r8[(r7 >> 4) & 15]);
        r4.append(r8[r7 & 15]);
        r6 = r6 + 1;
        goto L3
    L6:
        return r4.toString();
    }
}
