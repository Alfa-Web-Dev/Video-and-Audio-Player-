package kotlin.reflect.jvm.internal.impl.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class CodedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f89403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f89404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f89407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f89408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f89410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f89411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f89412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f89413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f89414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f89415m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private RefillCallback f89416n;

    private interface RefillCallback {
        void onRefill();
    }

    private CodedInputStream(InputStream r3) {
        this.f89410h = false;
        this.f89412j = Integer.MAX_VALUE;
        this.f89414l = 64;
        this.f89415m = 67108864;
        this.f89416n = null;
        this.f89403a = new byte[4096];
        this.f89405c = 0;
        this.f89407e = 0;
        this.f89411i = 0;
        this.f89408f = r3;
        this.f89404b = false;
    }

    public static int B(int r3, InputStream r4) {
        if ((r3 & 128) != 0) goto L5;
        return r3;
    L5:
        int r5 = r3 & 127;
        int r6 = 7;
    L7:
        if (r6 >= 32) goto L17;
        int r7 = r4.read();
        if (r7 == (-1)) goto L15;
        r5 = r5 | ((r7 & 127) << r6);
        if ((r7 & 128) == 0) goto L12;
        r6 = r6 + 7;
        goto L7
    L12:
        return r5;
    L15:
        throw InvalidProtocolBufferException.q();
    L17:
        if (r6 >= 64) goto L27;
        int r8 = r4.read();
        if (r8 == (-1)) goto L25;
        if ((r8 & 128) == 0) goto L22;
        r6 = r6 + 7;
        goto L17
    L22:
        return r5;
    L25:
        throw InvalidProtocolBufferException.q();
    L27:
        throw InvalidProtocolBufferException.k();
    }

    private void N() {
        int r3 = this.f89405c + this.f89406d;
        this.f89405c = r3;
        int r4 = this.f89411i + r3;
        int r5 = this.f89412j;
        if (r4 <= r5) goto L6;
        int r6 = r4 - r5;
        this.f89406d = r6;
        this.f89405c = r3 - r6;
        return;
    L6:
        this.f89406d = 0;
    }

    private void O(int r3) {
        if (T(r3) == false) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.q();
    }

    private void S(int r5) {
        if (r5 < 0) goto L14;
        int r3 = this.f89411i;
        int r4 = this.f89407e;
        int r6 = (r3 + r4) + r5;
        int r7 = this.f89412j;
        if (r6 > r7) goto L11;
        int r8 = this.f89405c;
        int r9 = r8 - r4;
        this.f89407e = r8;
        O(1);
    L6:
        int r10 = r5 - r9;
        int r11 = this.f89405c;
        if (r10 <= r11) goto L9;
        r9 = r9 + r11;
        this.f89407e = r11;
        O(1);
        goto L6
    L9:
        this.f89407e = r10;
        return;
    L11:
        R((r7 - r3) - r4);
        throw InvalidProtocolBufferException.q();
    L14:
        throw InvalidProtocolBufferException.m();
    }

    private boolean T(int r6) {
        int r3 = this.f89407e;
        if ((r3 + r6) > this.f89405c) goto L5;
        StringBuilder r4 = new StringBuilder(77);
        r4.append("refillBuffer() called when ");
        r4.append(r6);
        r4.append(" bytes were already available in buffer");
        throw new IllegalStateException(r4.toString());
    L5:
        if (((this.f89411i + r3) + r6) <= this.f89412j) goto L7;
        return false;
    L7:
        RefillCallback r5 = this.f89416n;
        if (r5 == null) goto L11;
        r5.onRefill();
    L11:
        if (this.f89408f == null) goto L37;
        int r7 = this.f89407e;
        if (r7 <= 0) goto L18;
        int r8 = this.f89405c;
        if (r8 <= r7) goto L17;
        byte[] r9 = this.f89403a;
        System.arraycopy(r9, r7, r9, 0, r8 - r7);
    L17:
        this.f89411i += r7;
        this.f89405c -= r7;
        this.f89407e = 0;
    L18:
        InputStream r10 = this.f89408f;
        byte[] r11 = this.f89403a;
        int r12 = this.f89405c;
        int r13 = r10.read(r11, r12, r11.length - r12);
        if (r13 != 0) goto L21;
    L35:
        StringBuilder r14 = new StringBuilder(102);
        r14.append("InputStream#read(byte[]) returned invalid result: ");
        r14.append(r13);
        r14.append("\nThe InputStream implementation is buggy.");
        throw new IllegalStateException(r14.toString());
    L21:
        if (r13 < (-1)) goto L35;
        if (r13 > this.f89403a.length) goto L35;
        if (r13 <= 0) goto L37;
        this.f89405c += r13;
        if (((this.f89411i + r6) - this.f89415m) > 0) goto L34;
        N();
        if (this.f89405c < r6) goto L32;
        return true;
    L32:
        return T(r6);
    L34:
        throw InvalidProtocolBufferException.p();
    L37:
        return false;
    }

    public static int b(int r3) {
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    public static long c(long r4) {
        long r3 = r4 >>> 1;
        return (-(r4 & 1)) ^ r3;
    }

    private void d(int r3) {
        if ((this.f89405c - this.f89407e) >= r3) goto L6;
        O(r3);
        return;
    }

    public static CodedInputStream g(InputStream r3) {
        return new CodedInputStream(r3);
    }

    static CodedInputStream h(LiteralByteString r3) {
        CodedInputStream r4 = new CodedInputStream(r3);
        r4.j(r3.size());     // Catch: InvalidProtocolBufferException -> L5
        return r4;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    private byte[] x(int r13) {
        if (r13 > 0) goto L8;
        if (r13 != 0) goto L7;
        return Internal.f89452a;
    L7:
        throw InvalidProtocolBufferException.m();
    L8:
        int r3 = this.f89411i;
        int r4 = this.f89407e;
        int r5 = (r3 + r4) + r13;
        int r6 = this.f89412j;
        if (r5 <= r6) goto L11;
        R((r6 - r3) - r4);
        throw InvalidProtocolBufferException.q();
    L11:
        if (r13 >= 4096) goto L14;
        byte[] r7 = new byte[r13];
        int r8 = this.f89405c - r4;
        System.arraycopy(this.f89403a, r4, r7, 0, r8);
        this.f89407e = this.f89405c;
        int r14 = r13 - r8;
        d(r14);
        System.arraycopy(this.f89403a, 0, r7, r8, r14);
        this.f89407e = r14;
        return r7;
    L14:
        int r9 = this.f89405c;
        this.f89411i = r3 + r9;
        this.f89407e = 0;
        this.f89405c = 0;
        int r10 = r9 - r4;
        int r11 = r13 - r10;
        ArrayList r12 = new ArrayList();
    L15:
        if (r11 <= 0) goto L27;
        int r15 = Math.min(r11, 4096);
        byte[] r16 = new byte[r15];
        int r17 = 0;
    L17:
        if (r17 >= r15) goto L26;
        InputStream r18 = this.f89408f;
        if (r18 != null) goto L21;
        int r19 = -1;
    L22:
        if (r19 == (-1)) goto L25;
        this.f89411i += r19;
        r17 = r17 + r19;
        goto L17
    L25:
        throw InvalidProtocolBufferException.q();
    L21:
        r19 = r18.read(r16, r17, r15 - r17);
        goto L22
    L26:
        r11 = r11 - r15;
        r12.add(r16);
        goto L15
    L27:
        byte[] r110 = new byte[r13];
        System.arraycopy(this.f89403a, r4, r110, 0, r10);
        Iterator r20 = r12.iterator();
    L29:
        if (r20.hasNext() == false) goto L31;
        byte[] r21 = (byte[]) r20.next();
        System.arraycopy(r21, 0, r110, r10, r21.length);
        r10 = r10 + r21.length;
        goto L29
    L31:
        return r110;
    }

    public int A() {
        int r3 = this.f89407e;
        int r4 = this.f89405c;
        if (r4 == r3) goto L36;
        byte[] r5 = this.f89403a;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f89407e = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L36;
        int r8 = r3 + 2;
        int r9 = (r5[r6] << 7) ^ r7;
        long r10 = r9;
        if (r10 >= 0) goto L15;
        int r11 = (int) ((-128) ^ r10);
    L40:
        this.f89407e = r8;
        return r11;
    L15:
        int r12 = r3 + 3;
        int r13 = (r5[r8] << 14) ^ r9;
        long r14 = r13;
        if (r14 < 0) goto L19;
        r11 = (int) (16256 ^ r14);
    L18:
        r8 = r12;
        goto L40
    L19:
        int r15 = r3 + 4;
        int r16 = r13 ^ (r5[r12] << 21);
        long r17 = r16;
        if (r17 >= 0) goto L23;
        r11 = (int) ((-2080896) ^ r17);
    L22:
        r8 = r15;
        goto L40
    L23:
        r12 = r3 + 5;
        byte r18 = r5[r15];
        int r19 = (int) (((long) (r16 ^ (r18 << 28))) ^ 266354560);
        if (r18 >= 0) goto L38;
        r15 = r3 + 6;
        if (r5[r12] >= 0) goto L39;
        r12 = r3 + 7;
        if (r5[r15] >= 0) goto L38;
        r15 = r3 + 8;
        if (r5[r12] >= 0) goto L39;
        r12 = r3 + 9;
        if (r5[r15] >= 0) goto L38;
        int r20 = r3 + 10;
        if (r5[r12] < 0) goto L36;
        r8 = r20;
        r11 = r19;
    L39:
        r11 = r19;
    L38:
        r11 = r19;
    L36:
        return (int) D();
    }

    public long C() {
        int r3 = this.f89407e;
        int r4 = this.f89405c;
        if (r4 == r3) goto L41;
        byte[] r5 = this.f89403a;
        int r6 = r3 + 1;
        byte r7 = r5[r3];
        if (r7 < 0) goto L10;
        this.f89407e = r6;
        return r7;
    L10:
        if ((r4 - r6) < 9) goto L41;
        int r8 = r3 + 2;
        long r9 = (r5[r6] << 7) ^ r7;
        if (r9 >= 0) goto L16;
        long r10 = -128;
    L15:
        long r11 = r9 ^ r10;
    L44:
        this.f89407e = r8;
        return r11;
    L16:
        int r12 = r3 + 3;
        long r13 = r9 ^ ((long) (r5[r8] << 14));
        if (r13 < 0) goto L21;
        long r14 = 16256;
    L19:
        r11 = r13 ^ r14;
    L20:
        r8 = r12;
        goto L44
    L21:
        r8 = r3 + 4;
        r9 = r13 ^ ((long) (r5[r12] << 21));
        if (r9 >= 0) goto L24;
        r10 = -2080896;
        goto L15
    L24:
        r12 = r3 + 5;
        r13 = r9 ^ (((long) r5[r8]) << 28);
        if (r13 < 0) goto L27;
        r14 = 266354560;
        goto L19
    L27:
        r8 = r3 + 6;
        r9 = r13 ^ (((long) r5[r12]) << 35);
        if (r9 >= 0) goto L30;
        r10 = -34093383808L;
        goto L15
    L30:
        r12 = r3 + 7;
        r13 = r9 ^ (((long) r5[r8]) << 42);
        if (r13 < 0) goto L33;
        r14 = 4363953127296L;
        goto L19
    L33:
        r8 = r3 + 8;
        r9 = r13 ^ (((long) r5[r12]) << 49);
        if (r9 >= 0) goto L36;
        r10 = -558586000294016L;
        goto L15
    L36:
        r12 = r3 + 9;
        long r15 = (r9 ^ (((long) r5[r8]) << 56)) ^ 71499008037633920L;
        if (r15 >= 0) goto L43;
        r8 = r3 + 10;
        if (r5[r12] < 0) goto L41;
        r11 = r15;
        goto L44
    L43:
        r11 = r15;
    L41:
        return D();
    }

    long D() {
        long r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= 64) goto L10;
        byte r5 = w();
        r3 = r3 | (((long) (r5 & 127)) << r4);
        if ((r5 & 128) == 0) goto L7;
        r4 = r4 + 7;
        goto L4
    L7:
        return r3;
    L10:
        throw InvalidProtocolBufferException.k();
    }

    public int E() {
        return y();
    }

    public long F() {
        return z();
    }

    public int G() {
        return b(A());
    }

    public long H() {
        return c(C());
    }

    public String I() {
        int r3 = A();
        int r4 = this.f89405c;
        int r5 = this.f89407e;
        if (r3 > (r4 - r5)) goto L7;
        if (r3 <= 0) goto L7;
        String r6 = new String(this.f89403a, r5, r3, "UTF-8");
        this.f89407e += r3;
        return r6;
    L7:
        if (r3 != 0) goto L11;
        return "";
    L11:
        return new String(x(r3), "UTF-8");
    }

    public String J() {
        int r3 = A();
        int r4 = this.f89407e;
        if (r3 > (this.f89405c - r4)) goto L6;
        if (r3 <= 0) goto L6;
        byte[] r5 = this.f89403a;
        this.f89407e = r4 + r3;
    L11:
        if (Utf8.f(r5, r4, r4 + r3) == false) goto L15;
        return new String(r5, r4, r3, "UTF-8");
    L15:
        throw InvalidProtocolBufferException.i();
    L6:
        if (r3 != 0) goto L9;
        return "";
    L9:
        r5 = x(r3);
        r4 = 0;
        goto L11
    }

    public int K() {
        if (f() == false) goto L6;
        this.f89409g = 0;
        return 0;
    L6:
        int r3 = A();
        this.f89409g = r3;
        if (WireFormat.a(r3) == 0) goto L11;
        return this.f89409g;
    L11:
        throw InvalidProtocolBufferException.h();
    }

    public int L() {
        return A();
    }

    public long M() {
        return C();
    }

    public boolean P(int r5, CodedOutputStream r6) {
        int r3 = WireFormat.b(r5);
        if (r3 == 0) goto L24;
        if (r3 != 1) goto L6;
        long r4 = z();
        r6.o0(r5);
        r6.V(r4);
        return true;
    L6:
        if (r3 != 2) goto L8;
        ByteString r7 = l();
        r6.o0(r5);
        r6.P(r7);
        return true;
    L8:
        if (r3 == 3) goto L18;
        if (r3 != 4) goto L11;
        return false;
    L11:
        if (r3 != 5) goto L15;
        int r8 = y();
        r6.o0(r5);
        r6.U(r8);
        return true;
    L15:
        throw InvalidProtocolBufferException.j();
    L18:
        r6.o0(r5);
        Q(r6);
        int r9 = WireFormat.c(WireFormat.a(r5), 4);
        a(r9);
        r6.o0(r9);
        return true;
    L24:
        long r10 = t();
        r6.o0(r5);
        r6.z0(r10);
        return true;
    }

    public void Q(CodedOutputStream r3) {
    L2:
        int r4 = K();
        if (r4 == 0) goto L6;
        if (P(r4, r3) == true) goto L2;
        return;
    }

    public void R(int r3) {
        int r4 = this.f89405c;
        int r5 = this.f89407e;
        if (r3 > (r4 - r5)) goto L7;
        if (r3 < 0) goto L7;
        this.f89407e = r5 + r3;
        return;
    L7:
        S(r3);
    }

    public void a(int r3) {
        if (this.f89409g != r3) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.g();
    }

    public int e() {
        int r3 = this.f89412j;
        if (r3 != Integer.MAX_VALUE) goto L7;
        return -1;
    L7:
        return r3 - (this.f89411i + this.f89407e);
    }

    public boolean f() {
        if (this.f89407e == this.f89405c) goto L5;
        return false;
    L5:
        if (T(1) == true) goto L9;
        return true;
    L9:
        return false;
    }

    public void i(int r3) {
        this.f89412j = r3;
        N();
    }

    public int j(int r3) {
        if (r3 < 0) goto L10;
        int r4 = r3 + (this.f89411i + this.f89407e);
        int r5 = this.f89412j;
        if (r4 > r5) goto L8;
        this.f89412j = r4;
        N();
        return r5;
    L8:
        throw InvalidProtocolBufferException.q();
    L10:
        throw InvalidProtocolBufferException.m();
    }

    public boolean k() {
        if (C() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public ByteString l() {
        int r3 = A();
        int r4 = this.f89405c;
        int r5 = this.f89407e;
        if (r3 > (r4 - r5)) goto L13;
        if (r3 <= 0) goto L13;
        if (this.f89404b == true) goto L8;
    L10:
        ByteString r6 = ByteString.g(this.f89403a, r5, r3);
    L11:
        this.f89407e += r3;
        return r6;
    L8:
        if (this.f89410h == false) goto L10;
        r6 = new BoundedByteString(this.f89403a, this.f89407e, r3);
    L13:
        if (r3 != 0) goto L17;
        return ByteString.f89396a;
    L17:
        return new LiteralByteString(x(r3));
    }

    public double m() {
        return Double.longBitsToDouble(z());
    }

    public int n() {
        return A();
    }

    public int o() {
        return y();
    }

    public long p() {
        return z();
    }

    public float q() {
        return Float.intBitsToFloat(y());
    }

    public void r(int r3, MessageLite.Builder r4, ExtensionRegistryLite r5) {
        int r6 = this.f89413k;
        if (r6 >= this.f89414l) goto L7;
        this.f89413k = r6 + 1;
        r4.a(this, r5);
        a(WireFormat.c(r3, 4));
        this.f89413k--;
        return;
    L7:
        throw InvalidProtocolBufferException.n();
    }

    public int s() {
        return A();
    }

    public long t() {
        return C();
    }

    public MessageLite u(Parser r4, ExtensionRegistryLite r5) {
        int r3 = A();
        if (this.f89413k >= this.f89414l) goto L7;
        int r6 = j(r3);
        this.f89413k++;
        MessageLite r7 = (MessageLite) r4.d(this, r5);
        a(0);
        this.f89413k--;
        i(r6);
        return r7;
    L7:
        throw InvalidProtocolBufferException.n();
    }

    public void v(MessageLite.Builder r4, ExtensionRegistryLite r5) {
        int r3 = A();
        if (this.f89413k >= this.f89414l) goto L7;
        int r6 = j(r3);
        this.f89413k++;
        r4.a(this, r5);
        a(0);
        this.f89413k--;
        i(r6);
        return;
    L7:
        throw InvalidProtocolBufferException.n();
    }

    public byte w() {
        if (this.f89407e != this.f89405c) goto L5;
        O(1);
    L5:
        byte[] r3 = this.f89403a;
        int r4 = this.f89407e;
        this.f89407e = r4 + 1;
        return r3[r4];
    }

    public int y() {
        int r3 = this.f89407e;
        if ((this.f89405c - r3) >= 4) goto L5;
        O(4);
        r3 = this.f89407e;
    L5:
        byte[] r4 = this.f89403a;
        this.f89407e = r3 + 4;
        int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
    }

    public long z() {
        int r3 = this.f89407e;
        if ((this.f89405c - r3) >= 8) goto L5;
        O(8);
        r3 = this.f89407e;
    L5:
        byte[] r4 = this.f89403a;
        this.f89407e = r3 + 8;
        long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
        return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
    }

    private CodedInputStream(LiteralByteString r3) {
        this.f89410h = false;
        this.f89412j = Integer.MAX_VALUE;
        this.f89414l = 64;
        this.f89415m = 67108864;
        this.f89416n = null;
        this.f89403a = r3.f89464b;
        int r4 = r3.I();
        this.f89407e = r4;
        this.f89405c = r4 + r3.size();
        this.f89411i = -this.f89407e;
        this.f89408f = null;
        this.f89404b = true;
    }
}
