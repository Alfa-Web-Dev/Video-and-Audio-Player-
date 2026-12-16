package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKey;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingParameters;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesCtrHmacStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41391i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f41392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f41396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f41397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f41398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f41399h;

    class AesCtrHmacStreamDecrypter implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKeySpec f41400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretKeySpec f41401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Cipher f41402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Mac f41403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f41404e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AesCtrHmacStreaming f41405f;

        static {
        }

        AesCtrHmacStreamDecrypter(AesCtrHmacStreaming r3) {
            this.f41405f = r3;
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void a(ByteBuffer r3, byte[] r4) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (r3.remaining() != this.f41405f.g()) goto L15;
            if (r3.get() != this.f41405f.g()) goto L13;
            this.f41404e = new byte[7];     // Catch: Throwable -> L10
            byte[] r5 = new byte[AesCtrHmacStreaming.j(this.f41405f)];     // Catch: Throwable -> L10
            r3.get(r5);     // Catch: Throwable -> L10
            r3.get(this.f41404e);     // Catch: Throwable -> L10
            byte[] r6 = AesCtrHmacStreaming.m(this.f41405f, r5, r4);     // Catch: Throwable -> L10
            this.f41400a = AesCtrHmacStreaming.n(this.f41405f, r6);     // Catch: Throwable -> L10
            this.f41401b = AesCtrHmacStreaming.l(this.f41405f, r6);     // Catch: Throwable -> L10
            this.f41402c = AesCtrHmacStreaming.q();     // Catch: Throwable -> L10
            this.f41403d = AesCtrHmacStreaming.o(this.f41405f);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new GeneralSecurityException("Invalid ciphertext");     // Catch: Throwable -> L10
        L15:
            throw new InvalidAlgorithmParameterException("Invalid header length");     // Catch: Throwable -> L10
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void b(ByteBuffer r6, int r7, boolean r8, ByteBuffer r9) {
            monitor-enter(this);
            int r3 = AesCtrHmacStreaming.r(r6).position();     // Catch: Throwable -> L10
            byte[] r10 = AesCtrHmacStreaming.p(this.f41405f, this.f41404e, r7, r8);     // Catch: Throwable -> L10
            int r11 = r6.remaining();     // Catch: Throwable -> L10
            if (r11 < AesCtrHmacStreaming.k(this.f41405f)) goto L15;
            int r4 = r3 + (r11 - AesCtrHmacStreaming.k(this.f41405f));     // Catch: Throwable -> L10
            ByteBuffer r12 = r6.duplicate();     // Catch: Throwable -> L10
            AesCtrHmacStreaming.r(r12).limit(r4);     // Catch: Throwable -> L10
            ByteBuffer r5 = r6.duplicate();     // Catch: Throwable -> L10
            AesCtrHmacStreaming.r(r5).position(r4);     // Catch: Throwable -> L10
            this.f41403d.init(this.f41401b);     // Catch: Throwable -> L10
            this.f41403d.update(r10);     // Catch: Throwable -> L10
            this.f41403d.update(r12);     // Catch: Throwable -> L10
            byte[] r13 = Arrays.copyOf(this.f41403d.doFinal(), AesCtrHmacStreaming.k(this.f41405f));     // Catch: Throwable -> L10
            byte[] r14 = new byte[AesCtrHmacStreaming.k(this.f41405f)];     // Catch: Throwable -> L10
            r5.get(r14);     // Catch: Throwable -> L10
            if (Bytes.b(r14, r13) == false) goto L13;
            AesCtrHmacStreaming.r(r6).limit(r4);     // Catch: Throwable -> L10
            this.f41402c.init(1, this.f41400a, new IvParameterSpec(r10));     // Catch: Throwable -> L10
            this.f41402c.doFinal(r6, r9);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new GeneralSecurityException("Tag mismatch");     // Catch: Throwable -> L10
        L15:
            throw new GeneralSecurityException("Ciphertext too short");     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }
    }

    class AesCtrHmacStreamEncrypter implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKeySpec f41406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SecretKeySpec f41407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Cipher f41408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Mac f41409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f41410e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f41411f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AesCtrHmacStreaming f41412g;

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void a(ByteBuffer r6, boolean r7, ByteBuffer r8) {
            monitor-enter(this);
            int r3 = AesCtrHmacStreaming.r(r8).position();     // Catch: Throwable -> L6
            byte[] r9 = AesCtrHmacStreaming.p(this.f41412g, this.f41410e, this.f41411f, r7);     // Catch: Throwable -> L6
            this.f41408c.init(1, this.f41406a, new IvParameterSpec(r9));     // Catch: Throwable -> L6
            this.f41411f++;     // Catch: Throwable -> L6
            this.f41408c.doFinal(r6, r8);     // Catch: Throwable -> L6
            ByteBuffer r10 = r8.duplicate();     // Catch: Throwable -> L6
            AesCtrHmacStreaming.r(r10).flip();     // Catch: Throwable -> L6
            AesCtrHmacStreaming.r(r10).position(r3);     // Catch: Throwable -> L6
            this.f41409d.init(this.f41407b);     // Catch: Throwable -> L6
            this.f41409d.update(r9);     // Catch: Throwable -> L6
            this.f41409d.update(r10);     // Catch: Throwable -> L6
            r8.put(this.f41409d.doFinal(), 0, AesCtrHmacStreaming.k(this.f41412g));     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void b(ByteBuffer r6, ByteBuffer r7, boolean r8, ByteBuffer r9) {
            monitor-enter(this);
            int r3 = AesCtrHmacStreaming.r(r9).position();     // Catch: Throwable -> L6
            byte[] r10 = AesCtrHmacStreaming.p(this.f41412g, this.f41410e, this.f41411f, r8);     // Catch: Throwable -> L6
            this.f41408c.init(1, this.f41406a, new IvParameterSpec(r10));     // Catch: Throwable -> L6
            this.f41411f++;     // Catch: Throwable -> L6
            this.f41408c.update(r6, r9);     // Catch: Throwable -> L6
            this.f41408c.doFinal(r7, r9);     // Catch: Throwable -> L6
            ByteBuffer r11 = r9.duplicate();     // Catch: Throwable -> L6
            AesCtrHmacStreaming.r(r11).flip();     // Catch: Throwable -> L6
            AesCtrHmacStreaming.r(r11).position(r3);     // Catch: Throwable -> L6
            this.f41409d.init(this.f41407b);     // Catch: Throwable -> L6
            this.f41409d.update(r10);     // Catch: Throwable -> L6
            this.f41409d.update(r11);     // Catch: Throwable -> L6
            r9.put(this.f41409d.doFinal(), 0, AesCtrHmacStreaming.k(this.f41412g));     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        f41391i = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private AesCtrHmacStreaming(AesCtrHmacStreamingKey r8) {
        if (f41391i.h() == false) goto L27;
        this.f41399h = r8.e().d(InsecureSecretKeyAccess.a());
        AesCtrHmacStreamingParameters.HashType r3 = r8.f().e();
        AesCtrHmacStreamingParameters.HashType r4 = AesCtrHmacStreamingParameters.HashType.f41314b;
        String r5 = "HmacSha512";
        if (r3.equals(r4) == false) goto L8;
        String r6 = "HmacSha1";
    L14:
        this.f41398g = r6;
        this.f41392a = r8.f().d();
        if (r8.f().f().equals(r4) == false) goto L18;
        r5 = "HmacSha1";
    L24:
        this.f41393b = r5;
        int r7 = r8.f().g();
        this.f41394c = r7;
        int r9 = r8.f().c();
        this.f41395d = r9;
        this.f41397f = 0;
        this.f41396e = r9 - r7;
        return;
    L18:
        if (r8.f().f().equals(AesCtrHmacStreamingParameters.HashType.f41315c) == false) goto L21;
        r5 = "HmacSha256";
        goto L24
    L21:
        if (r8.f().f().equals(AesCtrHmacStreamingParameters.HashType.f41316d) == true) goto L24;
        r5 = "";
        goto L24
    L8:
        if (r8.f().e().equals(AesCtrHmacStreamingParameters.HashType.f41315c) == false) goto L11;
        r6 = "HmacSha256";
        goto L14
    L11:
        if (r8.f().e().equals(AesCtrHmacStreamingParameters.HashType.f41316d) == false) goto L13;
        r6 = "HmacSha512";
        goto L14
    L13:
        r6 = "";
        goto L14
    L27:
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
    }

    private static Buffer A(ByteBuffer r3) {
        return r3;
    }

    static /* bridge */ /* synthetic */ int j(AesCtrHmacStreaming r3) {
        return r3.f41392a;
    }

    static /* bridge */ /* synthetic */ int k(AesCtrHmacStreaming r3) {
        return r3.f41394c;
    }

    static /* bridge */ /* synthetic */ SecretKeySpec l(AesCtrHmacStreaming r3, byte[] r4) {
        return r3.u(r4);
    }

    static /* bridge */ /* synthetic */ byte[] m(AesCtrHmacStreaming r3, byte[] r4, byte[] r5) {
        return r3.v(r4, r5);
    }

    static /* bridge */ /* synthetic */ SecretKeySpec n(AesCtrHmacStreaming r3, byte[] r4) {
        return r3.w(r4);
    }

    static /* bridge */ /* synthetic */ Mac o(AesCtrHmacStreaming r3) {
        return r3.x();
    }

    static /* bridge */ /* synthetic */ byte[] p(AesCtrHmacStreaming r3, byte[] r4, long r5, boolean r6) {
        return r3.z(r4, r5, r6);
    }

    static /* bridge */ /* synthetic */ Cipher q() {
        return s();
    }

    static /* bridge */ /* synthetic */ Buffer r(ByteBuffer r3) {
        return A(r3);
    }

    private static Cipher s() {
        return (Cipher) EngineFactory.f41517b.a("AES/CTR/NoPadding");
    }

    public static StreamingAead t(AesCtrHmacStreamingKey r3) {
        return new AesCtrHmacStreaming(r3);
    }

    private SecretKeySpec u(byte[] r5) {
        return new SecretKeySpec(r5, this.f41392a, 32, this.f41393b);
    }

    private byte[] v(byte[] r4, byte[] r5) {
        int r3 = this.f41392a + 32;
        return Hkdf.b(this.f41398g, this.f41399h, r4, r5, r3);
    }

    private SecretKeySpec w(byte[] r5) {
        return new SecretKeySpec(r5, 0, this.f41392a, "AES");
    }

    private Mac x() {
        return (Mac) EngineFactory.f41518c.a(this.f41393b);
    }

    private byte[] z(byte[] r3, long r4, boolean r6) {
        ByteBuffer r5 = ByteBuffer.allocate(16);
        r5.order(ByteOrder.BIG_ENDIAN);
        r5.put(r3);
        SubtleUtil.e(r5, r4);
        r5.put(r6 ? 1 : 0);
        r5.putInt(0);
        return r5.array();
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ SeekableByteChannel a(SeekableByteChannel r3, byte[] r4) {
        return super.a(r3, r4);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ ReadableByteChannel b(ReadableByteChannel r3, byte[] r4) {
        return super.b(r3, r4);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ InputStream c(InputStream r3, byte[] r4) {
        return super.c(r3, r4);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int d() {
        return g() + this.f41397f;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int e() {
        return this.f41394c;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int f() {
        return this.f41395d;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int g() {
        return this.f41392a + 8;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int h() {
        return this.f41396e;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public /* bridge */ /* synthetic */ StreamSegmentDecrypter i() {
        return y();
    }

    public AesCtrHmacStreamDecrypter y() {
        return new AesCtrHmacStreamDecrypter(this);
    }
}
