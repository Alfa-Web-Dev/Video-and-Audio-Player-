package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPssPublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RsaSsaPssParameters f41030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f41031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f41032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f41033d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RsaSsaPssParameters f41034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f41035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f41036c;

        /* synthetic */ Builder(q0 r3) {
            this();
        }

        private Bytes b() {
            if (this.f41034a.h() != RsaSsaPssParameters.Variant.f41014e) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f41034a.h() == RsaSsaPssParameters.Variant.f41013d) goto L18;
            if (this.f41034a.h() == RsaSsaPssParameters.Variant.f41012c) goto L18;
            if (this.f41034a.h() != RsaSsaPssParameters.Variant.f41011b) goto L16;
            return OutputPrefixUtil.b(this.f41036c.intValue());
        L16:
            throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: " + String.valueOf(this.f41034a.h()));
        L18:
            return OutputPrefixUtil.a(this.f41036c.intValue());
        }

        public RsaSsaPssPublicKey a() {
            if (this.f41034a == null) goto L29;
            BigInteger r3 = this.f41035b;
            if (r3 == null) goto L27;
            int r4 = r3.bitLength();
            int r5 = this.f41034a.d();
            if (r4 != r5) goto L25;
            if (this.f41034a.a() == false) goto L16;
            if (this.f41036c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f41034a.a() == true) goto L23;
            if (this.f41036c == null) goto L23;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            return new RsaSsaPssPublicKey(this.f41034a, this.f41035b, b(), this.f41036c, null);
        L25:
            throw new GeneralSecurityException("Got modulus size " + r4 + ", but parameters requires modulus size " + r5);
        L27:
            throw new GeneralSecurityException("Cannot build without modulus");
        L29:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(Integer r3) {
            this.f41036c = r3;
            return this;
        }

        public Builder d(BigInteger r3) {
            this.f41035b = r3;
            return this;
        }

        public Builder e(RsaSsaPssParameters r3) {
            this.f41034a = r3;
            return this;
        }

        private Builder() {
            this.f41034a = null;
            this.f41035b = null;
            this.f41036c = null;
        }
    }

    /* synthetic */ RsaSsaPssPublicKey(RsaSsaPssParameters r3, BigInteger r4, Bytes r5, Integer r6, q0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f41033d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f41032c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return h();
    }

    public boolean f(Key r4) {
        if ((r4 instanceof RsaSsaPssPublicKey) == true) goto L5;
        return false;
    L5:
        RsaSsaPssPublicKey r5 = (RsaSsaPssPublicKey) r4;
        if (r5.f41030a.equals(this.f41030a) == true) goto L8;
    L13:
        return false;
    L8:
        if (r5.f41031b.equals(this.f41031b) == false) goto L13;
        if (Objects.equals(r5.f41033d, this.f41033d) == false) goto L13;
        return true;
    }

    public BigInteger g() {
        return this.f41031b;
    }

    public RsaSsaPssParameters h() {
        return this.f41030a;
    }

    private RsaSsaPssPublicKey(RsaSsaPssParameters r3, BigInteger r4, Bytes r5, Integer r6) {
        this.f41030a = r3;
        this.f41031b = r4;
        this.f41032c = r5;
        this.f41033d = r6;
    }
}
