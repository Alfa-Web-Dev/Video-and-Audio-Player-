package ads_mobile_sdk;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c00 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile int f1603g = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f1608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1609f;

    public static final class a extends c00 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f1610h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f1611i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f1612j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f1613k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f1614l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1615m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f1616n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f1617o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f1618p;

        /* synthetic */ a(byte[] r3, int r4, int r5, boolean r6, sf4 r7) {
            this(r3, r4, r5, r6);
        }

        private int E() throws IOException {
            int r3 = this.f1614l;
            byte[] r4 = this.f1610h;
            int r5 = r3 + 1;
            int r6 = r4[r3];
            if (r6 >= 0) goto L32;
            int r7 = r3 + 2;
            int r8 = (r4[r5] << 7) ^ r6;
            if (r8 >= 0) goto L9;
            r6 = (r8 == true ? 1 : 0) ^ (-128);
        L8:
            r5 = r7;
            goto L32
        L9:
            int r9 = r3 + 3;
            int r10 = r4[r7] << 14;
            int r11 = (r8 == true ? 1 : 0) ^ r10;
            if (r11 < 0) goto L12;
            int r12 = r11 ^ 16256;
            r5 = r9;
            r6 = r12;
            goto L32
        L12:
            r7 = r3 + 4;
            int r13 = r11 ^ (r4[r9] << 21);
            if (r13 >= 0) goto L15;
            r6 = r13 ^ (-2080896);
            goto L8
        L15:
            int r14 = r3 + 5;
            int r15 = r4[r7];
            int r16 = (r13 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L30;
            r7 = r3 + 6;
            if (r4[r14] >= 0) goto L31;
            r14 = r3 + 7;
            if (r4[r7] >= 0) goto L30;
            r7 = r3 + 8;
            if (r4[r14] >= 0) goto L31;
            r14 = r3 + 9;
            if (r4[r7] >= 0) goto L30;
            int r17 = r3 + 10;
            if (r4[r14] < 0) goto L29;
            r6 = r16;
            r5 = r17;
            goto L32
        L29:
            throw ps1.f();
        L31:
            r6 = r16;
        L30:
            int r18 = r14;
            r6 = r16;
            r5 = r18;
        L32:
            this.f1614l = r5;
            return r6;
        }

        private void H() throws IOException {
            if ((this.f1613k - this.f1614l) < 10) goto L6;
            I();
            return;
        L6:
            J();
        }

        private void I() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f1610h;
            int r5 = this.f1614l;
            this.f1614l = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw ps1.f();
        }

        private void J() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (B() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw ps1.f();
        }

        private ev b(boolean r4) throws IOException {
            int r3 = q();
            if (r3 <= 0) goto L14;
            int r5 = this.f1613k;
            int r6 = this.f1614l;
            if (r3 > (r5 - r6)) goto L14;
            if (this.f1612j == true) goto L9;
        L11:
            ev r7 = ev.a(this.f1610h, r6, r3, r4);
        L12:
            this.f1614l += r3;
            return r7;
        L9:
            if (this.f1617o == false) goto L11;
            r7 = ev.b(this.f1610h, r6, r3, r4);
        L14:
            if (r3 != 0) goto L18;
            return ev.f4099b;
        L18:
            return ev.a(h(r3), r4);
        }

        public byte B() throws IOException {
            int r3 = this.f1614l;
            if (r3 == this.f1613k) goto L7;
            byte[] r4 = this.f1610h;
            this.f1614l = r3 + 1;
            return r4[r3];
        L7:
            throw ps1.l();
        }

        public int C() throws IOException {
            int r3 = this.f1614l;
            if ((this.f1613k - r3) < 4) goto L7;
            byte[] r4 = this.f1610h;
            this.f1614l = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        L7:
            throw ps1.l();
        }

        public long D() throws IOException {
            int r3 = this.f1614l;
            if ((this.f1613k - r3) < 8) goto L7;
            byte[] r4 = this.f1610h;
            this.f1614l = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        L7:
            throw ps1.l();
        }

        public long F() throws IOException {
            int r3 = this.f1614l;
            int r4 = this.f1613k;
            if (r4 == r3) goto L46;
            byte[] r5 = this.f1610h;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f1614l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L46;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f1614l = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L18;
            r10 = r12 ^ 16256;
            r8 = r11;
            goto L43
        L18:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L21;
            long r15 = (-2080896) ^ r14;
            r8 = r13;
            r10 = r15;
            goto L43
        L21:
            long r16 = r14;
            r8 = r3 + 5;
            long r17 = r16 ^ (((long) r5[r13]) << 28);
            if (r17 < 0) goto L25;
            long r18 = 266354560;
        L24:
            r10 = r17 ^ r18;
            goto L43
        L25:
            int r19 = r3 + 6;
            long r20 = r17 ^ (((long) r5[r8]) << 35);
            if (r20 >= 0) goto L29;
            long r21 = -34093383808L;
        L28:
            r10 = r20 ^ r21;
            r8 = r19;
            goto L43
        L29:
            r8 = r3 + 7;
            r17 = r20 ^ (((long) r5[r19]) << 42);
            if (r17 < 0) goto L32;
            r18 = 4363953127296L;
            goto L24
        L32:
            r19 = r3 + 8;
            r20 = r17 ^ (((long) r5[r8]) << 49);
            if (r20 >= 0) goto L35;
            r21 = -558586000294016L;
            goto L28
        L35:
            r8 = r3 + 9;
            r17 = r20 ^ (((long) r5[r19]) << 56);
            if (r17 < 0) goto L38;
            r18 = 71499008037633920L;
            goto L24
        L38:
            byte r22 = r5[r8];
            long r23 = r17 ^ (((long) r22) << 63);
            if (r23 < 0) goto L46;
            int r24 = r3 + 10;
            if (r22 < 0) goto L46;
            r10 = r23 ^ (-9151873028817141888L);
            r8 = r24;
        L46:
            return G();
        }

        public long G() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = B();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw ps1.f();
        }

        @Override // ads_mobile_sdk.c00
        public void a(int r3) throws ps1 {
            if (this.f1616n != r3) goto L6;
            return;
        L6:
            throw ps1.b();
        }

        @Override // ads_mobile_sdk.c00
        public int c() {
            int r3 = this.f1618p;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - this.f1614l;
        }

        @Override // ads_mobile_sdk.c00
        public int e() {
            return this.f1614l - this.f1615m;
        }

        @Override // ads_mobile_sdk.c00
        public boolean f() throws IOException {
            if (this.f1614l != this.f1613k) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // ads_mobile_sdk.c00
        public boolean g(int r5) throws IOException {
            int r3 = sd4.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            j(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            j(q());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            b();
            return false;
        L11:
            if (r3 != 5) goto L15;
            j(4);
            return true;
        L15:
            throw ps1.e();
        L18:
            A();
            a(sd4.a(sd4.a(r5), 4));
            return true;
        L24:
            H();
            return true;
        }

        @Override // ads_mobile_sdk.c00
        public boolean h() throws IOException {
            if (F() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // ads_mobile_sdk.c00
        public ev i() throws IOException {
            return b(false);
        }

        @Override // ads_mobile_sdk.c00
        public double j() throws IOException {
            return Double.longBitsToDouble(D());
        }

        @Override // ads_mobile_sdk.c00
        public int k() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public int l() throws IOException {
            return C();
        }

        @Override // ads_mobile_sdk.c00
        public long m() throws IOException {
            return D();
        }

        @Override // ads_mobile_sdk.c00
        public float n() throws IOException {
            return Float.intBitsToFloat(C());
        }

        @Override // ads_mobile_sdk.c00
        public int o() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public long p() throws IOException {
            return F();
        }

        @Override // ads_mobile_sdk.c00
        public int q() throws IOException {
            int r3 = E();     // Catch: ps1 -> L7 IndexOutOfBoundsException -> L13
            if (this.f1614l > this.f1613k) goto L6;
            return r3;
        L6:
            throw ps1.l();     // Catch: ps1 -> L7 IndexOutOfBoundsException -> L13
        L7:
            e = move-exception;
            if (this.f1614l > this.f1613k) goto L11;
            throw e;
        L11:
            throw ps1.l();
        L14:
            throw ps1.l();
        }

        @Override // ads_mobile_sdk.c00
        public int r() throws IOException {
            return C();
        }

        @Override // ads_mobile_sdk.c00
        public long s() throws IOException {
            return D();
        }

        @Override // ads_mobile_sdk.c00
        public int t() throws IOException {
            return c00.b(q());
        }

        @Override // ads_mobile_sdk.c00
        public long u() throws IOException {
            return c00.a(F());
        }

        @Override // ads_mobile_sdk.c00
        public String v() throws IOException {
            int r3 = q();
            if (r3 <= 0) goto L8;
            int r4 = this.f1613k;
            int r5 = this.f1614l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f1610h, r5, r3, StandardCharsets.UTF_8);
            this.f1614l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 >= 0) goto L15;
            throw ps1.g();
        L15:
            throw ps1.l();
        }

        @Override // ads_mobile_sdk.c00
        public String w() throws IOException {
            int r3 = q();
            if (r3 <= 0) goto L8;
            int r4 = this.f1613k;
            int r5 = this.f1614l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = p74.a(this.f1610h, r5, r3);
            this.f1614l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 > 0) goto L15;
            throw ps1.g();
        L15:
            throw ps1.l();
        }

        @Override // ads_mobile_sdk.c00
        public int x() throws IOException {
            if (f() == false) goto L6;
            this.f1616n = 0;
            return 0;
        L6:
            int r3 = q();
            this.f1616n = r3;
            if (sd4.a(r3) == 0) goto L11;
            return this.f1616n;
        L11:
            throw ps1.c();
        }

        @Override // ads_mobile_sdk.c00
        public int y() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public long z() throws IOException {
            return F();
        }

        private a(byte[] r3, int r4, int r5, boolean r6) {
            super(null);
            this.f1618p = Integer.MAX_VALUE;
            this.f1610h = r3;
            int r7 = r5 + r4;
            this.f1611i = r7;
            this.f1613k = r7;
            this.f1614l = r4;
            this.f1615m = r4;
            this.f1612j = r6;
        }

        private void i(int r3) {
            this.f1618p = r3;
            int r4 = this.f1611i;
            if (r3 > r4) goto L6;
            this.f1613k = r3;
            return;
        L6:
            this.f1613k = r4;
        }

        @Override // ads_mobile_sdk.c00
        public int e(int r3) throws ps1 {
            if (r3 < 0) goto L17;
            int r4 = this.f1614l;
            int r5 = r4 + r3;
            if (r5 >= 0) goto L10;
            int r6 = r4 - this.f1615m;
            r5 = Integer.MAX_VALUE;
            if (r3 <= (Integer.MAX_VALUE - r6)) goto L10;
            throw ps1.k();
        L10:
            int r7 = this.f1618p;
            if (r5 > r7) goto L15;
            i(r5);
            return r7;
        L15:
            throw ps1.l();
        L17:
            throw ps1.g();
        }

        public byte[] h(int r3) throws IOException {
            if (r3 <= 0) goto L7;
            int r4 = this.f1613k;
            int r5 = this.f1614l;
            if (r3 > (r4 - r5)) goto L7;
            int r6 = r3 + r5;
            this.f1614l = r6;
            return Arrays.copyOfRange(this.f1610h, r5, r6);
        L7:
            if (r3 > 0) goto L14;
            if (r3 != 0) goto L12;
            return rk1.f13845a;
        L12:
            throw ps1.g();
        L14:
            throw ps1.l();
        }

        public void j(int r3) throws IOException {
            if (r3 < 0) goto L7;
            int r4 = this.f1613k;
            int r5 = this.f1614l;
            if (r3 > (r4 - r5)) goto L7;
            this.f1614l = r5 + r3;
            return;
        L7:
            if (r3 >= 0) goto L11;
            throw ps1.g();
        L11:
            throw ps1.l();
        }

        @Override // ads_mobile_sdk.c00
        public void a(boolean r3) {
            this.f1617o = r3;
        }

        @Override // ads_mobile_sdk.c00
        public void c(int r3) {
            i(r3);
        }
    }

    public static final class b extends c00 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InputStream f1619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f1620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f1622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f1623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f1625n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1626o;

        /* synthetic */ b(InputStream r3, int r4, sf4 r5) {
            this(r3, r4);
        }

        private void G() {
            int r3 = this.f1621j + this.f1622k;
            this.f1621j = r3;
            int r4 = this.f1625n + r3;
            int r5 = this.f1626o;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f1622k = r6;
            this.f1621j = r3 - r6;
            return;
        L6:
            this.f1622k = 0;
        }

        private void H() throws IOException {
            if ((this.f1621j - this.f1623l) < 10) goto L6;
            I();
            return;
        L6:
            J();
        }

        private void I() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f1620i;
            int r5 = this.f1623l;
            this.f1623l = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw ps1.f();
        }

        private void J() throws IOException {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (B() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw ps1.f();
        }

        private static int b(InputStream r3) throws IOException {
            return r3.available();
        L4:
            e = move-exception;
            e.j();
            throw e;
        }

        public byte B() throws IOException {
            if (this.f1623l != this.f1621j) goto L5;
            j(1);
        L5:
            byte[] r3 = this.f1620i;
            int r4 = this.f1623l;
            this.f1623l = r4 + 1;
            return r3[r4];
        }

        public int C() throws IOException {
            int r3 = this.f1623l;
            if ((this.f1621j - r3) >= 4) goto L5;
            j(4);
            r3 = this.f1623l;
        L5:
            byte[] r4 = this.f1620i;
            this.f1623l = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        }

        public long D() throws IOException {
            int r3 = this.f1623l;
            if ((this.f1621j - r3) >= 8) goto L5;
            j(8);
            r3 = this.f1623l;
        L5:
            byte[] r4 = this.f1620i;
            this.f1623l = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        }

        public long E() throws IOException {
            int r3 = this.f1623l;
            int r4 = this.f1621j;
            if (r4 == r3) goto L46;
            byte[] r5 = this.f1620i;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f1623l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L46;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f1623l = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L18;
            r10 = r12 ^ 16256;
            r8 = r11;
            goto L43
        L18:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L21;
            long r15 = (-2080896) ^ r14;
            r8 = r13;
            r10 = r15;
            goto L43
        L21:
            long r16 = r14;
            r8 = r3 + 5;
            long r17 = r16 ^ (((long) r5[r13]) << 28);
            if (r17 < 0) goto L25;
            long r18 = 266354560;
        L24:
            r10 = r17 ^ r18;
            goto L43
        L25:
            int r19 = r3 + 6;
            long r20 = r17 ^ (((long) r5[r8]) << 35);
            if (r20 >= 0) goto L29;
            long r21 = -34093383808L;
        L28:
            r10 = r20 ^ r21;
            r8 = r19;
            goto L43
        L29:
            r8 = r3 + 7;
            r17 = r20 ^ (((long) r5[r19]) << 42);
            if (r17 < 0) goto L32;
            r18 = 4363953127296L;
            goto L24
        L32:
            r19 = r3 + 8;
            r20 = r17 ^ (((long) r5[r8]) << 49);
            if (r20 >= 0) goto L35;
            r21 = -558586000294016L;
            goto L28
        L35:
            r8 = r3 + 9;
            r17 = r20 ^ (((long) r5[r19]) << 56);
            if (r17 < 0) goto L38;
            r18 = 71499008037633920L;
            goto L24
        L38:
            byte r22 = r5[r8];
            long r23 = r17 ^ (((long) r22) << 63);
            if (r23 < 0) goto L46;
            int r24 = r3 + 10;
            if (r22 < 0) goto L46;
            r10 = r23 ^ (-9151873028817141888L);
            r8 = r24;
        L46:
            return F();
        }

        public long F() throws IOException {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = B();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw ps1.f();
        }

        @Override // ads_mobile_sdk.c00
        public void a(boolean r3) {
        }

        @Override // ads_mobile_sdk.c00
        public int c() {
            int r3 = this.f1626o;
            if (r3 != Integer.MAX_VALUE) goto L7;
            return -1;
        L7:
            return r3 - (this.f1625n + this.f1623l);
        }

        @Override // ads_mobile_sdk.c00
        public int e() {
            return this.f1625n + this.f1623l;
        }

        @Override // ads_mobile_sdk.c00
        public boolean f() throws IOException {
            if (this.f1623l == this.f1621j) goto L5;
            return false;
        L5:
            if (m(1) == true) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // ads_mobile_sdk.c00
        public boolean g(int r5) throws IOException {
            int r3 = sd4.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            k(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            k(q());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            b();
            return false;
        L11:
            if (r3 != 5) goto L15;
            k(4);
            return true;
        L15:
            throw ps1.e();
        L18:
            A();
            a(sd4.a(sd4.a(r5), 4));
            return true;
        L24:
            H();
            return true;
        }

        @Override // ads_mobile_sdk.c00
        public boolean h() throws IOException {
            if (E() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // ads_mobile_sdk.c00
        public ev i() throws IOException {
            return b(false);
        }

        @Override // ads_mobile_sdk.c00
        public double j() throws IOException {
            return Double.longBitsToDouble(D());
        }

        @Override // ads_mobile_sdk.c00
        public int k() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public int l() throws IOException {
            return C();
        }

        @Override // ads_mobile_sdk.c00
        public long m() throws IOException {
            return D();
        }

        @Override // ads_mobile_sdk.c00
        public float n() throws IOException {
            return Float.intBitsToFloat(C());
        }

        @Override // ads_mobile_sdk.c00
        public int o() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public long p() throws IOException {
            return E();
        }

        @Override // ads_mobile_sdk.c00
        public int q() throws IOException {
            int r3 = this.f1623l;
            int r4 = this.f1621j;
            if (r4 == r3) goto L35;
            byte[] r5 = this.f1620i;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f1623l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L35;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L39:
            this.f1623l = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L19;
            r10 = r12 ^ 16256;
        L18:
            r8 = r11;
            goto L39
        L19:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L22;
            r10 = (-2080896) ^ r14;
            r8 = r13;
            goto L39
        L22:
            r11 = r3 + 5;
            byte r15 = r5[r13];
            int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L38;
            int r17 = r3 + 6;
            if (r5[r11] >= 0) goto L37;
            r11 = r3 + 7;
            if (r5[r17] >= 0) goto L38;
            r17 = r3 + 8;
            if (r5[r11] >= 0) goto L37;
            r11 = r3 + 9;
            if (r5[r17] >= 0) goto L38;
            int r18 = r3 + 10;
            if (r5[r11] < 0) goto L35;
            r11 = r18;
        L37:
            r11 = r17;
        L38:
            r10 = r16;
        L35:
            return (int) F();
        }

        @Override // ads_mobile_sdk.c00
        public int r() throws IOException {
            return C();
        }

        @Override // ads_mobile_sdk.c00
        public long s() throws IOException {
            return D();
        }

        @Override // ads_mobile_sdk.c00
        public int t() throws IOException {
            return c00.b(q());
        }

        @Override // ads_mobile_sdk.c00
        public long u() throws IOException {
            return c00.a(E());
        }

        @Override // ads_mobile_sdk.c00
        public String v() throws IOException {
            int r3 = q();
            if (r3 <= 0) goto L8;
            int r4 = this.f1621j;
            int r5 = this.f1623l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f1620i, r5, r3, StandardCharsets.UTF_8);
            this.f1623l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 < 0) goto L19;
            if (r3 > this.f1621j) goto L17;
            j(r3);
            String r7 = new String(this.f1620i, this.f1623l, r3, StandardCharsets.UTF_8);
            this.f1623l += r3;
            return r7;
        L17:
            return new String(b(r3, false), StandardCharsets.UTF_8);
        L19:
            throw ps1.g();
        }

        @Override // ads_mobile_sdk.c00
        public String w() throws IOException {
            int r3 = q();
            int r4 = this.f1623l;
            int r5 = this.f1621j;
            if (r3 > (r5 - r4)) goto L6;
            if (r3 <= 0) goto L6;
            byte[] r6 = this.f1620i;
            this.f1623l = r4 + r3;
        L15:
            return p74.a(r6, r4, r3);
        L6:
            if (r3 != 0) goto L9;
            return "";
        L9:
            if (r3 < 0) goto L17;
            r4 = 0;
            if (r3 > r5) goto L13;
            j(r3);
            r6 = this.f1620i;
            this.f1623l = r3;
            goto L15
        L13:
            r6 = b(r3, false);
            goto L15
        L17:
            throw ps1.g();
        }

        @Override // ads_mobile_sdk.c00
        public int x() throws IOException {
            if (f() == false) goto L6;
            this.f1624m = 0;
            return 0;
        L6:
            int r3 = q();
            this.f1624m = r3;
            if (sd4.a(r3) == 0) goto L11;
            return this.f1624m;
        L11:
            throw ps1.c();
        }

        @Override // ads_mobile_sdk.c00
        public int y() throws IOException {
            return q();
        }

        @Override // ads_mobile_sdk.c00
        public long z() throws IOException {
            return E();
        }

        private b(InputStream r3, int r4) {
            super(null);
            this.f1626o = Integer.MAX_VALUE;
            rk1.a(r3, "input");
            if (r4 >= 8) goto L5;
            r4 = 8;
        L5:
            this.f1619h = r3;
            this.f1620i = new byte[r4];
            this.f1621j = 0;
            this.f1623l = 0;
            this.f1625n = 0;
        }

        private static boolean a(int r3, int r4, int r5) {
            if (r5 >= r3) goto L4;
            return true;
        L4:
            if (r4 > (r5 - r3)) goto L10;
            return false;
        L10:
            return true;
        }

        private byte[] h(int r6) throws IOException {
            if (r6 == 0) goto L4;
            if (r6 < 0) goto L33;
            int r3 = this.f1625n + this.f1623l;
            if (a(r3, r6, this.f1607d) == true) goto L31;
            if (a(r3, r6, this.f1626o) == false) goto L15;
            int r7 = this.f1626o;
            if (r7 < r3) goto L14;
            k(r7 - r3);
        L14:
            throw ps1.l();
        L15:
            int r4 = this.f1621j - this.f1623l;
            int r5 = r6 - r4;
            if (r5 >= 4096) goto L18;
        L22:
            byte[] r8 = new byte[r6];
            System.arraycopy(this.f1620i, this.f1623l, r8, 0, r4);
            this.f1625n += this.f1621j;
            this.f1623l = 0;
            this.f1621j = 0;
        L23:
            if (r4 >= r6) goto L29;
            int r9 = a(this.f1619h, r8, r4, r6 - r4);
            if (r9 == (-1)) goto L28;
            this.f1625n += r9;
            r4 = r4 + r9;
            goto L23
        L28:
            throw ps1.l();
        L29:
            return r8;
        L18:
            if (r5 <= b(this.f1619h)) goto L22;
            return null;
        L31:
            throw ps1.k();
        L33:
            throw ps1.g();
        L4:
            return rk1.f13845a;
        }

        private List<byte[]> i(int r7) throws IOException {
            ArrayList r3 = new ArrayList();
        L3:
            if (r7 <= 0) goto L12;
            int r4 = Math.min(r7, 4096);
            byte[] r5 = new byte[r4];
            int r6 = 0;
        L5:
            if (r6 >= r4) goto L11;
            int r8 = a(this.f1619h, r5, r6, r4 - r6);
            if (r8 == (-1)) goto L10;
            this.f1625n += r8;
            r6 = r6 + r8;
            goto L5
        L10:
            throw ps1.l();
        L11:
            r7 = r7 - r4;
            r3.add(r5);
            goto L3
        L12:
            return r3;
        }

        private void j(int r3) throws IOException {
            if (m(r3) == false) goto L5;
            return;
        L5:
            if (a(this.f1625n + this.f1623l, r3, this.f1607d) == false) goto L9;
            throw ps1.k();
        L9:
            throw ps1.l();
        }

        private void l(int r8) throws IOException {
            if (r8 < 0) goto L38;
            int r3 = this.f1625n + this.f1623l;
            if (a(r3, r8, this.f1607d) == true) goto L36;
            if (a(r3, r8, this.f1626o) == false) goto L12;
            int r9 = this.f1626o;
            if (r9 < r3) goto L11;
            k(r9 - r3);
        L11:
            throw ps1.l();
        L12:
            int r4 = this.f1625n;
            int r5 = this.f1623l;
            this.f1625n = r4 + r5;
            int r6 = this.f1621j - r5;
            this.f1621j = 0;
            this.f1623l = 0;
        L13:
            if (r6 >= r8) goto L27;
            long r7 = r8 - r6;
            long r10 = a(this.f1619h, r7);     // Catch: Throwable -> L24
            if (r10 < 0) goto L23;
            if (r10 > r7) goto L23;
            if (r10 == 0) goto L27;
            r6 = r6 + ((int) r10);     // Catch: Throwable -> L24
        L23:
            throw new IllegalStateException(String.valueOf(this.f1619h.getClass()) + "#skip returned invalid result: " + r10 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L24
        L24:
            th = move-exception;
            this.f1625n += r6;
            G();
            throw th;
        L27:
            this.f1625n += r6;
            G();
            if (r6 >= r8) goto L46;
            int r11 = this.f1621j;
            int r12 = r11 - this.f1623l;
            this.f1623l = r11;
            j(1);
        L30:
            int r13 = r8 - r12;
            int r14 = this.f1621j;
            if (r13 <= r14) goto L33;
            r12 = r12 + r14;
            this.f1623l = r14;
            j(1);
            goto L30
        L33:
            this.f1623l = r13;
            return;
        L46:
            return;
        L36:
            throw ps1.k();
        L38:
            throw ps1.g();
        }

        private boolean m(int r6) throws IOException {
            int r3 = this.f1623l;
            if ((r3 + r6) <= this.f1621j) goto L35;
            int r4 = this.f1625n + r3;
            if (a(r4, r6, this.f1607d) == false) goto L8;
            return false;
        L8:
            if (a(r4, r6, this.f1626o) == false) goto L10;
            return false;
        L10:
            int r5 = this.f1623l;
            if (r5 <= 0) goto L16;
            int r7 = this.f1621j;
            if (r7 <= r5) goto L15;
            byte[] r8 = this.f1620i;
            System.arraycopy(r8, r5, r8, 0, r7 - r5);
        L15:
            this.f1625n += r5;
            this.f1621j -= r5;
            this.f1623l = 0;
        L16:
            int r9 = this.f1621j;
            if (r9 >= r6) goto L32;
            int r10 = (this.f1607d - this.f1625n) - r9;
            if (r10 <= 0) goto L20;
            int r11 = a(this.f1619h, this.f1620i, this.f1621j, Math.min(this.f1620i.length - r9, r10));
            if (r11 == 0) goto L31;
            if (r11 < (-1)) goto L31;
            if (r11 > this.f1620i.length) goto L31;
            if (r11 <= 0) goto L28;
            this.f1621j += r11;
            G();
            goto L16
        L28:
            return false;
        L31:
            throw new IllegalStateException(String.valueOf(this.f1619h.getClass()) + "#read(byte[]) returned invalid result: " + r11 + "\nThe InputStream implementation is buggy.");
        L20:
            return false;
        L32:
            return true;
        L35:
            throw new IllegalStateException("refillBuffer() called when " + r6 + " bytes were already available in buffer");
        }

        @Override // ads_mobile_sdk.c00
        public int e(int r3) throws ps1 {
            if (r3 < 0) goto L14;
            int r4 = this.f1625n + this.f1623l;
            if (r3 > (Integer.MAX_VALUE - r4)) goto L12;
            if (a(r4, r3, this.f1626o) == true) goto L10;
            int r5 = this.f1626o;
            this.f1626o = r4 + r3;
            G();
            return r5;
        L10:
            throw ps1.l();
        L12:
            throw ps1.k();
        L14:
            throw ps1.g();
        }

        public void k(int r3) throws IOException {
            int r4 = this.f1621j;
            int r5 = this.f1623l;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 < 0) goto L7;
            this.f1623l = r5 + r3;
            return;
        L7:
            l(r3);
        }

        @Override // ads_mobile_sdk.c00
        public void a(int r3) throws ps1 {
            if (this.f1624m != r3) goto L6;
            return;
        L6:
            throw ps1.b();
        }

        @Override // ads_mobile_sdk.c00
        public void c(int r3) {
            this.f1626o = r3;
            G();
        }

        private ev b(boolean r4) throws IOException {
            int r3 = q();
            int r5 = this.f1621j;
            int r6 = this.f1623l;
            if (r3 > (r5 - r6)) goto L7;
            if (r3 <= 0) goto L7;
            ev r7 = ev.a(this.f1620i, r6, r3, r4);
            this.f1623l += r3;
            return r7;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return a(r3, r4);
        L14:
            throw ps1.g();
        L9:
            return ev.f4099b;
        }

        private static int a(InputStream r3, byte[] r4, int r5, int r6) throws IOException {
            return r3.read(r4, r5, r6);
        L4:
            e = move-exception;
            e.j();
            throw e;
        }

        private ev a(int r6, boolean r7) throws IOException {
            byte[] r3 = h(r6);
            if (r3 != null) goto L5;
            int r4 = this.f1623l;
            int r5 = this.f1621j;
            int r8 = r5 - r4;
            this.f1625n += r5;
            this.f1623l = 0;
            this.f1621j = 0;
            List<byte[]> r9 = i(r6 - r8);
            byte[] r10 = new byte[r6];
            System.arraycopy(this.f1620i, r4, r10, 0, r8);
            Iterator<byte[]> r11 = r9.iterator();
        L8:
            if (r11.hasNext() == false) goto L10;
            byte[] r12 = r11.next();
            System.arraycopy(r12, 0, r10, r8, r12.length);
            r8 = r8 + r12.length;
            goto L8
        L10:
            if (r7 == false) goto L17;
            if (p74.a(r10) == true) goto L17;
            throw ps1.d();
        L17:
            return ev.b(r10);
        L5:
            return ev.a(r3, r7);
        }

        private byte[] b(int r5, boolean r6) throws IOException {
            byte[] r3 = h(r5);
            if (r3 == null) goto L8;
            if (r6 == true) goto L6;
            return r3;
        L6:
            return (byte[]) r3.clone();
        L8:
            int r7 = this.f1623l;
            int r4 = this.f1621j;
            int r8 = r4 - r7;
            this.f1625n += r4;
            this.f1623l = 0;
            this.f1621j = 0;
            List<byte[]> r9 = i(r5 - r8);
            byte[] r10 = new byte[r5];
            System.arraycopy(this.f1620i, r7, r10, 0, r8);
            Iterator<byte[]> r11 = r9.iterator();
        L10:
            if (r11.hasNext() == false) goto L12;
            byte[] r12 = r11.next();
            System.arraycopy(r12, 0, r10, r8, r12.length);
            r8 = r8 + r12.length;
            goto L10
        L12:
            return r10;
        }

        private static long a(InputStream r3, long r4) throws IOException {
            return r3.skip(r4);
        L4:
            e = move-exception;
            e.j();
            throw e;
        }
    }

    /* synthetic */ c00(sf4 r3) {
        this();
    }

    public static long a(long r4) {
        long r3 = r4 >>> 1;
        return (-(r4 & 1)) ^ r3;
    }

    public static int b(int r3) {
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    public void A() throws IOException {
    L2:
        int r3 = x();
        if (r3 == 0) goto L7;
        a();
        this.f1605b++;
        boolean r4 = g(r3);
        this.f1605b--;
        if (r4 == true) goto L2;
        return;
    }

    public abstract void a(int r3) throws ps1;

    public abstract void a(boolean r3);

    public abstract int c();

    public abstract void c(int r3);

    public final int d() {
        return (this.f1606c - this.f1604a) - this.f1605b;
    }

    public abstract int e();

    public abstract int e(int r3) throws ps1;

    public final int f(int r4) {
        if (r4 < 0) goto L6;
        int r3 = this.f1606c;
        this.f1606c = r4;
        return r3;
    L6:
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + r4);
    }

    public abstract boolean f() throws IOException;

    public final int g() throws IOException {
        int r3 = q();
        a();
        int r4 = e(r3);
        this.f1604a++;
        return r4;
    }

    public abstract boolean g(int r3) throws IOException;

    public abstract boolean h() throws IOException;

    public abstract ev i() throws IOException;

    public abstract double j() throws IOException;

    public abstract int k() throws IOException;

    public abstract int l() throws IOException;

    public abstract long m() throws IOException;

    public abstract float n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract int q() throws IOException;

    public abstract int r() throws IOException;

    public abstract long s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract String v() throws IOException;

    public abstract String w() throws IOException;

    public abstract int x() throws IOException;

    public abstract int y() throws IOException;

    public abstract long z() throws IOException;

    private c00() {
        this.f1606c = f1603g;
        this.f1607d = Integer.MAX_VALUE;
        this.f1609f = false;
    }

    public void a() throws ps1 {
        if ((this.f1604a + this.f1605b) >= this.f1606c) goto L6;
        return;
    L6:
        throw ps1.i();
    }

    public void b() throws ps1 {
        if (this.f1605b != 0) goto L6;
        a(0);
        return;
    }

    public final void d(int r3) throws IOException {
        a(0);
        this.f1604a--;
        if (c() != 0) goto L7;
        c(r3);
        return;
    L7:
        throw ps1.l();
    }

    public static c00 a(InputStream r3) {
        return a(r3, 4096);
    }

    public static c00 a(InputStream r3, int r4) {
        if (r4 <= 0) goto L9;
        if (r3 != null) goto L7;
        return a(rk1.f13845a);
    L7:
        return new b(r3, r4, null);
    L9:
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static c00 a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    public static c00 a(byte[] r3, int r4, int r5) {
        return a(r3, r4, r5, false);
    }

    public static c00 a(Iterable<ByteBuffer> r3, boolean r4) {
        return a(new ws1(r3));
    }

    public static c00 a(byte[] r6, int r7, int r8, boolean r9) {
        a r3 = new a(r6, r7, r8, r9, null);
        r3.e(r8);     // Catch: ps1 -> L5
        return r3;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
