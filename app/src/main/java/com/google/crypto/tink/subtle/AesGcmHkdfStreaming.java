package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKey;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@AccessesPartialKey
public final class AesGcmHkdfStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f41424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f41425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f41428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f41429f;

    class AesGcmHkdfStreamDecrypter implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKeySpec f41430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Cipher f41431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f41432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AesGcmHkdfStreaming f41433d;

        AesGcmHkdfStreamDecrypter(AesGcmHkdfStreaming r3) {
            this.f41433d = r3;
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void a(ByteBuffer r3, byte[] r4) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (r3.remaining() != this.f41433d.g()) goto L15;
            if (r3.get() != this.f41433d.g()) goto L13;
            this.f41432c = new byte[7];     // Catch: Throwable -> L10
            byte[] r5 = new byte[AesGcmHkdfStreaming.j(this.f41433d)];     // Catch: Throwable -> L10
            r3.get(r5);     // Catch: Throwable -> L10
            r3.get(this.f41432c);     // Catch: Throwable -> L10
            this.f41430a = AesGcmHkdfStreaming.k(this.f41433d, r5, r4);     // Catch: Throwable -> L10
            this.f41431b = AesGcmHkdfStreaming.l();     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L13:
            throw new GeneralSecurityException("Invalid ciphertext");     // Catch: Throwable -> L10
        L15:
            throw new InvalidAlgorithmParameterException("Invalid header length");     // Catch: Throwable -> L10
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void b(ByteBuffer r4, int r5, boolean r6, ByteBuffer r7) {
            monitor-enter(this);
            this.f41431b.init(2, this.f41430a, AesGcmHkdfStreaming.m(this.f41432c, r5, r6));     // Catch: Throwable -> L6
            this.f41431b.doFinal(r4, r7);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    class AesGcmHkdfStreamEncrypter implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SecretKeySpec f41434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f41435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f41436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f41437d;

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void a(ByteBuffer r6, boolean r7, ByteBuffer r8) {
            monitor-enter(this);
            this.f41435b.init(1, this.f41434a, AesGcmHkdfStreaming.m(this.f41436c, this.f41437d, r7));     // Catch: Throwable -> L6
            this.f41437d++;     // Catch: Throwable -> L6
            this.f41435b.doFinal(r6, r8);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void b(ByteBuffer r6, ByteBuffer r7, boolean r8, ByteBuffer r9) {
            monitor-enter(this);
            this.f41435b.init(1, this.f41434a, AesGcmHkdfStreaming.m(this.f41436c, this.f41437d, r8));     // Catch: Throwable -> L6
            this.f41437d++;     // Catch: Throwable -> L6
            if (r7.hasRemaining() == false) goto L8;
            this.f41435b.update(r6, r9);     // Catch: Throwable -> L6
            this.f41435b.doFinal(r7, r9);     // Catch: Throwable -> L6
        L9:
            monitor-exit(this);
            return;
        L8:
            this.f41435b.doFinal(r6, r9);     // Catch: Throwable -> L6
        L6:
            th = move-exception;
            throw th;
        }
    }

    private AesGcmHkdfStreaming(AesGcmHkdfStreamingKey r4) {
        this.f41429f = r4.e().d(InsecureSecretKeyAccess.a());
        if (r4.f().e().equals(AesGcmHkdfStreamingParameters.HashType.f41332b) == false) goto L6;
        String r3 = "HmacSha1";
    L11:
        this.f41428e = r3;
        this.f41424a = r4.f().d();
        int r5 = r4.f().c();
        this.f41425b = r5;
        this.f41427d = 0;
        this.f41426c = r5 - 16;
        return;
    L6:
        if (r4.f().e().equals(AesGcmHkdfStreamingParameters.HashType.f41333c) == false) goto L9;
        r3 = "HmacSha256";
        goto L11
    L9:
        if (r4.f().e().equals(AesGcmHkdfStreamingParameters.HashType.f41334d) == false) goto L14;
        r3 = "HmacSha512";
        goto L11
    L14:
        throw new GeneralSecurityException("Unknown HKDF algorithm " + String.valueOf(r4.f().e()));
    }

    static /* bridge */ /* synthetic */ int j(AesGcmHkdfStreaming r3) {
        return r3.f41424a;
    }

    static /* bridge */ /* synthetic */ SecretKeySpec k(AesGcmHkdfStreaming r3, byte[] r4, byte[] r5) {
        return r3.p(r4, r5);
    }

    static /* bridge */ /* synthetic */ Cipher l() {
        return n();
    }

    static /* bridge */ /* synthetic */ GCMParameterSpec m(byte[] r3, long r4, boolean r5) {
        return r(r3, r4, r5);
    }

    private static Cipher n() {
        return (Cipher) EngineFactory.f41517b.a("AES/GCM/NoPadding");
    }

    public static StreamingAead o(AesGcmHkdfStreamingKey r3) {
        return new AesGcmHkdfStreaming(r3);
    }

    private SecretKeySpec p(byte[] r4, byte[] r5) {
        return new SecretKeySpec(Hkdf.b(this.f41428e, this.f41429f, r4, r5, this.f41424a), "AES");
    }

    private static GCMParameterSpec r(byte[] r3, long r4, boolean r5) {
        ByteBuffer r6 = ByteBuffer.allocate(12);
        r6.order(ByteOrder.BIG_ENDIAN);
        r6.put(r3);
        SubtleUtil.e(r6, r4);
        r6.put(r5 ? 1 : 0);
        return new GCMParameterSpec(128, r6.array());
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
        return g() + this.f41427d;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int e() {
        return 16;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int f() {
        return this.f41425b;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int g() {
        return this.f41424a + 8;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int h() {
        return this.f41426c;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public /* bridge */ /* synthetic */ StreamSegmentDecrypter i() {
        return q();
    }

    public AesGcmHkdfStreamDecrypter q() {
        return new AesGcmHkdfStreamDecrypter(this);
    }
}
