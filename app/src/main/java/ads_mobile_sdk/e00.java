package ads_mobile_sdk;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class e00 extends dv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f3330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3331b;

    public static final class a extends e00 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f3332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3335f;

        public a(byte[] r3, int r4, int r5) {
            this(r3, r4, r5, null);
        }

        @Override // ads_mobile_sdk.e00
        public final void a(byte r5) throws IOException {
            int r3 = this.f3335f;
            int r4 = r3 + 1;
            this.f3332c[r3] = r5;     // Catch: IndexOutOfBoundsException -> L8
            this.f3335f = r4;
            return;
        L8:
            e = e;
            r3 = r4;
        L12:
            throw new c(r3, this.f3334e, 1, e);
        L10:
            e = e;
            goto L12
        }

        @Override // ads_mobile_sdk.e00
        public void b() {
        }

        @Override // ads_mobile_sdk.e00
        public final void c(byte[] r3, int r4, int r5) throws IOException {
            p(r5);
            d(r3, r4, r5);
        }

        @Override // ads_mobile_sdk.e00
        public final int d() {
            return this.f3334e - this.f3335f;
        }

        @Override // ads_mobile_sdk.e00
        public final void f(int r3, long r4) throws IOException {
            l(r3, 1);
            g(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void g(long r7) throws IOException {
            int r3 = this.f3335f;
            byte[] r4 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L6
            r4[r3] = (byte) r7;     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 1] = (byte) (r7 >> 8);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 2] = (byte) (r7 >> 16);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 3] = (byte) (r7 >> 24);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 4] = (byte) (r7 >> 32);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 5] = (byte) (r7 >> 40);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 6] = (byte) (r7 >> 48);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 7] = (byte) (r7 >> 56);     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 8;
            return;
        L6:
            e = move-exception;
            throw new c(r3, this.f3334e, 8, e);
        }

        @Override // ads_mobile_sdk.e00
        public final void h(int r3, int r4) throws IOException {
            l(r3, 5);
            l(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void i(int r3, int r4) throws IOException {
            l(r3, 0);
            m(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void j(int r3, long r4) throws IOException {
            l(r3, 0);
            k(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void k(long r12) throws IOException {
            int r3 = this.f3335f;
            if ((r12 & (-128)) != 0) goto L8;
            this.f3332c[r3] = (byte) r12;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 1;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L8:
            byte[] r4 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L6
            r4[r3] = (byte) (((int) r12) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r7 = r12 >>> 7;     // Catch: IndexOutOfBoundsException -> L6
            if ((r7 & (-128)) != 0) goto L12;
            r4[r3 + 1] = (byte) r7;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 2;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L12:
            r4[r3 + 1] = (byte) (((int) r7) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r8 = r12 >>> 14;     // Catch: IndexOutOfBoundsException -> L6
            if ((r8 & (-128)) != 0) goto L16;
            r4[r3 + 2] = (byte) r8;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 3;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L16:
            r4[r3 + 2] = (byte) (((int) r8) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r9 = r12 >>> 21;     // Catch: IndexOutOfBoundsException -> L6
            if ((r9 & (-128)) != 0) goto L20;
            r4[r3 + 3] = (byte) r9;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 4;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L20:
            r4[r3 + 3] = (byte) (((int) r9) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r10 = r12 >>> 28;     // Catch: IndexOutOfBoundsException -> L6
            if ((r10 & (-128)) != 0) goto L24;
            r4[r3 + 4] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 5;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L24:
            r4[r3 + 4] = (byte) (((int) r10) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r11 = r12 >>> 35;     // Catch: IndexOutOfBoundsException -> L6
            if ((r11 & (-128)) != 0) goto L28;
            r4[r3 + 5] = (byte) r11;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 6;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L28:
            r4[r3 + 5] = (byte) (((int) r11) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r13 = r12 >>> 42;     // Catch: IndexOutOfBoundsException -> L6
            if ((r13 & (-128)) != 0) goto L32;
            r4[r3 + 6] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 7;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L32:
            r4[r3 + 6] = (byte) (((int) r13) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r14 = r12 >>> 49;     // Catch: IndexOutOfBoundsException -> L6
            if ((r14 & (-128)) != 0) goto L36;
            r4[r3 + 7] = (byte) r14;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 8;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L36:
            r4[r3 + 7] = (byte) (((int) r14) | 128);     // Catch: IndexOutOfBoundsException -> L6
            long r15 = r12 >>> 56;     // Catch: IndexOutOfBoundsException -> L6
            if (((-128) & r15) != 0) goto L40;
            r4[r3 + 8] = (byte) r15;     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 9;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L40:
            r4[r3 + 8] = (byte) (((int) r15) | 128);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 9] = (byte) (r12 >>> 63);     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 10;     // Catch: IndexOutOfBoundsException -> L6
            return;
        L6:
            e = move-exception;
            throw new c(r3, this.f3334e, 1, e);
        }

        @Override // ads_mobile_sdk.e00
        public final void l(int r6) throws IOException {
            int r3 = this.f3335f;
            byte[] r4 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L6
            r4[r3] = (byte) r6;     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 1] = (byte) (r6 >> 8);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 2] = (byte) (r6 >> 16);     // Catch: IndexOutOfBoundsException -> L6
            r4[r3 + 3] = (byte) (r6 >> 24);     // Catch: IndexOutOfBoundsException -> L6
            this.f3335f = r3 + 4;
            return;
        L6:
            e = move-exception;
            throw new c(r3, this.f3334e, 4, e);
        }

        @Override // ads_mobile_sdk.e00
        public final void m(int r8) throws IOException {
            if (r8 < 0) goto L5;
            p(r8);
            return;
        L5:
            long r3 = r8;
            int r9 = this.f3335f;
            byte[] r4 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L29
            int r5 = r9 + 1;
            r4[r9] = (byte) (((int) r3) | 128);     // Catch: IndexOutOfBoundsException -> L31
            int r6 = r9 + 2;
            r4[r5] = (byte) (((int) (r3 >>> 7)) | 128);     // Catch: IndexOutOfBoundsException -> L35
            int r7 = r9 + 3;
            r4[r6] = (byte) (((int) (r3 >>> 14)) | 128);     // Catch: IndexOutOfBoundsException -> L31
            r6 = r9 + 4;
            r4[r7] = (byte) (((int) (r3 >>> 21)) | 128);     // Catch: IndexOutOfBoundsException -> L35
            int r10 = r9 + 5;
            r4[r6] = (byte) (((int) (r3 >>> 28)) | 128);     // Catch: IndexOutOfBoundsException -> L31
            int r11 = r9 + 6;
            r4[r10] = -1;     // Catch: IndexOutOfBoundsException -> L33
            int r12 = r9 + 7;
            r4[r11] = -1;     // Catch: IndexOutOfBoundsException -> L31
            r11 = r9 + 8;
            r4[r12] = -1;     // Catch: IndexOutOfBoundsException -> L33
            r5 = r9 + 9;
            r4[r11] = -1;     // Catch: IndexOutOfBoundsException -> L31
            r9 = r9 + 10;
            r4[r5] = 1;     // Catch: IndexOutOfBoundsException -> L29
            this.f3335f = r9;
            return;
        L33:
            IndexOutOfBoundsException e3 = e;
            r5 = r11;
        L37:
            r6 = r5;
        L40:
            throw new c(r6, this.f3334e, 10, e3);
        L35:
            e3 = e;
        L31:
            e3 = e;
        L29:
            e = move-exception;
            r6 = r9;
            e3 = e;
            goto L40
        }

        @Override // ads_mobile_sdk.e00
        public final void p(int r6) throws IOException {
            int r3 = this.f3335f;
            if ((r6 & (-128)) == 0) goto L5;
            byte[] r4 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L10
            int r5 = r3 + 1;
            r4[r3] = (byte) (r6 | 128);     // Catch: IndexOutOfBoundsException -> L45
            int r7 = r6 >>> 7;
            if ((r7 & (-128)) != 0) goto L20;
            int r8 = r3 + 2;
            r4[r5] = (byte) r7;     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = r8;     // Catch: IndexOutOfBoundsException -> L10
            return;
        L20:
            int r9 = r3 + 2;
            r4[r5] = (byte) (r7 | 128);     // Catch: IndexOutOfBoundsException -> L43
            int r10 = r6 >>> 14;
            if ((r10 & (-128)) != 0) goto L27;
            int r11 = r3 + 3;
            r4[r9] = (byte) r10;     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = r11;     // Catch: IndexOutOfBoundsException -> L10
            return;
        L27:
            int r12 = r3 + 3;
            r4[r9] = (byte) (r10 | 128);     // Catch: IndexOutOfBoundsException -> L41
            int r13 = r6 >>> 21;
            if ((r13 & (-128)) != 0) goto L34;
            int r14 = r3 + 4;
            r4[r12] = (byte) r13;     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = r14;     // Catch: IndexOutOfBoundsException -> L10
            return;
        L34:
            int r15 = r3 + 4;
            r4[r12] = (byte) (r13 | 128);     // Catch: IndexOutOfBoundsException -> L39
            int r16 = r3 + 5;
            r4[r15] = (byte) (r6 >>> 28);     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = r16;     // Catch: IndexOutOfBoundsException -> L10
            return;
        L39:
            e = e;
        L49:
            throw new c(r15, this.f3334e, 1, e);
        L41:
            e = e;
            r5 = r12;
        L46:
            r15 = r5;
        L43:
            e = e;
            r5 = r9;
        L45:
            e = e;
            goto L46
        L5:
            int r17 = r3 + 1;
            this.f3332c[r3] = (byte) r6;     // Catch: IndexOutOfBoundsException -> L8
            this.f3335f = r17;     // Catch: IndexOutOfBoundsException -> L8
            return;
        L8:
            e = e;
            r3 = r17;
        L47:
            r15 = r3;
        L10:
            e = e;
            goto L47
        }

        public a(byte[] r3, int r4, int r5, b r6) {
            super(null);
            if (r3 == null) goto L11;
            int r7 = r4 + r5;
            if (((r4 | r5) | (r3.length - r7)) < 0) goto L8;
            this.f3332c = r3;
            this.f3333d = r4;
            this.f3335f = r4;
            this.f3334e = r7;
            return;
        L8:
            Locale r8 = Locale.US;
            throw new IllegalArgumentException("Array range is invalid. Buffer.length=" + r3.length + ", offset=" + r4 + ", length=" + r5);
        L11:
            throw new NullPointerException("buffer");
        }

        @Override // ads_mobile_sdk.e00
        public final void b(int r3, boolean r4) throws IOException {
            l(r3, 0);
            a(r4 ? 1 : 0);
        }

        public final void d(byte[] r3, int r4, int r5) throws IOException {
            System.arraycopy(r3, r4, this.f3332c, this.f3335f, r5);     // Catch: IndexOutOfBoundsException -> L5
            this.f3335f += r5;
            return;
        L5:
            e = move-exception;
            throw new c(this.f3335f, this.f3334e, r5, e);
        }

        @Override // ads_mobile_sdk.e00
        public final void c(int r3, ev r4) throws IOException {
            l(r3, 2);
            b(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void b(ev r3) throws IOException {
            p(r3.size());
            r3.a(this);
        }

        @Override // ads_mobile_sdk.dv
        public final void a(byte[] r3, int r4, int r5) throws IOException {
            d(r3, r4, r5);
        }

        public final void c(int r3, g02 r4) throws IOException {
            l(r3, 2);
            c(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void d(int r4, ev r5) throws IOException {
            l(1, 3);
            m(2, r4);
            c(3, r5);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.e00
        public final void b(int r4, g02 r5) throws IOException {
            l(1, 3);
            m(2, r4);
            c(3, r5);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.e00
        public final void c(g02 r3) throws IOException {
            p(r3.getSerializedSize());
            r3.a(this);
        }

        @Override // ads_mobile_sdk.e00
        public final void l(int r3, int r4) throws IOException {
            p(sd4.a(r3, r4));
        }

        @Override // ads_mobile_sdk.e00
        public final void b(int r3, String r4) throws IOException {
            l(r3, 2);
            b(r4);
        }

        @Override // ads_mobile_sdk.e00
        public final void b(String r6) throws IOException {
            if (p74.f12174b == false) goto L6;
            byte[] r7 = r6.getBytes(StandardCharsets.UTF_8);
            p(r7.length);
            d(r7, 0, r7.length);
            return;
        L6:
            int r3 = this.f3335f;
            int r4 = e00.i(r6.length());     // Catch: IndexOutOfBoundsException -> L10
            int r5 = r3 + r4;     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = r5;     // Catch: IndexOutOfBoundsException -> L10
            byte[] r8 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L10
            int r9 = (p74.a(r6, r8, r5, r8.length - r5) - r3) - r4;     // Catch: IndexOutOfBoundsException -> L10
            int r10 = e00.i(r9);     // Catch: IndexOutOfBoundsException -> L10
            if (r10 == r4) goto L12;
            byte[] r11 = this.f3332c;     // Catch: IndexOutOfBoundsException -> L10
            System.arraycopy(r11, r5, r11, r3 + r10, r9);     // Catch: IndexOutOfBoundsException -> L10
        L12:
            this.f3335f = r3;     // Catch: IndexOutOfBoundsException -> L10
            p(r9);     // Catch: IndexOutOfBoundsException -> L10
            this.f3335f = (r3 + r10) + r9;     // Catch: IndexOutOfBoundsException -> L10
            return;
        L10:
            e = move-exception;
            throw new c(e);
        }

        @Override // ads_mobile_sdk.e00
        public final void m(int r3, int r4) throws IOException {
            l(r3, 0);
            p(r4);
        }
    }

    public static final class b {
    }

    public static class c extends IOException {
        public c(int r8, int r9, int r10, Throwable r11) {
            this(r8, r9, r10, r11);
        }

        public c(long r3, long r5, int r7, Throwable r8) {
            Locale r4 = Locale.US;
            this("Pos: " + r3 + ", limit: " + r5 + ", len: " + r7, r8);
        }

        public c(String r3, Throwable r4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + r3, r4);
        }

        public c(Throwable r3) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", r3);
        }
    }

    public static final class d extends e00 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f3336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final OutputStream f3340g;

        public d(OutputStream r3, int r4) {
            super(null);
            if (r3 == null) goto L11;
            this.f3340g = r3;
            if (r4 < 0) goto L9;
            int r5 = Math.max(r4, 20);
            this.f3336c = new byte[r5];
            this.f3337d = r5;
            return;
        L9:
            throw new IllegalArgumentException("bufferSize must be >= 0");
        L11:
            throw new NullPointerException("out");
        }

        private void e() throws IOException {
            this.f3340g.write(this.f3336c, 0, this.f3338e);
            this.f3338e = 0;
        }

        private void t(int r3) throws IOException {
            if ((this.f3337d - this.f3338e) >= r3) goto L6;
            e();
            return;
        }

        @Override // ads_mobile_sdk.e00
        public void a(byte r3) throws IOException {
            if (this.f3338e != this.f3337d) goto L5;
            e();
        L5:
            b(r3);
        }

        public final void b(byte r3) {
            int r4 = this.f3338e;
            this.f3336c[r4] = r3;
            this.f3338e = r4 + 1;
            this.f3339f++;
        }

        @Override // ads_mobile_sdk.e00
        public void c(byte[] r3, int r4, int r5) throws IOException {
            p(r5);
            d(r3, r4, r5);
        }

        public void d(byte[] r4, int r5, int r6) throws IOException {
            int r3 = this.f3337d;
            int r7 = this.f3338e;
            int r8 = r3 - r7;
            if (r8 < r6) goto L6;
            System.arraycopy(r4, r5, this.f3336c, r7, r6);
            this.f3338e += r6;
            this.f3339f += r6;
            return;
        L6:
            System.arraycopy(r4, r5, this.f3336c, r7, r8);
            int r9 = r5 + r8;
            int r10 = r6 - r8;
            this.f3338e = this.f3337d;
            this.f3339f += r8;
            e();
            if (r10 > this.f3337d) goto L9;
            System.arraycopy(r4, r9, this.f3336c, 0, r10);
            this.f3338e = r10;
        L10:
            this.f3339f += r10;
            return;
        L9:
            this.f3340g.write(r4, r9, r10);
            goto L10
        }

        @Override // ads_mobile_sdk.e00
        public void f(int r3, long r4) throws IOException {
            t(18);
            n(r3, 1);
            l(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void g(long r3) throws IOException {
            t(8);
            l(r3);
        }

        @Override // ads_mobile_sdk.e00
        public void h(int r3, int r4) throws IOException {
            t(14);
            n(r3, 5);
            q(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void i(int r3, int r4) throws IOException {
            t(20);
            n(r3, 0);
            r(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void j(int r3, long r4) throws IOException {
            t(20);
            n(r3, 0);
            m(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void k(long r3) throws IOException {
            t(10);
            m(r3);
        }

        public final void l(long r8) {
            int r3 = this.f3338e;
            byte[] r4 = this.f3336c;
            r4[r3] = (byte) r8;
            r4[r3 + 1] = (byte) (r8 >> 8);
            r4[r3 + 2] = (byte) (r8 >> 16);
            r4[r3 + 3] = (byte) (r8 >> 24);
            r4[r3 + 4] = (byte) (r8 >> 32);
            r4[r3 + 5] = (byte) (r8 >> 40);
            r4[r3 + 6] = (byte) (r8 >> 48);
            r4[r3 + 7] = (byte) (r8 >> 56);
            this.f3338e = r3 + 8;
            this.f3339f += 8;
        }

        public final void m(long r13) {
            int r3 = this.f3338e;
            int r4 = this.f3339f;
            if ((r13 & (-128)) != 0) goto L6;
            this.f3336c[r3] = (byte) r13;
            this.f3338e = r3 + 1;
            this.f3339f = r4 + 1;
            return;
        L6:
            byte[] r5 = this.f3336c;
            r5[r3] = (byte) (((int) r13) | 128);
            long r8 = r13 >>> 7;
            if ((r8 & (-128)) != 0) goto L10;
            r5[r3 + 1] = (byte) r8;
            this.f3338e = r3 + 2;
            this.f3339f = r4 + 2;
            return;
        L10:
            r5[r3 + 1] = (byte) (((int) r8) | 128);
            long r9 = r13 >>> 14;
            if ((r9 & (-128)) != 0) goto L14;
            r5[r3 + 2] = (byte) r9;
            this.f3338e = r3 + 3;
            this.f3339f = r4 + 3;
            return;
        L14:
            r5[r3 + 2] = (byte) (((int) r9) | 128);
            long r10 = r13 >>> 21;
            if ((r10 & (-128)) != 0) goto L18;
            r5[r3 + 3] = (byte) r10;
            this.f3338e = r3 + 4;
            this.f3339f = r4 + 4;
            return;
        L18:
            r5[r3 + 3] = (byte) (((int) r10) | 128);
            long r11 = r13 >>> 28;
            if ((r11 & (-128)) != 0) goto L22;
            r5[r3 + 4] = (byte) r11;
            this.f3338e = r3 + 5;
            this.f3339f = r4 + 5;
            return;
        L22:
            r5[r3 + 4] = (byte) (((int) r11) | 128);
            long r12 = r13 >>> 35;
            if ((r12 & (-128)) != 0) goto L26;
            r5[r3 + 5] = (byte) r12;
            this.f3338e = r3 + 6;
            this.f3339f = r4 + 6;
            return;
        L26:
            r5[r3 + 5] = (byte) (((int) r12) | 128);
            long r14 = r13 >>> 42;
            if ((r14 & (-128)) != 0) goto L30;
            r5[r3 + 6] = (byte) r14;
            this.f3338e = r3 + 7;
            this.f3339f = r4 + 7;
            return;
        L30:
            r5[r3 + 6] = (byte) (((int) r14) | 128);
            long r15 = r13 >>> 49;
            if ((r15 & (-128)) != 0) goto L34;
            r5[r3 + 7] = (byte) r15;
            this.f3338e = r3 + 8;
            this.f3339f = r4 + 8;
            return;
        L34:
            r5[r3 + 7] = (byte) (((int) r15) | 128);
            long r16 = r13 >>> 56;
            if (((-128) & r16) != 0) goto L38;
            r5[r3 + 8] = (byte) r16;
            this.f3338e = r3 + 9;
            this.f3339f = r4 + 9;
            return;
        L38:
            r5[r3 + 8] = (byte) (((int) r16) | 128);
            r5[r3 + 9] = (byte) (r13 >>> 63);
            this.f3338e = r3 + 10;
            this.f3339f = r4 + 10;
        }

        public final void n(int r3, int r4) {
            s(sd4.a(r3, r4));
        }

        @Override // ads_mobile_sdk.e00
        public void p(int r3) throws IOException {
            t(5);
            s(r3);
        }

        public final void q(int r6) {
            int r3 = this.f3338e;
            byte[] r4 = this.f3336c;
            r4[r3] = (byte) r6;
            r4[r3 + 1] = (byte) (r6 >> 8);
            r4[r3 + 2] = (byte) (r6 >> 16);
            r4[r3 + 3] = (byte) (r6 >> 24);
            this.f3338e = r3 + 4;
            this.f3339f += 4;
        }

        public final void r(int r3) {
            if (r3 < 0) goto L5;
            s(r3);
            return;
        L5:
            m(r3);
        }

        public final void s(int r6) {
            int r3 = this.f3338e;
            int r4 = this.f3339f;
            if ((r6 & (-128)) != 0) goto L6;
            this.f3336c[r3] = (byte) r6;
            this.f3338e = r3 + 1;
            this.f3339f = r4 + 1;
            return;
        L6:
            byte[] r5 = this.f3336c;
            r5[r3] = (byte) (r6 | 128);
            int r7 = r6 >>> 7;
            if ((r7 & (-128)) != 0) goto L10;
            r5[r3 + 1] = (byte) r7;
            this.f3338e = r3 + 2;
            this.f3339f = r4 + 2;
            return;
        L10:
            r5[r3 + 1] = (byte) (r7 | 128);
            int r8 = r6 >>> 14;
            if ((r8 & (-128)) != 0) goto L14;
            r5[r3 + 2] = (byte) r8;
            this.f3338e = r3 + 3;
            this.f3339f = r4 + 3;
            return;
        L14:
            r5[r3 + 2] = (byte) (r8 | 128);
            int r9 = r6 >>> 21;
            if ((r9 & (-128)) != 0) goto L18;
            r5[r3 + 3] = (byte) r9;
            this.f3338e = r3 + 4;
            this.f3339f = r4 + 4;
            return;
        L18:
            r5[r3 + 3] = (byte) (r9 | 128);
            r5[r3 + 4] = (byte) (r6 >>> 28);
            this.f3338e = r3 + 5;
            this.f3339f = r4 + 5;
        }

        @Override // ads_mobile_sdk.e00
        public void c(int r3, ev r4) throws IOException {
            l(r3, 2);
            b(r4);
        }

        @Override // ads_mobile_sdk.dv
        public void a(byte[] r3, int r4, int r5) throws IOException {
            d(r3, r4, r5);
        }

        @Override // ads_mobile_sdk.e00
        public void b() throws IOException {
            if (this.f3338e <= 0) goto L6;
            e();
            return;
        }

        public void c(int r3, g02 r4) throws IOException {
            l(r3, 2);
            c(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void b(int r3, boolean r4) throws IOException {
            t(11);
            n(r3, 0);
            b(r4 ? 1 : 0);
        }

        @Override // ads_mobile_sdk.e00
        public void c(g02 r3) throws IOException {
            p(r3.getSerializedSize());
            r3.a(this);
        }

        @Override // ads_mobile_sdk.e00
        public void b(ev r3) throws IOException {
            p(r3.size());
            r3.a(this);
        }

        @Override // ads_mobile_sdk.e00
        public void b(int r4, g02 r5) throws IOException {
            l(1, 3);
            m(2, r4);
            c(3, r5);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.e00
        public void l(int r3) throws IOException {
            t(4);
            q(r3);
        }

        @Override // ads_mobile_sdk.e00
        public void d(int r4, ev r5) throws IOException {
            l(1, 3);
            m(2, r4);
            c(3, r5);
            l(1, 4);
        }

        @Override // ads_mobile_sdk.e00
        public void l(int r3, int r4) throws IOException {
            p(sd4.a(r3, r4));
        }

        @Override // ads_mobile_sdk.e00
        public void b(int r3, String r4) throws IOException {
            l(r3, 2);
            b(r4);
        }

        @Override // ads_mobile_sdk.e00
        public void b(String r6) throws IOException {
            int r3 = r6.length() * 3;
            int r4 = e00.i(r3);
            int r5 = r4 + r3;
            int r7 = this.f3337d;
            if (r5 <= r7) goto L7;
            byte[] r8 = new byte[r3];
            int r9 = p74.a(r6, r8, 0, r3);
            p(r9);
            a(r8, 0, r9);
            return;
        L7:
            if (r5 <= (r7 - this.f3338e)) goto L9;
            e();
        L9:
            int r10 = e00.i(r6.length());
            int r11 = this.f3338e;
            if (r10 != r4) goto L15;
            int r12 = r11 + r10;
            this.f3338e = r12;     // Catch: ArrayIndexOutOfBoundsException -> L13
            int r13 = p74.a(r6, this.f3336c, r12, this.f3337d - r12);     // Catch: ArrayIndexOutOfBoundsException -> L13
            this.f3338e = r11;     // Catch: ArrayIndexOutOfBoundsException -> L13
            int r14 = (r13 - r11) - r10;     // Catch: ArrayIndexOutOfBoundsException -> L13
            s(r14);     // Catch: ArrayIndexOutOfBoundsException -> L13
            this.f3338e = r13;     // Catch: ArrayIndexOutOfBoundsException -> L13
        L16:
            this.f3339f += r14;     // Catch: ArrayIndexOutOfBoundsException -> L13
            return;
        L15:
            r14 = p74.a(r6);     // Catch: ArrayIndexOutOfBoundsException -> L13
            s(r14);     // Catch: ArrayIndexOutOfBoundsException -> L13
            this.f3338e = p74.a(r6, this.f3336c, this.f3338e, r14);     // Catch: ArrayIndexOutOfBoundsException -> L13
        L13:
            e = move-exception;
            throw new c(e);
        }

        @Override // ads_mobile_sdk.e00
        public final int d() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        @Override // ads_mobile_sdk.e00
        public void m(int r3) throws IOException {
            if (r3 < 0) goto L5;
            p(r3);
            return;
        L5:
            k(r3);
        }

        @Override // ads_mobile_sdk.e00
        public void m(int r3, int r4) throws IOException {
            t(20);
            n(r3, 0);
            s(r4);
        }
    }

    /* synthetic */ e00(eh4 r3) {
        this();
    }

    public static int a(double r3) {
        return 8;
    }

    public static int b(int r3) {
        return 4;
    }

    public static int c(long r3) {
        return 8;
    }

    public static int d(int r3) {
        return i(r3) + r3;
    }

    public static int e(int r3) {
        if (r3 <= 4096) goto L5;
        return 4096;
    L5:
        return r3;
    }

    public static int f(int r3) {
        return 4;
    }

    public static int g(int r3) {
        return i(j(r3));
    }

    public static int h(int r3) {
        return i(sd4.a(r3, 0));
    }

    public static int i(int r3) {
        return (352 - (Integer.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public static int j(int r3) {
        int r4 = r3 << 1;
        return (r3 >> 31) ^ r4;
    }

    public abstract void a(byte r3) throws IOException;

    public abstract void b() throws IOException;

    public abstract void b(int r3, g02 r4) throws IOException;

    public abstract void b(int r3, String r4) throws IOException;

    public abstract void b(int r3, boolean r4) throws IOException;

    public abstract void b(ev r3) throws IOException;

    public abstract void b(String r3) throws IOException;

    public abstract void c(int r3, ev r4) throws IOException;

    public abstract void c(g02 r3) throws IOException;

    public abstract void c(byte[] r3, int r4, int r5) throws IOException;

    public abstract int d();

    public abstract void d(int r3, ev r4) throws IOException;

    public abstract void f(int r3, long r4) throws IOException;

    public abstract void g(long r3) throws IOException;

    public abstract void h(int r3, int r4) throws IOException;

    public abstract void i(int r3, int r4) throws IOException;

    public abstract void j(int r3, long r4) throws IOException;

    public final void k(int r3) throws IOException {
        m(r3);
    }

    public abstract void k(long r3) throws IOException;

    public abstract void l(int r3) throws IOException;

    public abstract void l(int r3, int r4) throws IOException;

    public abstract void m(int r3) throws IOException;

    public abstract void m(int r3, int r4) throws IOException;

    public final void n(int r3) throws IOException {
        l(r3);
    }

    public final void o(int r3) throws IOException {
        p(j(r3));
    }

    public abstract void p(int r3) throws IOException;

    private e00() {
    }

    public static int a(float r3) {
        return 4;
    }

    public static int b(int r3, int r4) {
        int r5 = h(r3);
        return b(r4) + r5;
    }

    public static int c(int r3, int r4) {
        int r5 = h(r3);
        return c(r4) + r5;
    }

    public static int d(int r3, int r4) {
        int r5 = h(r3);
        return f(r4) + r5;
    }

    public static int e(int r3, int r4) {
        int r5 = h(r3);
        return g(r4) + r5;
    }

    public static long f(long r3) {
        long r4 = r3 << 1;
        return (r3 >> 63) ^ r4;
    }

    public final void g(int r3, int r4) throws IOException {
        i(r3, r4);
    }

    public final void h(long r3) throws IOException {
        k(r3);
    }

    public final void i(long r3) throws IOException {
        g(r3);
    }

    public final void j(int r3, int r4) throws IOException {
        h(r3, r4);
    }

    public final void k(int r3, int r4) throws IOException {
        m(r3, j(r4));
    }

    public static int a(long r3) {
        return 8;
    }

    public static int b(int r3, long r4) {
        int r5 = h(r3);
        return b(r4) + r5;
    }

    public static int c(int r3) {
        return e(r3);
    }

    public static int d(int r3, long r4) {
        int r5 = h(r3);
        return d(r4) + r5;
    }

    public static int e(int r3, long r4) {
        int r5 = h(r3);
        return e(r4) + r5;
    }

    public static int f(int r3, int r4) {
        int r5 = h(r3);
        return i(r4) + r5;
    }

    public final void g(int r3, long r4) throws IOException {
        j(r3, r4);
    }

    public final void h(int r3, long r4) throws IOException {
        f(r3, r4);
    }

    public final void i(int r3, long r4) throws IOException {
        j(r3, f(r4));
    }

    public final void j(long r3) throws IOException {
        k(f(r3));
    }

    public static int a(boolean r3) {
        return 1;
    }

    public static int b(long r3) {
        return e(r3);
    }

    public static int c(int r3, long r4) {
        int r5 = h(r3);
        return c(r4) + r5;
    }

    public static int d(long r3) {
        return e(f(r3));
    }

    public static int e(long r3) {
        return (640 - (Long.numberOfLeadingZeros(r3) * 9)) >>> 6;
    }

    public static int b(int r3, ev r4) {
        int r5 = h(1) * 2;
        int r6 = f(2, r3) + r5;
        return a(3, r4) + r6;
    }

    public final void a() {
        if (d() > 0) goto L10;
        if (d() < 0) goto L8;
        return;
    L8:
        throw new IllegalStateException("Wrote more data than expected.");
    L10:
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public boolean c() {
        return this.f3331b;
    }

    public final void c(byte[] r3) throws IOException {
        c(r3, 0, r3.length);
    }

    public static e00 b(byte[] r3) {
        return b(r3, 0, r3.length);
    }

    public static int a(int r3, boolean r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public final void b(boolean r3) throws IOException {
        a(r3 ? 1 : 0);
    }

    public static int a(byte[] r3) {
        return d(r3.length);
    }

    public final void b(int r3, double r4) throws IOException {
        f(r3, Double.doubleToRawLongBits(r4));
    }

    public static int a(int r3, ev r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public final void b(double r3) throws IOException {
        g(Double.doubleToRawLongBits(r3));
    }

    public static int a(ev r3) {
        return d(r3.size());
    }

    public final void b(int r3, float r4) throws IOException {
        h(r3, Float.floatToRawIntBits(r4));
    }

    public static int a(int r3, double r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public final void b(float r3) throws IOException {
        l(Float.floatToRawIntBits(r3));
    }

    public static int a(int r3, int r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    @Deprecated
    public final void b(g02 r3) throws IOException {
        r3.a(this);
    }

    public static int a(int r3) {
        return c(r3);
    }

    public static e00 b(byte[] r3, int r4, int r5) {
        return new a(r3, r4, r5);
    }

    public static int a(int r3, long r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public static int a(int r3, float r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public static int a(g02 r3) {
        return d(r3.getSerializedSize());
    }

    public static int a(int r3, String r4) {
        int r5 = h(r3);
        return a(r4) + r5;
    }

    public static int a(String r3) {
        return d(p74.a(r3));
    }

    @Deprecated
    public final void a(int r3, g02 r4) throws IOException {
        l(r3, 3);
        b(r4);
        l(r3, 4);
    }

    public static e00 a(OutputStream r3, int r4) {
        return new d(r3, r4);
    }
}
