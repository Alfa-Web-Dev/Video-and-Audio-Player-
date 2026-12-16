package com.google.crypto.tink.shaded.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedInputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile int f40073g = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f40077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f40078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40079f;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.CodedInputStream$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40080a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f40081b = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f40081b = r3;
            r3[WireFormat.FieldType.f40759c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L28
        L77:
            f40081b[WireFormat.FieldType.f40760d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L29
        L55:
            f40081b[WireFormat.FieldType.f40761e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L30
        L71:
            f40081b[WireFormat.FieldType.f40762f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L31
        L79:
            f40081b[WireFormat.FieldType.f40763g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L32
        L59:
            f40081b[WireFormat.FieldType.f40764h.ordinal()] = 6;     // Catch: NoSuchFieldError -> L33
        L63:
            f40081b[WireFormat.FieldType.f40765i.ordinal()] = 7;     // Catch: NoSuchFieldError -> L34
        L89:
            f40081b[WireFormat.FieldType.f40766j.ordinal()] = 8;     // Catch: NoSuchFieldError -> L35
        L51:
            f40081b[WireFormat.FieldType.f40770n.ordinal()] = 9;     // Catch: NoSuchFieldError -> L36
        L83:
            f40081b[WireFormat.FieldType.f40771o.ordinal()] = 10;     // Catch: NoSuchFieldError -> L37
        L85:
            f40081b[WireFormat.FieldType.f40773q.ordinal()] = 11;     // Catch: NoSuchFieldError -> L38
        L65:
            f40081b[WireFormat.FieldType.f40774r.ordinal()] = 12;     // Catch: NoSuchFieldError -> L39
        L73:
            f40081b[WireFormat.FieldType.f40775s.ordinal()] = 13;     // Catch: NoSuchFieldError -> L40
        L53:
            f40081b[WireFormat.FieldType.f40776t.ordinal()] = 14;     // Catch: NoSuchFieldError -> L41
        L61:
            f40081b[WireFormat.FieldType.f40767k.ordinal()] = 15;     // Catch: NoSuchFieldError -> L42
        L87:
            f40081b[WireFormat.FieldType.f40768l.ordinal()] = 16;     // Catch: NoSuchFieldError -> L43
        L49:
            f40081b[WireFormat.FieldType.f40769m.ordinal()] = 17;     // Catch: NoSuchFieldError -> L44
        L81:
            f40081b[WireFormat.FieldType.f40772p.ordinal()] = 18;     // Catch: NoSuchFieldError -> L45
        L23:
            int[] r4 = new int[WireFormat.Utf8Validation.values().length];
            f40080a = r4;
            r4[WireFormat.Utf8Validation.f40791a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L46
        L69:
            f40080a[WireFormat.Utf8Validation.f40792b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L47
        L75:
            f40080a[WireFormat.Utf8Validation.f40793c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L48
            return;
        }
    }

    private static final class ArrayDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f40082h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f40083i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f40084j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f40085k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f40086l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f40087m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40088n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f40089o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f40090p;

        /* synthetic */ ArrayDecoder(byte[] r3, int r4, int r5, boolean r6, f r7) {
            this(r3, r4, r5, r6);
        }

        private void R() {
            int r3 = this.f40084j + this.f40085k;
            this.f40084j = r3;
            int r4 = r3 - this.f40087m;
            int r5 = this.f40090p;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f40085k = r6;
            this.f40084j = r3 - r6;
            return;
        L6:
            this.f40085k = 0;
        }

        private void T() {
            if ((this.f40084j - this.f40086l) < 10) goto L6;
            U();
            return;
        L6:
            V();
        }

        private void U() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f40082h;
            int r5 = this.f40086l;
            this.f40086l = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private void V() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (K() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() {
            int r3 = O();
            if (r3 <= 0) goto L8;
            int r4 = this.f40084j;
            int r5 = this.f40086l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f40082h, r5, r3, Internal.f40484a);
            this.f40086l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 >= 0) goto L15;
            throw InvalidProtocolBufferException.m();
        L15:
            throw InvalidProtocolBufferException.s();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() {
            int r3 = O();
            if (r3 <= 0) goto L8;
            int r4 = this.f40084j;
            int r5 = this.f40086l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = Utf8.h(this.f40082h, r5, r3);
            this.f40086l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 > 0) goto L15;
            throw InvalidProtocolBufferException.m();
        L15:
            throw InvalidProtocolBufferException.s();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() {
            if (g() == false) goto L6;
            this.f40088n = 0;
            return 0;
        L6:
            int r3 = O();
            this.f40088n = r3;
            if (WireFormat.a(r3) == 0) goto L11;
            return this.f40088n;
        L11:
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int r5) {
            int r3 = WireFormat.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            S(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            S(O());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            c();
            return false;
        L11:
            if (r3 != 5) goto L15;
            S(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.j();
        L18:
            J();
            a(WireFormat.c(WireFormat.a(r5), 4));
            return true;
        L24:
            T();
            return true;
        }

        public byte K() {
            int r3 = this.f40086l;
            if (r3 == this.f40084j) goto L7;
            byte[] r4 = this.f40082h;
            this.f40086l = r3 + 1;
            return r4[r3];
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public byte[] L(int r3) {
            if (r3 <= 0) goto L7;
            int r4 = this.f40084j;
            int r5 = this.f40086l;
            if (r3 > (r4 - r5)) goto L7;
            int r6 = r3 + r5;
            this.f40086l = r6;
            return Arrays.copyOfRange(this.f40082h, r5, r6);
        L7:
            if (r3 > 0) goto L14;
            if (r3 != 0) goto L12;
            return Internal.f40486c;
        L12:
            throw InvalidProtocolBufferException.m();
        L14:
            throw InvalidProtocolBufferException.s();
        }

        public int M() {
            int r3 = this.f40086l;
            if ((this.f40084j - r3) < 4) goto L7;
            byte[] r4 = this.f40082h;
            this.f40086l = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public long N() {
            int r3 = this.f40086l;
            if ((this.f40084j - r3) < 8) goto L7;
            byte[] r4 = this.f40082h;
            this.f40086l = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public int O() {
            int r3 = this.f40086l;
            int r4 = this.f40084j;
            if (r4 == r3) goto L36;
            byte[] r5 = this.f40082h;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f40086l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.f40086l = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L19;
            r10 = r12 ^ 16256;
        L18:
            r8 = r11;
            goto L40
        L19:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L23;
            r10 = (-2080896) ^ r14;
        L22:
            r8 = r13;
            goto L40
        L23:
            r11 = r3 + 5;
            byte r15 = r5[r13];
            int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L38;
            r13 = r3 + 6;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 7;
            if (r5[r13] >= 0) goto L38;
            r13 = r3 + 8;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 9;
            if (r5[r13] >= 0) goto L38;
            int r17 = r3 + 10;
            if (r5[r11] < 0) goto L36;
            r8 = r17;
            r10 = r16;
        L39:
            r10 = r16;
        L38:
            r10 = r16;
        L36:
            return (int) Q();
        }

        public long P() {
            int r3 = this.f40086l;
            int r4 = this.f40084j;
            if (r4 == r3) goto L40;
            byte[] r5 = this.f40082h;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f40086l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f40086l = r8;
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
            long r22 = (r20 ^ (((long) r5[r19]) << 56)) ^ 71499008037633920L;
            if (r22 >= 0) goto L42;
            int r23 = r3 + 10;
            if (r5[r8] < 0) goto L40;
            r8 = r23;
        L42:
            r10 = r22;
        L40:
            return Q();
        }

        long Q() {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = K();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        public void S(int r3) {
            if (r3 < 0) goto L7;
            int r4 = this.f40084j;
            int r5 = this.f40086l;
            if (r3 > (r4 - r5)) goto L7;
            this.f40086l = r5 + r3;
            return;
        L7:
            if (r3 >= 0) goto L11;
            throw InvalidProtocolBufferException.m();
        L11:
            throw InvalidProtocolBufferException.s();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int r3) {
            if (this.f40088n != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return this.f40086l - this.f40087m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            if (this.f40086l != this.f40084j) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int r3) {
            this.f40090p = r3;
            R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int r3) {
            if (r3 < 0) goto L14;
            int r4 = r3 + f();
            if (r4 < 0) goto L12;
            int r5 = this.f40090p;
            if (r4 > r5) goto L10;
            this.f40090p = r4;
            R();
            return r5;
        L10:
            throw InvalidProtocolBufferException.s();
        L12:
            throw InvalidProtocolBufferException.r();
        L14:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            if (P() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() {
            int r3 = O();
            if (r3 <= 0) goto L14;
            int r4 = this.f40084j;
            int r5 = this.f40086l;
            if (r3 > (r4 - r5)) goto L14;
            if (this.f40083i == true) goto L9;
        L11:
            ByteString r6 = ByteString.v(this.f40082h, r5, r3);
        L12:
            this.f40086l += r3;
            return r6;
        L9:
            if (this.f40089o == false) goto L11;
            r6 = ByteString.b0(this.f40082h, r5, r3);
        L14:
            if (r3 != 0) goto L18;
            return ByteString.f40052b;
        L18:
            return ByteString.Z(L(r3));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return M();
        }

        private ArrayDecoder(byte[] r3, int r4, int r5, boolean r6) {
            super(null);
            this.f40090p = Integer.MAX_VALUE;
            this.f40082h = r3;
            this.f40084j = r5 + r4;
            this.f40086l = r4;
            this.f40087m = r4;
            this.f40083i = r6;
        }
    }

    private static final class IterableDirectByteBufferDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Iterable f40091h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Iterator f40092i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private ByteBuffer f40093j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final boolean f40094k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f40095l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f40096m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40097n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f40098o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f40099p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40100q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f40101r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f40102s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f40103t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f40104u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f40105v;

        /* synthetic */ IterableDirectByteBufferDecoder(Iterable r3, int r4, boolean r5, f r6) {
            this(r3, r4, r5);
        }

        private long K() {
            return this.f40105v - this.f40102s;
        }

        private void L() {
            if (this.f40092i.hasNext() == false) goto L7;
            Y();
            return;
        L7:
            throw InvalidProtocolBufferException.s();
        }

        private void N(byte[] r10, int r11, int r12) {
            if (r12 >= 0) goto L4;
        L11:
            if (r12 > 0) goto L17;
            if (r12 != 0) goto L15;
            return;
        L15:
            throw InvalidProtocolBufferException.m();
        L17:
            throw InvalidProtocolBufferException.s();
        L4:
            if (r12 > U()) goto L11;
            int r3 = r12;
        L6:
            if (r3 <= 0) goto L21;
            if (K() != 0) goto L10;
            L();
        L10:
            int r4 = Math.min(r3, (int) K());
            long r7 = r4;
            UnsafeUtil.p(this.f40102s, r10, (r12 - r3) + r11, r7);
            r3 = r3 - r4;
            this.f40102s += r7;
            goto L6
        }

        private void T() {
            int r3 = this.f40096m + this.f40097n;
            this.f40096m = r3;
            int r4 = r3 - this.f40101r;
            int r5 = this.f40098o;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f40097n = r6;
            this.f40096m = r3 - r6;
            return;
        L6:
            this.f40097n = 0;
        }

        private int U() {
            return (int) ((((long) (this.f40096m - this.f40100q)) - this.f40102s) + this.f40103t);
        }

        private void W() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (M() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private ByteBuffer X(int r4, int r5) {
            int r3 = this.f40093j.position();
            int r6 = this.f40093j.limit();
            ByteBuffer r7 = this.f40093j;
            r7.position(r4);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(r5);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.f40093j.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.position(r3);
            r7.limit(r6);
            return r8;
        L6:
            th = move-exception;
            r7.position(r3);
            r7.limit(r6);
            throw th;
        L9:
            throw InvalidProtocolBufferException.s();     // Catch: Throwable -> L6
        }

        private void Y() {
            ByteBuffer r3 = (ByteBuffer) this.f40092i.next();
            this.f40093j = r3;
            this.f40100q += (int) (this.f40102s - this.f40103t);
            long r4 = r3.position();
            this.f40102s = r4;
            this.f40103t = r4;
            this.f40105v = this.f40093j.limit();
            long r5 = UnsafeUtil.k(this.f40093j);
            this.f40104u = r5;
            this.f40102s += r5;
            this.f40103t += r5;
            this.f40105v += r5;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() {
            int r3 = Q();
            if (r3 <= 0) goto L8;
            long r6 = r3;
            long r4 = this.f40105v;
            long r5 = this.f40102s;
            if (r6 > (r4 - r5)) goto L8;
            byte[] r7 = new byte[r3];
            UnsafeUtil.p(r5, r7, 0, r6);
            String r8 = new String(r7, Internal.f40484a);
            this.f40102s += r6;
            return r8;
        L8:
            if (r3 > 0) goto L10;
        L13:
            if (r3 != 0) goto L16;
            return "";
        L16:
            if (r3 >= 0) goto L20;
            throw InvalidProtocolBufferException.m();
        L20:
            throw InvalidProtocolBufferException.s();
        L10:
            if (r3 > U()) goto L13;
            byte[] r9 = new byte[r3];
            N(r9, 0, r3);
            return new String(r9, Internal.f40484a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() {
            int r3 = Q();
            if (r3 <= 0) goto L8;
            long r4 = r3;
            long r5 = this.f40105v;
            long r6 = this.f40102s;
            if (r4 > (r5 - r6)) goto L8;
            String r7 = Utf8.g(this.f40093j, (int) (r6 - this.f40103t), r3);
            this.f40102s += r4;
            return r7;
        L8:
            if (r3 >= 0) goto L10;
        L13:
            if (r3 != 0) goto L16;
            return "";
        L16:
            if (r3 > 0) goto L20;
            throw InvalidProtocolBufferException.m();
        L20:
            throw InvalidProtocolBufferException.s();
        L10:
            if (r3 > U()) goto L13;
            byte[] r8 = new byte[r3];
            N(r8, 0, r3);
            return Utf8.h(r8, 0, r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() {
            if (g() == false) goto L6;
            this.f40099p = 0;
            return 0;
        L6:
            int r3 = Q();
            this.f40099p = r3;
            if (WireFormat.a(r3) == 0) goto L11;
            return this.f40099p;
        L11:
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int r5) {
            int r3 = WireFormat.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            V(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            V(Q());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            c();
            return false;
        L11:
            if (r3 != 5) goto L15;
            V(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.j();
        L18:
            J();
            a(WireFormat.c(WireFormat.a(r5), 4));
            return true;
        L24:
            W();
            return true;
        }

        public byte M() {
            if (K() != 0) goto L5;
            L();
        L5:
            long r3 = this.f40102s;
            this.f40102s = 1 + r3;
            return UnsafeUtil.x(r3);
        }

        public int O() {
            if (K() < 4) goto L7;
            long r3 = this.f40102s;
            this.f40102s = 4 + r3;
            int r4 = ((UnsafeUtil.x(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.x(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.x(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.x(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            return (((M() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((M() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((M() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((M() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }

        public long P() {
            if (K() < 8) goto L7;
            long r13 = this.f40102s;
            this.f40102s = 8 + r13;
            long r3 = ((long) UnsafeUtil.x(r13)) & 255;
            byte r4 = UnsafeUtil.x(1 + r13);
            char r15 = '8';
            long r5 = (((((r3 | ((((long) r4) & 255) << 8)) | ((((long) UnsafeUtil.x(2 + r13)) & 255) << 16)) | ((((long) UnsafeUtil.x(3 + r13)) & 255) << 24)) | ((((long) UnsafeUtil.x(4 + r13)) & 255) << 32)) | ((((long) UnsafeUtil.x(5 + r13)) & 255) << 40)) | ((((long) UnsafeUtil.x(6 + r13)) & 255) << 48);
            byte r6 = UnsafeUtil.x(r13 + 7);
        L6:
            return r5 | ((((long) r6) & 255) << r15);
        L7:
            r15 = '8';
            r5 = ((((((((long) M()) & 255) | ((((long) M()) & 255) << 8)) | ((((long) M()) & 255) << 16)) | ((((long) M()) & 255) << 24)) | ((((long) M()) & 255) << 32)) | ((((long) M()) & 255) << 40)) | ((((long) M()) & 255) << 48);
            r6 = M();
            goto L6
        }

        public int Q() {
            long r3 = this.f40102s;
            if (this.f40105v == r3) goto L36;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.x(r3);
            if (r6 < 0) goto L10;
            this.f40102s++;
            return r6;
        L10:
            if ((this.f40105v - this.f40102s) < 10) goto L36;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L40:
            this.f40102s = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.x(r5) << 14) ^ r7;
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r5 = r9;
            goto L40
        L19:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r12 >= 0) goto L23;
            r8 = (-2080896) ^ r12;
        L22:
            r5 = r11;
            goto L40
        L23:
            r9 = 5 + r3;
            byte r13 = UnsafeUtil.x(r11);
            int r14 = (r12 ^ (r13 << 28)) ^ 266354560;
            if (r13 >= 0) goto L38;
            r11 = 6 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L39;
            r9 = 7 + r3;
            if (UnsafeUtil.x(r11) >= 0) goto L38;
            r11 = 8 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L39;
            r9 = 9 + r3;
            if (UnsafeUtil.x(r11) >= 0) goto L38;
            long r15 = r3 + 10;
            if (UnsafeUtil.x(r9) < 0) goto L36;
            r8 = r14;
            r5 = r15;
        L39:
            r8 = r14;
        L38:
            r8 = r14;
        L36:
            return (int) S();
        }

        public long R() {
            long r3 = this.f40102s;
            if (this.f40105v == r3) goto L41;
            long r4 = r3 + 1;
            byte r6 = UnsafeUtil.x(r3);
            if (r6 < 0) goto L10;
            this.f40102s++;
            return r6;
        L10:
            if ((this.f40105v - this.f40102s) < 10) goto L41;
            long r5 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r6;
            if (r7 >= 0) goto L15;
            long r8 = r7 ^ (-128);
        L44:
            this.f40102s = r5;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = (UnsafeUtil.x(r5) << 14) ^ r7;
            if (r10 < 0) goto L18;
            r8 = r10 ^ 16256;
            r5 = r9;
            goto L44
        L18:
            long r11 = 4 + r3;
            int r12 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r12 >= 0) goto L21;
            r8 = (-2080896) ^ r12;
            r5 = r11;
            goto L44
        L21:
            long r13 = 5 + r3;
            long r14 = (((long) UnsafeUtil.x(r11)) << 28) ^ r12;
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L24:
            r8 = r15 ^ r14;
        L25:
            r5 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r8 = r18 ^ r17;
            r5 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.x(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L24
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            r13 = 9 + r3;
            long r19 = (r17 ^ (((long) UnsafeUtil.x(r16)) << 56)) ^ 71499008037633920L;
            if (r19 >= 0) goto L43;
            long r20 = r3 + 10;
            if (UnsafeUtil.x(r13) < 0) goto L41;
            r5 = r20;
            r8 = r19;
            goto L44
        L43:
            r8 = r19;
        L41:
            return S();
        }

        long S() {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = M();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        public void V(int r7) {
            if (r7 >= 0) goto L4;
        L11:
            if (r7 >= 0) goto L15;
            throw InvalidProtocolBufferException.m();
        L15:
            throw InvalidProtocolBufferException.s();
        L4:
            if (r7 > ((((long) (this.f40096m - this.f40100q)) - this.f40102s) + this.f40103t)) goto L11;
        L5:
            if (r7 <= 0) goto L10;
            if (K() != 0) goto L9;
            L();
        L9:
            int r3 = Math.min(r7, (int) K());
            r7 = r7 - r3;
            this.f40102s += (long) r3;
            goto L5
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int r3) {
            if (this.f40099p != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return (int) ((((long) (this.f40100q - this.f40101r)) + this.f40102s) - this.f40103t);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            if (((((long) this.f40100q) + this.f40102s) - this.f40103t) != this.f40096m) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int r3) {
            this.f40098o = r3;
            T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int r3) {
            if (r3 < 0) goto L10;
            int r4 = r3 + f();
            int r5 = this.f40098o;
            if (r4 > r5) goto L8;
            this.f40098o = r4;
            T();
            return r5;
        L8:
            throw InvalidProtocolBufferException.s();
        L10:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            if (R() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() {
            int r3 = Q();
            if (r3 <= 0) goto L14;
            long r6 = r3;
            long r4 = this.f40105v;
            long r5 = this.f40102s;
            if (r6 > (r4 - r5)) goto L14;
            if (this.f40094k == true) goto L9;
        L12:
            byte[] r7 = new byte[r3];
            UnsafeUtil.p(r5, r7, 0, r6);
            this.f40102s += r6;
            return ByteString.Z(r7);
        L9:
            if (this.f40095l == false) goto L12;
            int r8 = (int) (r5 - this.f40104u);
            ByteString r9 = ByteString.Y(X(r8, r3 + r8));
            this.f40102s += r6;
            return r9;
        L14:
            if (r3 > 0) goto L16;
        L31:
            if (r3 == 0) goto L33;
            if (r3 >= 0) goto L38;
            throw InvalidProtocolBufferException.m();
        L38:
            throw InvalidProtocolBufferException.s();
        L33:
            return ByteString.f40052b;
        L16:
            if (r3 > U()) goto L31;
            if (this.f40094k == true) goto L20;
        L29:
            byte[] r10 = new byte[r3];
            N(r10, 0, r3);
            return ByteString.Z(r10);
        L20:
            if (this.f40095l == false) goto L29;
            ArrayList r11 = new ArrayList();
        L22:
            if (r3 <= 0) goto L28;
            if (K() != 0) goto L26;
            L();
        L26:
            int r12 = Math.min(r3, (int) K());
            int r13 = (int) (this.f40102s - this.f40104u);
            r11.add(ByteString.Y(X(r13, r13 + r12)));
            r3 = r3 - r12;
            this.f40102s += (long) r12;
            goto L22
        L28:
            return ByteString.o(r11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return O();
        }

        private IterableDirectByteBufferDecoder(Iterable r3, int r4, boolean r5) {
            super(null);
            this.f40098o = Integer.MAX_VALUE;
            this.f40096m = r4;
            this.f40091h = r3;
            this.f40092i = r3.iterator();
            this.f40094k = r5;
            this.f40100q = 0;
            this.f40101r = 0;
            if (r4 != 0) goto L6;
            this.f40093j = Internal.f40487d;
            this.f40102s = 0;
            this.f40103t = 0;
            this.f40105v = 0;
            this.f40104u = 0;
            return;
        L6:
            Y();
        }
    }

    private static final class StreamDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InputStream f40106h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f40107i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f40108j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f40109k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f40110l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f40111m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40112n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f40113o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private RefillCallback f40114p;

        private interface RefillCallback {
            void onRefill();
        }

        private class SkippedDataSink implements RefillCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f40115a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ByteArrayOutputStream f40116b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ StreamDecoder f40117c;

            @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.f40116b != null) goto L5;
                this.f40116b = new ByteArrayOutputStream();
            L5:
                this.f40116b.write(StreamDecoder.K(this.f40117c), this.f40115a, StreamDecoder.L(this.f40117c) - this.f40115a);
                this.f40115a = 0;
            }
        }

        /* synthetic */ StreamDecoder(InputStream r3, int r4, f r5) {
            this(r3, r4);
        }

        static /* bridge */ /* synthetic */ byte[] K(StreamDecoder r3) {
            return r3.f40107i;
        }

        static /* bridge */ /* synthetic */ int L(StreamDecoder r3) {
            return r3.f40110l;
        }

        private static int M(InputStream r3) {
            return r3.available();
        L4:
            e = move-exception;
            e.p();
            throw e;
        }

        private static int N(InputStream r3, byte[] r4, int r5, int r6) {
            return r3.read(r4, r5, r6);
        L4:
            e = move-exception;
            e.p();
            throw e;
        }

        private ByteString O(int r6) {
            byte[] r3 = R(r6);
            if (r3 != null) goto L5;
            int r4 = this.f40110l;
            int r5 = this.f40108j;
            int r7 = r5 - r4;
            this.f40112n += r5;
            this.f40110l = 0;
            this.f40108j = 0;
            List r8 = S(r6 - r7);
            byte[] r9 = new byte[r6];
            System.arraycopy(this.f40107i, r4, r9, 0, r7);
            Iterator r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L11;
            byte[] r11 = (byte[]) r10.next();
            System.arraycopy(r11, 0, r9, r7, r11.length);
            r7 = r7 + r11.length;
            goto L8
        L11:
            return ByteString.Z(r9);
        L5:
            return ByteString.u(r3);
        }

        private byte[] Q(int r5, boolean r6) {
            byte[] r3 = R(r5);
            if (r3 == null) goto L8;
            if (r6 == true) goto L6;
            return r3;
        L6:
            return (byte[]) r3.clone();
        L8:
            int r7 = this.f40110l;
            int r4 = this.f40108j;
            int r8 = r4 - r7;
            this.f40112n += r4;
            this.f40110l = 0;
            this.f40108j = 0;
            List r9 = S(r5 - r8);
            byte[] r10 = new byte[r5];
            System.arraycopy(this.f40107i, r7, r10, 0, r8);
            Iterator r11 = r9.iterator();
        L10:
            if (r11.hasNext() == false) goto L12;
            byte[] r12 = (byte[]) r11.next();
            System.arraycopy(r12, 0, r10, r8, r12.length);
            r8 = r8 + r12.length;
            goto L10
        L12:
            return r10;
        }

        private byte[] R(int r6) {
            if (r6 == 0) goto L4;
            if (r6 < 0) goto L30;
            int r3 = this.f40112n;
            int r4 = this.f40110l;
            int r5 = (r3 + r4) + r6;
            if ((r5 - this.f40077d) > 0) goto L28;
            int r7 = this.f40113o;
            if (r5 > r7) goto L25;
            int r8 = this.f40108j - r4;
            int r9 = r6 - r8;
            if (r9 >= 4096) goto L13;
        L17:
            byte[] r10 = new byte[r6];
            System.arraycopy(this.f40107i, this.f40110l, r10, 0, r8);
            this.f40112n += this.f40108j;
            this.f40110l = 0;
            this.f40108j = 0;
        L18:
            if (r8 >= r6) goto L24;
            int r11 = N(this.f40106h, r10, r8, r6 - r8);
            if (r11 == (-1)) goto L23;
            this.f40112n += r11;
            r8 = r8 + r11;
            goto L18
        L23:
            throw InvalidProtocolBufferException.s();
        L24:
            return r10;
        L13:
            if (r9 <= M(this.f40106h)) goto L17;
            return null;
        L25:
            b0((r7 - r3) - r4);
            throw InvalidProtocolBufferException.s();
        L28:
            throw InvalidProtocolBufferException.r();
        L30:
            throw InvalidProtocolBufferException.m();
        L4:
            return Internal.f40486c;
        }

        private List S(int r7) {
            ArrayList r3 = new ArrayList();
        L3:
            if (r7 <= 0) goto L12;
            int r4 = Math.min(r7, 4096);
            byte[] r5 = new byte[r4];
            int r6 = 0;
        L5:
            if (r6 >= r4) goto L11;
            int r8 = this.f40106h.read(r5, r6, r4 - r6);
            if (r8 == (-1)) goto L10;
            this.f40112n += r8;
            r6 = r6 + r8;
            goto L5
        L10:
            throw InvalidProtocolBufferException.s();
        L11:
            r7 = r7 - r4;
            r3.add(r5);
            goto L3
        L12:
            return r3;
        }

        private void Y() {
            int r3 = this.f40108j + this.f40109k;
            this.f40108j = r3;
            int r4 = this.f40112n + r3;
            int r5 = this.f40113o;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f40109k = r6;
            this.f40108j = r3 - r6;
            return;
        L6:
            this.f40109k = 0;
        }

        private void Z(int r3) {
            if (g0(r3) == false) goto L5;
            return;
        L5:
            if (r3 <= ((this.f40077d - this.f40112n) - this.f40110l)) goto L9;
            throw InvalidProtocolBufferException.r();
        L9:
            throw InvalidProtocolBufferException.s();
        }

        private static long a0(InputStream r3, long r4) {
            return r3.skip(r4);
        L4:
            e = move-exception;
            e.p();
            throw e;
        }

        private void c0(int r9) {
            if (r9 < 0) goto L33;
            int r3 = this.f40112n;
            int r4 = this.f40110l;
            int r5 = (r3 + r4) + r9;
            int r6 = this.f40113o;
            if (r5 > r6) goto L30;
            int r7 = 0;
            if (this.f40114p != null) goto L23;
            this.f40112n = r3 + r4;
            int r8 = this.f40108j - r4;
            this.f40108j = 0;
            this.f40110l = 0;
            r7 = r8;
        L8:
            if (r7 >= r9) goto L22;
            long r10 = r9 - r7;
            long r11 = a0(this.f40106h, r10);     // Catch: Throwable -> L19
            if (r11 < 0) goto L18;
            if (r11 > r10) goto L18;
            if (r11 == 0) goto L22;
            r7 = r7 + ((int) r11);     // Catch: Throwable -> L19
        L18:
            throw new IllegalStateException(String.valueOf(this.f40106h.getClass()) + "#skip returned invalid result: " + r11 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            this.f40112n += r7;
            Y();
            throw th;
        L22:
            this.f40112n += r7;
            Y();
        L23:
            if (r7 >= r9) goto L41;
            int r12 = this.f40108j;
            int r13 = r12 - this.f40110l;
            this.f40110l = r12;
            Z(1);
        L25:
            int r14 = r9 - r13;
            int r15 = this.f40108j;
            if (r14 <= r15) goto L28;
            r13 = r13 + r15;
            this.f40110l = r15;
            Z(1);
            goto L25
        L28:
            this.f40110l = r14;
            return;
        L41:
            return;
        L30:
            b0((r6 - r3) - r4);
            throw InvalidProtocolBufferException.s();
        L33:
            throw InvalidProtocolBufferException.m();
        }

        private void d0() {
            if ((this.f40108j - this.f40110l) < 10) goto L6;
            e0();
            return;
        L6:
            f0();
        }

        private void e0() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            byte[] r4 = this.f40107i;
            int r5 = this.f40110l;
            this.f40110l = r5 + 1;
            if (r4[r5] >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private void f0() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (P() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private boolean g0(int r8) {
            int r3 = this.f40110l;
            if ((r3 + r8) <= this.f40108j) goto L38;
            int r4 = this.f40077d;
            int r5 = this.f40112n;
            if (r8 <= ((r4 - r5) - r3)) goto L8;
            return false;
        L8:
            if (((r5 + r3) + r8) <= this.f40113o) goto L10;
            return false;
        L10:
            RefillCallback r6 = this.f40114p;
            if (r6 == null) goto L13;
            r6.onRefill();
        L13:
            int r7 = this.f40110l;
            if (r7 <= 0) goto L19;
            int r9 = this.f40108j;
            if (r9 <= r7) goto L18;
            byte[] r10 = this.f40107i;
            System.arraycopy(r10, r7, r10, 0, r9 - r7);
        L18:
            this.f40112n += r7;
            this.f40108j -= r7;
            this.f40110l = 0;
        L19:
            InputStream r11 = this.f40106h;
            byte[] r12 = this.f40107i;
            int r13 = this.f40108j;
            int r14 = N(r11, r12, r13, Math.min(r12.length - r13, (this.f40077d - this.f40112n) - r13));
            if (r14 == 0) goto L36;
            if (r14 < (-1)) goto L36;
            if (r14 > this.f40107i.length) goto L36;
            if (r14 <= 0) goto L34;
            this.f40108j += r14;
            Y();
            if (this.f40108j < r8) goto L29;
            return true;
        L29:
            if (g0(r8) == true) goto L39;
            return false;
        L39:
            return true;
        L34:
            return false;
        L36:
            throw new IllegalStateException(String.valueOf(this.f40106h.getClass()) + "#read(byte[]) returned invalid result: " + r14 + "\nThe InputStream implementation is buggy.");
        L38:
            throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return U();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(V());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(W());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() {
            int r3 = V();
            if (r3 <= 0) goto L8;
            int r4 = this.f40108j;
            int r5 = this.f40110l;
            if (r3 > (r4 - r5)) goto L8;
            String r6 = new String(this.f40107i, r5, r3, Internal.f40484a);
            this.f40110l += r3;
            return r6;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 < 0) goto L19;
            if (r3 > this.f40108j) goto L17;
            Z(r3);
            String r7 = new String(this.f40107i, this.f40110l, r3, Internal.f40484a);
            this.f40110l += r3;
            return r7;
        L17:
            return new String(Q(r3, false), Internal.f40484a);
        L19:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() {
            int r3 = V();
            int r4 = this.f40110l;
            int r5 = this.f40108j;
            if (r3 > (r5 - r4)) goto L6;
            if (r3 <= 0) goto L6;
            byte[] r6 = this.f40107i;
            this.f40110l = r4 + r3;
        L15:
            return Utf8.h(r6, r4, r3);
        L6:
            if (r3 != 0) goto L9;
            return "";
        L9:
            if (r3 < 0) goto L17;
            r4 = 0;
            if (r3 > r5) goto L13;
            Z(r3);
            r6 = this.f40107i;
            this.f40110l = r3;
            goto L15
        L13:
            r6 = Q(r3, false);
            goto L15
        L17:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() {
            if (g() == false) goto L6;
            this.f40111m = 0;
            return 0;
        L6:
            int r3 = V();
            this.f40111m = r3;
            if (WireFormat.a(r3) == 0) goto L11;
            return this.f40111m;
        L11:
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return W();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int r5) {
            int r3 = WireFormat.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            b0(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            b0(V());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            c();
            return false;
        L11:
            if (r3 != 5) goto L15;
            b0(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.j();
        L18:
            J();
            a(WireFormat.c(WireFormat.a(r5), 4));
            return true;
        L24:
            d0();
            return true;
        }

        public byte P() {
            if (this.f40110l != this.f40108j) goto L5;
            Z(1);
        L5:
            byte[] r3 = this.f40107i;
            int r4 = this.f40110l;
            this.f40110l = r4 + 1;
            return r3[r4];
        }

        public int T() {
            int r3 = this.f40110l;
            if ((this.f40108j - r3) >= 4) goto L5;
            Z(4);
            r3 = this.f40110l;
        L5:
            byte[] r4 = this.f40107i;
            this.f40110l = r3 + 4;
            int r5 = ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r4[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r4[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((r4[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r5;
        }

        public long U() {
            int r3 = this.f40110l;
            if ((this.f40108j - r3) >= 8) goto L5;
            Z(8);
            r3 = this.f40110l;
        L5:
            byte[] r4 = this.f40107i;
            this.f40110l = r3 + 8;
            long r5 = ((((((((long) r4[r3]) & 255) | ((((long) r4[r3 + 1]) & 255) << 8)) | ((((long) r4[r3 + 2]) & 255) << 16)) | ((((long) r4[r3 + 3]) & 255) << 24)) | ((((long) r4[r3 + 4]) & 255) << 32)) | ((((long) r4[r3 + 5]) & 255) << 40)) | ((((long) r4[r3 + 6]) & 255) << 48);
            return ((((long) r4[r3 + 7]) & 255) << 56) | r5;
        }

        public int V() {
            int r3 = this.f40110l;
            int r4 = this.f40108j;
            if (r4 == r3) goto L36;
            byte[] r5 = this.f40107i;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f40110l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L36;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            int r10 = r9 ^ (-128);
        L40:
            this.f40110l = r8;
            return r10;
        L15:
            int r11 = r3 + 3;
            int r12 = (r5[r8] << 14) ^ r9;
            if (r12 < 0) goto L19;
            r10 = r12 ^ 16256;
        L18:
            r8 = r11;
            goto L40
        L19:
            int r13 = r3 + 4;
            int r14 = r12 ^ (r5[r11] << 21);
            if (r14 >= 0) goto L23;
            r10 = (-2080896) ^ r14;
        L22:
            r8 = r13;
            goto L40
        L23:
            r11 = r3 + 5;
            byte r15 = r5[r13];
            int r16 = (r14 ^ (r15 << 28)) ^ 266354560;
            if (r15 >= 0) goto L38;
            r13 = r3 + 6;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 7;
            if (r5[r13] >= 0) goto L38;
            r13 = r3 + 8;
            if (r5[r11] >= 0) goto L39;
            r11 = r3 + 9;
            if (r5[r13] >= 0) goto L38;
            int r17 = r3 + 10;
            if (r5[r11] < 0) goto L36;
            r8 = r17;
            r10 = r16;
        L39:
            r10 = r16;
        L38:
            r10 = r16;
        L36:
            return (int) X();
        }

        public long W() {
            int r3 = this.f40110l;
            int r4 = this.f40108j;
            if (r4 == r3) goto L40;
            byte[] r5 = this.f40107i;
            int r6 = r3 + 1;
            byte r7 = r5[r3];
            if (r7 < 0) goto L10;
            this.f40110l = r6;
            return r7;
        L10:
            if ((r4 - r6) < 9) goto L40;
            int r8 = r3 + 2;
            int r9 = (r5[r6] << 7) ^ r7;
            if (r9 >= 0) goto L15;
            long r10 = r9 ^ (-128);
        L43:
            this.f40110l = r8;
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
            long r22 = (r20 ^ (((long) r5[r19]) << 56)) ^ 71499008037633920L;
            if (r22 >= 0) goto L42;
            int r23 = r3 + 10;
            if (r5[r8] < 0) goto L40;
            r8 = r23;
        L42:
            r10 = r22;
        L40:
            return X();
        }

        long X() {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = P();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int r3) {
            if (this.f40111m != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.g();
        }

        public void b0(int r3) {
            int r4 = this.f40108j;
            int r5 = this.f40110l;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 < 0) goto L7;
            this.f40110l = r5 + r3;
            return;
        L7:
            c0(r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return this.f40112n + this.f40110l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            if (this.f40110l == this.f40108j) goto L5;
            return false;
        L5:
            if (g0(1) == true) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int r3) {
            this.f40113o = r3;
            Y();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int r3) {
            if (r3 < 0) goto L14;
            int r4 = r3 + (this.f40112n + this.f40110l);
            if (r4 < 0) goto L12;
            int r5 = this.f40113o;
            if (r4 > r5) goto L10;
            this.f40113o = r4;
            Y();
            return r5;
        L10:
            throw InvalidProtocolBufferException.s();
        L12:
            throw InvalidProtocolBufferException.r();
        L14:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            if (W() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() {
            int r3 = V();
            int r4 = this.f40108j;
            int r5 = this.f40110l;
            if (r3 > (r4 - r5)) goto L7;
            if (r3 <= 0) goto L7;
            ByteString r6 = ByteString.v(this.f40107i, r5, r3);
            this.f40110l += r3;
            return r6;
        L7:
            if (r3 == 0) goto L9;
            if (r3 < 0) goto L14;
            return O(r3);
        L14:
            throw InvalidProtocolBufferException.m();
        L9:
            return ByteString.f40052b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(U());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return U();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(T());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return W();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return T();
        }

        private StreamDecoder(InputStream r3, int r4) {
            super(null);
            this.f40113o = Integer.MAX_VALUE;
            this.f40114p = null;
            Internal.b(r3, "input");
            this.f40106h = r3;
            this.f40107i = new byte[r4];
            this.f40108j = 0;
            this.f40110l = 0;
            this.f40112n = 0;
        }
    }

    private static final class UnsafeDirectNioDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ByteBuffer f40118h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f40119i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f40120j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f40121k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f40122l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f40123m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40124n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f40125o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f40126p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40127q;

        /* synthetic */ UnsafeDirectNioDecoder(ByteBuffer r3, boolean r4, f r5) {
            this(r3, r4);
        }

        private int K(long r3) {
            return (int) (r3 - this.f40120j);
        }

        static boolean L() {
            return UnsafeUtil.K();
        }

        private void S() {
            long r3 = this.f40121k + ((long) this.f40124n);
            this.f40121k = r3;
            int r4 = (int) (r3 - this.f40123m);
            int r5 = this.f40127q;
            if (r4 <= r5) goto L6;
            int r6 = r4 - r5;
            this.f40124n = r6;
            this.f40121k = r3 - ((long) r6);
            return;
        L6:
            this.f40124n = 0;
        }

        private int T() {
            return (int) (this.f40121k - this.f40122l);
        }

        private void V() {
            if (T() < 10) goto L6;
            W();
            return;
        L6:
            X();
        }

        private void W() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            long r4 = this.f40122l;
            this.f40122l = 1 + r4;
            if (UnsafeUtil.x(r4) >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private void X() {
            int r3 = 0;
        L4:
            if (r3 >= 10) goto L10;
            if (M() >= 0) goto L7;
            r3 = r3 + 1;
            goto L4
        L7:
            return;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        private ByteBuffer Y(long r4, long r6) {
            int r3 = this.f40118h.position();
            int r5 = this.f40118h.limit();
            ByteBuffer r7 = this.f40118h;
            r7.position(K(r4));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.limit(K(r6));     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            ByteBuffer r8 = this.f40118h.slice();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
            r7.position(r3);
            r7.limit(r5);
            return r8;
        L8:
            e = move-exception;
            InvalidProtocolBufferException r9 = InvalidProtocolBufferException.s();     // Catch: Throwable -> L6
            r9.initCause(e);     // Catch: Throwable -> L6
            throw r9;     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            r7.position(r3);
            r7.limit(r5);
            throw th;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long A() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int B() {
            return CodedInputStream.d(P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long C() {
            return CodedInputStream.e(Q());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String D() {
            int r3 = P();
            if (r3 > 0) goto L5;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 >= 0) goto L15;
            throw InvalidProtocolBufferException.m();
        L15:
            throw InvalidProtocolBufferException.s();
        L5:
            if (r3 > T()) goto L8;
            byte[] r4 = new byte[r3];
            long r7 = r3;
            UnsafeUtil.p(this.f40122l, r4, 0, r7);
            String r5 = new String(r4, Internal.f40484a);
            this.f40122l += r7;
            return r5;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public String E() {
            int r3 = P();
            if (r3 > 0) goto L5;
        L8:
            if (r3 != 0) goto L11;
            return "";
        L11:
            if (r3 > 0) goto L15;
            throw InvalidProtocolBufferException.m();
        L15:
            throw InvalidProtocolBufferException.s();
        L5:
            if (r3 > T()) goto L8;
            String r4 = Utf8.g(this.f40118h, K(this.f40122l), r3);
            this.f40122l += (long) r3;
            return r4;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int F() {
            if (g() == false) goto L6;
            this.f40125o = 0;
            return 0;
        L6:
            int r3 = P();
            this.f40125o = r3;
            if (WireFormat.a(r3) == 0) goto L11;
            return this.f40125o;
        L11:
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int G() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long H() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean I(int r5) {
            int r3 = WireFormat.b(r5);
            if (r3 == 0) goto L24;
            if (r3 != 1) goto L6;
            U(8);
            return true;
        L6:
            if (r3 != 2) goto L8;
            U(P());
            return true;
        L8:
            if (r3 == 3) goto L18;
            if (r3 != 4) goto L11;
            c();
            return false;
        L11:
            if (r3 != 5) goto L15;
            U(4);
            return true;
        L15:
            throw InvalidProtocolBufferException.j();
        L18:
            J();
            a(WireFormat.c(WireFormat.a(r5), 4));
            return true;
        L24:
            V();
            return true;
        }

        public byte M() {
            long r3 = this.f40122l;
            if (r3 == this.f40121k) goto L7;
            this.f40122l = 1 + r3;
            return UnsafeUtil.x(r3);
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public int N() {
            long r3 = this.f40122l;
            if ((this.f40121k - r3) < 4) goto L7;
            this.f40122l = 4 + r3;
            int r4 = ((UnsafeUtil.x(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((UnsafeUtil.x(1 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((UnsafeUtil.x(2 + r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
            return ((UnsafeUtil.x(r3 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r4;
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public long O() {
            long r3 = this.f40122l;
            if ((this.f40121k - r3) < 8) goto L7;
            this.f40122l = 8 + r3;
            long r4 = ((((((((long) UnsafeUtil.x(r3)) & 255) | ((((long) UnsafeUtil.x(1 + r3)) & 255) << 8)) | ((((long) UnsafeUtil.x(2 + r3)) & 255) << 16)) | ((((long) UnsafeUtil.x(3 + r3)) & 255) << 24)) | ((((long) UnsafeUtil.x(4 + r3)) & 255) << 32)) | ((((long) UnsafeUtil.x(5 + r3)) & 255) << 40)) | ((((long) UnsafeUtil.x(6 + r3)) & 255) << 48);
            return ((((long) UnsafeUtil.x(r3 + 7)) & 255) << 56) | r4;
        L7:
            throw InvalidProtocolBufferException.s();
        }

        public int P() {
            long r3 = this.f40122l;
            if (this.f40121k == r3) goto L35;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.x(r3);
            if (r5 < 0) goto L10;
            this.f40122l = r4;
            return r5;
        L10:
            if ((this.f40121k - r4) < 9) goto L35;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r5;
            if (r7 >= 0) goto L15;
            int r8 = r7 ^ (-128);
        L38:
            this.f40122l = r6;
            return r8;
        L15:
            long r9 = 3 + r3;
            int r10 = r7 ^ (UnsafeUtil.x(r6) << 14);
            if (r10 < 0) goto L19;
            r8 = r10 ^ 16256;
        L18:
            r6 = r9;
            goto L38
        L19:
            r6 = 4 + r3;
            int r11 = r10 ^ (UnsafeUtil.x(r9) << 21);
            if (r11 >= 0) goto L22;
            r8 = (-2080896) ^ r11;
            goto L38
        L22:
            r9 = 5 + r3;
            byte r12 = UnsafeUtil.x(r6);
            int r13 = (r11 ^ (r12 << 28)) ^ 266354560;
            if (r12 >= 0) goto L37;
            r6 = 6 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L36;
            r9 = 7 + r3;
            if (UnsafeUtil.x(r6) >= 0) goto L37;
            r6 = 8 + r3;
            if (UnsafeUtil.x(r9) >= 0) goto L36;
            r9 = r3 + 9;
            if (UnsafeUtil.x(r6) >= 0) goto L37;
            r6 = 10 + r3;
            if (UnsafeUtil.x(r9) < 0) goto L35;
        L36:
            r8 = r13;
        L37:
            r8 = r13;
        L35:
            return (int) R();
        }

        public long Q() {
            long r3 = this.f40122l;
            if (this.f40121k == r3) goto L41;
            long r4 = 1 + r3;
            byte r5 = UnsafeUtil.x(r3);
            if (r5 < 0) goto L10;
            this.f40122l = r4;
            return r5;
        L10:
            if ((this.f40121k - r4) < 9) goto L41;
            long r6 = 2 + r3;
            int r7 = (UnsafeUtil.x(r4) << 7) ^ r5;
            if (r7 >= 0) goto L16;
            int r8 = r7 ^ (-128);
        L15:
            long r9 = r8;
        L44:
            this.f40122l = r6;
            return r9;
        L16:
            long r10 = 3 + r3;
            int r11 = r7 ^ (UnsafeUtil.x(r6) << 14);
            if (r11 < 0) goto L19;
            r9 = r11 ^ 16256;
            r6 = r10;
            goto L44
        L19:
            r6 = 4 + r3;
            int r12 = r11 ^ (UnsafeUtil.x(r10) << 21);
            if (r12 >= 0) goto L22;
            r8 = (-2080896) ^ r12;
            goto L15
        L22:
            long r13 = 5 + r3;
            long r14 = ((long) r12) ^ (((long) UnsafeUtil.x(r6)) << 28);
            if (r14 < 0) goto L26;
            long r15 = 266354560;
        L25:
            r9 = r15 ^ r14;
            r6 = r13;
            goto L44
        L26:
            long r16 = 6 + r3;
            long r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 35);
            if (r17 >= 0) goto L30;
            long r18 = -34093383808L;
        L29:
            r9 = r18 ^ r17;
            r6 = r16;
            goto L44
        L30:
            r13 = 7 + r3;
            r14 = r17 ^ (((long) UnsafeUtil.x(r16)) << 42);
            if (r14 < 0) goto L33;
            r15 = 4363953127296L;
            goto L25
        L33:
            r16 = 8 + r3;
            r17 = r14 ^ (((long) UnsafeUtil.x(r13)) << 49);
            if (r17 >= 0) goto L36;
            r18 = -558586000294016L;
            goto L29
        L36:
            long r19 = r3 + 9;
            long r20 = (r17 ^ (((long) UnsafeUtil.x(r16)) << 56)) ^ 71499008037633920L;
            if (r20 >= 0) goto L43;
            long r21 = r3 + 10;
            if (UnsafeUtil.x(r19) < 0) goto L41;
            r6 = r21;
            r9 = r20;
            goto L44
        L43:
            r9 = r20;
            r6 = r19;
        L41:
            return R();
        }

        long R() {
            long r3 = 0;
            int r4 = 0;
        L4:
            if (r4 >= 64) goto L10;
            byte r5 = M();
            r3 = r3 | (((long) (r5 & 127)) << r4);
            if ((r5 & 128) == 0) goto L7;
            r4 = r4 + 7;
            goto L4
        L7:
            return r3;
        L10:
            throw InvalidProtocolBufferException.k();
        }

        public void U(int r5) {
            if (r5 >= 0) goto L4;
        L7:
            if (r5 >= 0) goto L11;
            throw InvalidProtocolBufferException.m();
        L11:
            throw InvalidProtocolBufferException.s();
        L4:
            if (r5 > T()) goto L7;
            this.f40122l += (long) r5;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void a(int r3) {
            if (this.f40125o != r3) goto L6;
            return;
        L6:
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int f() {
            return (int) (this.f40122l - this.f40123m);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean g() {
            if (this.f40122l != this.f40121k) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void o(int r3) {
            this.f40127q = r3;
            S();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int p(int r3) {
            if (r3 < 0) goto L10;
            int r4 = r3 + f();
            int r5 = this.f40127q;
            if (r4 > r5) goto L8;
            this.f40127q = r4;
            S();
            return r5;
        L8:
            throw InvalidProtocolBufferException.s();
        L10:
            throw InvalidProtocolBufferException.m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean q() {
            if (Q() == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public ByteString r() {
            int r3 = P();
            if (r3 > 0) goto L5;
        L14:
            if (r3 == 0) goto L16;
            if (r3 >= 0) goto L21;
            throw InvalidProtocolBufferException.m();
        L21:
            throw InvalidProtocolBufferException.s();
        L16:
            return ByteString.f40052b;
        L5:
            if (r3 > T()) goto L14;
            if (this.f40119i == true) goto L9;
        L12:
            byte[] r4 = new byte[r3];
            long r6 = r3;
            UnsafeUtil.p(this.f40122l, r4, 0, r6);
            this.f40122l += r6;
            return ByteString.Z(r4);
        L9:
            if (this.f40126p == false) goto L12;
            long r5 = this.f40122l;
            long r7 = r3;
            ByteBuffer r8 = Y(r5, r5 + r7);
            this.f40122l += r7;
            return ByteString.Y(r8);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double s() {
            return Double.longBitsToDouble(O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int t() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int u() {
            return N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long v() {
            return O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float w() {
            return Float.intBitsToFloat(N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int x() {
            return P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long y() {
            return Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int z() {
            return N();
        }

        private UnsafeDirectNioDecoder(ByteBuffer r5, boolean r6) {
            super(null);
            this.f40127q = Integer.MAX_VALUE;
            this.f40118h = r5.duplicate();
            long r3 = UnsafeUtil.k(r5);
            this.f40120j = r3;
            this.f40121k = ((long) r5.limit()) + r3;
            long r4 = r3 + ((long) r5.position());
            this.f40122l = r4;
            this.f40123m = r4;
            this.f40119i = r6;
        }
    }

    static {
    }

    /* synthetic */ CodedInputStream(f r3) {
        this();
    }

    public static int d(int r3) {
        int r4 = r3 >>> 1;
        return (-(r3 & 1)) ^ r4;
    }

    public static long e(long r4) {
        long r3 = r4 >>> 1;
        return (-(r4 & 1)) ^ r3;
    }

    public static CodedInputStream h(InputStream r3) {
        return i(r3, 4096);
    }

    public static CodedInputStream i(InputStream r3, int r4) {
        if (r4 <= 0) goto L9;
        if (r3 != null) goto L7;
        return l(Internal.f40486c);
    L7:
        return new StreamDecoder(r3, r4, null);
    L9:
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    static CodedInputStream j(Iterable r5, boolean r6) {
        Iterator r3 = r5.iterator();
        int r4 = 0;
        int r7 = 0;
    L4:
        if (r3.hasNext() == false) goto L13;
        ByteBuffer r8 = (ByteBuffer) r3.next();
        r7 = r7 + r8.remaining();
        if (r8.hasArray() == true) goto L7;
        if (r8.isDirect() == true) goto L10;
        r4 = r4 | 4;
        goto L4
    L10:
        r4 = r4 | 2;
        goto L4
    L7:
        r4 = r4 | 1;
        goto L4
    L13:
        if (r4 != 2) goto L17;
        return new IterableDirectByteBufferDecoder(r5, r7, r6, null);
    L17:
        return h(new IterableByteBufferInputStream(r5));
    }

    static CodedInputStream k(ByteBuffer r3, boolean r4) {
        if (r3.hasArray() == false) goto L7;
        return n(r3.array(), r3.arrayOffset() + r3.position(), r3.remaining(), r4);
    L7:
        if (r3.isDirect() == true) goto L9;
    L12:
        int r5 = r3.remaining();
        byte[] r6 = new byte[r5];
        r3.duplicate().get(r6);
        return n(r6, 0, r5, true);
    L9:
        if (UnsafeDirectNioDecoder.L() == false) goto L12;
        return new UnsafeDirectNioDecoder(r3, r4, null);
    }

    public static CodedInputStream l(byte[] r3) {
        return m(r3, 0, r3.length);
    }

    public static CodedInputStream m(byte[] r3, int r4, int r5) {
        return n(r3, r4, r5, false);
    }

    static CodedInputStream n(byte[] r6, int r7, int r8, boolean r9) {
        ArrayDecoder r3 = new ArrayDecoder(r6, r7, r8, r9, null);
        r3.p(r8);     // Catch: InvalidProtocolBufferException -> L5
        return r3;
    L5:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public abstract long A();

    public abstract int B();

    public abstract long C();

    public abstract String D();

    public abstract String E();

    public abstract int F();

    public abstract int G();

    public abstract long H();

    public abstract boolean I(int r3);

    public void J() {
    L2:
        int r3 = F();
        if (r3 == 0) goto L7;
        b();
        this.f40075b++;
        boolean r4 = I(r3);
        this.f40075b--;
        if (r4 == true) goto L2;
        return;
    }

    public abstract void a(int r3);

    public void b() {
        if ((this.f40074a + this.f40075b) >= this.f40076c) goto L6;
        return;
    L6:
        throw InvalidProtocolBufferException.o();
    }

    public void c() {
        if (this.f40075b != 0) goto L6;
        a(0);
        return;
    }

    public abstract int f();

    public abstract boolean g();

    public abstract void o(int r3);

    public abstract int p(int r3);

    public abstract boolean q();

    public abstract ByteString r();

    public abstract double s();

    public abstract int t();

    public abstract int u();

    public abstract long v();

    public abstract float w();

    public abstract int x();

    public abstract long y();

    public abstract int z();

    private CodedInputStream() {
        this.f40076c = f40073g;
        this.f40077d = Integer.MAX_VALUE;
        this.f40079f = false;
    }
}
