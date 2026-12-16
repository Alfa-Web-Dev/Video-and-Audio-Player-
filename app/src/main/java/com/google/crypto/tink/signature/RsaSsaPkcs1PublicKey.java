package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPkcs1PublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RsaSsaPkcs1Parameters f40979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f40980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f40981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f40982d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RsaSsaPkcs1Parameters f40983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f40984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f40985c;

        /* synthetic */ Builder(k0 r3) {
            this();
        }

        private Bytes b() {
            if (this.f40983a.f() != RsaSsaPkcs1Parameters.Variant.f40963e) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f40983a.f() == RsaSsaPkcs1Parameters.Variant.f40962d) goto L18;
            if (this.f40983a.f() == RsaSsaPkcs1Parameters.Variant.f40961c) goto L18;
            if (this.f40983a.f() != RsaSsaPkcs1Parameters.Variant.f40960b) goto L16;
            return OutputPrefixUtil.b(this.f40985c.intValue());
        L16:
            throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: " + String.valueOf(this.f40983a.f()));
        L18:
            return OutputPrefixUtil.a(this.f40985c.intValue());
        }

        public RsaSsaPkcs1PublicKey a() {
            if (this.f40983a == null) goto L29;
            BigInteger r3 = this.f40984b;
            if (r3 == null) goto L27;
            int r4 = r3.bitLength();
            int r5 = this.f40983a.d();
            if (r4 != r5) goto L25;
            if (this.f40983a.a() == false) goto L16;
            if (this.f40985c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f40983a.a() == true) goto L23;
            if (this.f40985c == null) goto L23;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            return new RsaSsaPkcs1PublicKey(this.f40983a, this.f40984b, b(), this.f40985c, null);
        L25:
            throw new GeneralSecurityException("Got modulus size " + r4 + ", but parameters requires modulus size " + r5);
        L27:
            throw new GeneralSecurityException("Cannot build without modulus");
        L29:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(Integer r3) {
            this.f40985c = r3;
            return this;
        }

        public Builder d(BigInteger r3) {
            this.f40984b = r3;
            return this;
        }

        public Builder e(RsaSsaPkcs1Parameters r3) {
            this.f40983a = r3;
            return this;
        }

        private Builder() {
            this.f40983a = null;
            this.f40984b = null;
            this.f40985c = null;
        }
    }

    /* synthetic */ RsaSsaPkcs1PublicKey(RsaSsaPkcs1Parameters r3, BigInteger r4, Bytes r5, Integer r6, k0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f40982d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f40981c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return h();
    }

    public boolean f(Key r4) {
        if ((r4 instanceof RsaSsaPkcs1PublicKey) == true) goto L5;
        return false;
    L5:
        RsaSsaPkcs1PublicKey r5 = (RsaSsaPkcs1PublicKey) r4;
        if (r5.f40979a.equals(this.f40979a) == true) goto L8;
    L13:
        return false;
    L8:
        if (r5.f40980b.equals(this.f40980b) == false) goto L13;
        if (Objects.equals(r5.f40982d, this.f40982d) == false) goto L13;
        return true;
    }

    public BigInteger g() {
        return this.f40980b;
    }

    public RsaSsaPkcs1Parameters h() {
        return this.f40979a;
    }

    private RsaSsaPkcs1PublicKey(RsaSsaPkcs1Parameters r3, BigInteger r4, Bytes r5, Integer r6) {
        this.f40979a = r3;
        this.f40980b = r4;
        this.f40981c = r5;
        this.f40982d = r6;
    }
}
