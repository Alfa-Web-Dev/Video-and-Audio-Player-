package com.google.crypto.tink.mac;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class HmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f39543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashType f39544d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f39545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f39546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f39547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f39548d;

        /* synthetic */ Builder(i r3) {
            this();
        }

        private static void f(int r3, HashType r4) {
            if (r3 < 10) goto L42;
            if (r4 != HashType.f39549b) goto L12;
            if (r3 > 20) goto L10;
            return;
        L10:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{Integer.valueOf(r3)}));
        L12:
            if (r4 != HashType.f39550c) goto L19;
            if (r3 > 28) goto L17;
            return;
        L17:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{Integer.valueOf(r3)}));
        L19:
            if (r4 != HashType.f39551d) goto L26;
            if (r3 > 32) goto L24;
            return;
        L24:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{Integer.valueOf(r3)}));
        L26:
            if (r4 != HashType.f39552e) goto L33;
            if (r3 > 48) goto L31;
            return;
        L31:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{Integer.valueOf(r3)}));
        L33:
            if (r4 != HashType.f39553f) goto L40;
            if (r3 > 64) goto L38;
            return;
        L38:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{Integer.valueOf(r3)}));
        L40:
            throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
        L42:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public HmacParameters a() {
            Integer r3 = this.f39545a;
            if (r3 == null) goto L23;
            if (this.f39546b == null) goto L21;
            if (this.f39547c == null) goto L19;
            if (this.f39548d == null) goto L17;
            if (r3.intValue() < 16) goto L15;
            f(this.f39546b.intValue(), this.f39547c);
            return new HmacParameters(this.f39545a.intValue(), this.f39546b.intValue(), this.f39548d, this.f39547c, null);
        L15:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", new Object[]{this.f39545a}));
        L17:
            throw new GeneralSecurityException("variant is not set");
        L19:
            throw new GeneralSecurityException("hash type is not set");
        L21:
            throw new GeneralSecurityException("tag size is not set");
        L23:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(HashType r3) {
            this.f39547c = r3;
            return this;
        }

        public Builder c(int r3) {
            this.f39545a = Integer.valueOf(r3);
            return this;
        }

        public Builder d(int r3) {
            this.f39546b = Integer.valueOf(r3);
            return this;
        }

        public Builder e(Variant r3) {
            this.f39548d = r3;
            return this;
        }

        private Builder() {
            this.f39545a = null;
            this.f39546b = null;
            this.f39547c = null;
            this.f39548d = Variant.f39558e;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f39549b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f39550c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f39551d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f39552e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashType f39553f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39554a;

        static {
            f39549b = new HashType("SHA1");
            f39550c = new HashType("SHA224");
            f39551d = new HashType("SHA256");
            f39552e = new HashType("SHA384");
            f39553f = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f39554a = r3;
        }

        public String toString() {
            return this.f39554a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f39555b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f39556c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f39557d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f39558e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39559a;

        static {
            f39555b = new Variant("TINK");
            f39556c = new Variant("CRUNCHY");
            f39557d = new Variant("LEGACY");
            f39558e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f39559a = r3;
        }

        public String toString() {
            return this.f39559a;
        }
    }

    /* synthetic */ HmacParameters(int r3, int r4, Variant r5, HashType r6, i r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f39543c == Variant.f39558e) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f39542b;
    }

    public HashType d() {
        return this.f39544d;
    }

    public int e() {
        return this.f39541a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof HmacParameters) == true) goto L5;
        return false;
    L5:
        HmacParameters r5 = (HmacParameters) r4;
        if (r5.e() == e()) goto L8;
    L15:
        return false;
    L8:
        if (r5.f() != f()) goto L15;
        if (r5.g() != g()) goto L15;
        if (r5.d() != d()) goto L15;
        return true;
    }

    public int f() {
        Variant r3 = this.f39543c;
        if (r3 != Variant.f39558e) goto L7;
        return c();
    L7:
        if (r3 != Variant.f39555b) goto L12;
        int r4 = c();
    L10:
        return r4 + 5;
    L12:
        if (r3 != Variant.f39556c) goto L15;
        r4 = c();
        goto L10
    L15:
        if (r3 != Variant.f39557d) goto L18;
        r4 = c();
        goto L10
    L18:
        throw new IllegalStateException("Unknown variant");
    }

    public Variant g() {
        return this.f39543c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{HmacParameters.class, Integer.valueOf(this.f39541a), Integer.valueOf(this.f39542b), this.f39543c, this.f39544d});
    }

    public String toString() {
        return "HMAC Parameters (variant: " + String.valueOf(this.f39543c) + ", hashType: " + String.valueOf(this.f39544d) + ", " + this.f39542b + "-byte tags, and " + this.f39541a + "-byte key)";
    }

    private HmacParameters(int r3, int r4, Variant r5, HashType r6) {
        this.f39541a = r3;
        this.f39542b = r4;
        this.f39543c = r5;
        this.f39544d = r6;
    }
}
