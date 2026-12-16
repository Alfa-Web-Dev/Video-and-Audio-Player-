package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrHmacAeadParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Variant f38517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashType f38518f;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f38519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f38520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f38522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private HashType f38523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Variant f38524f;

        /* synthetic */ Builder(n0 r3) {
            this();
        }

        private static void h(int r3, HashType r4) {
            if (r4 != HashType.f38525b) goto L10;
            if (r3 > 20) goto L8;
            return;
        L8:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{Integer.valueOf(r3)}));
        L10:
            if (r4 != HashType.f38526c) goto L17;
            if (r3 > 28) goto L15;
            return;
        L15:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{Integer.valueOf(r3)}));
        L17:
            if (r4 != HashType.f38527d) goto L24;
            if (r3 > 32) goto L22;
            return;
        L22:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{Integer.valueOf(r3)}));
        L24:
            if (r4 != HashType.f38528e) goto L31;
            if (r3 > 48) goto L29;
            return;
        L29:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{Integer.valueOf(r3)}));
        L31:
            if (r4 != HashType.f38529f) goto L38;
            if (r3 > 64) goto L36;
            return;
        L36:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{Integer.valueOf(r3)}));
        L38:
            throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
        }

        public AesCtrHmacAeadParameters a() {
            if (this.f38519a == null) goto L27;
            if (this.f38520b == null) goto L25;
            if (this.f38521c == null) goto L23;
            Integer r3 = this.f38522d;
            if (r3 == null) goto L21;
            if (this.f38523e == null) goto L19;
            if (this.f38524f == null) goto L17;
            h(r3.intValue(), this.f38523e);
            return new AesCtrHmacAeadParameters(this.f38519a.intValue(), this.f38520b.intValue(), this.f38521c.intValue(), this.f38522d.intValue(), this.f38524f, this.f38523e, null);
        L17:
            throw new GeneralSecurityException("variant is not set");
        L19:
            throw new GeneralSecurityException("hash type is not set");
        L21:
            throw new GeneralSecurityException("tag size is not set");
        L23:
            throw new GeneralSecurityException("iv size is not set");
        L25:
            throw new GeneralSecurityException("HMAC key size is not set");
        L27:
            throw new GeneralSecurityException("AES key size is not set");
        }

        public Builder b(int r3) {
            if (r3 != 16) goto L5;
        L11:
            this.f38519a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 24) goto L11;
            if (r3 == 32) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder c(HashType r3) {
            this.f38523e = r3;
            return this;
        }

        public Builder d(int r3) {
            if (r3 < 16) goto L7;
            this.f38520b = Integer.valueOf(r3);
            return this;
        L7:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder e(int r3) {
            if (r3 < 12) goto L9;
            if (r3 > 16) goto L9;
            this.f38521c = Integer.valueOf(r3);
            return this;
        L9:
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder f(int r3) {
            if (r3 < 10) goto L7;
            this.f38522d = Integer.valueOf(r3);
            return this;
        L7:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder g(Variant r3) {
            this.f38524f = r3;
            return this;
        }

        private Builder() {
            this.f38519a = null;
            this.f38520b = null;
            this.f38521c = null;
            this.f38522d = null;
            this.f38523e = null;
            this.f38524f = Variant.f38533d;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f38525b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f38526c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f38527d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f38528e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashType f38529f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38530a;

        static {
            f38525b = new HashType("SHA1");
            f38526c = new HashType("SHA224");
            f38527d = new HashType("SHA256");
            f38528e = new HashType("SHA384");
            f38529f = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f38530a = r3;
        }

        public String toString() {
            return this.f38530a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38531b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38532c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38533d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38534a;

        static {
            f38531b = new Variant("TINK");
            f38532c = new Variant("CRUNCHY");
            f38533d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38534a = r3;
        }

        public String toString() {
            return this.f38534a;
        }
    }

    /* synthetic */ AesCtrHmacAeadParameters(int r3, int r4, int r5, int r6, Variant r7, HashType r8, n0 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38517e == Variant.f38533d) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38513a;
    }

    public HashType d() {
        return this.f38518f;
    }

    public int e() {
        return this.f38514b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesCtrHmacAeadParameters) == true) goto L5;
        return false;
    L5:
        AesCtrHmacAeadParameters r5 = (AesCtrHmacAeadParameters) r4;
        if (r5.c() == c()) goto L8;
    L19:
        return false;
    L8:
        if (r5.e() != e()) goto L19;
        if (r5.f() != f()) goto L19;
        if (r5.g() != g()) goto L19;
        if (r5.h() != h()) goto L19;
        if (r5.d() != d()) goto L19;
        return true;
    }

    public int f() {
        return this.f38515c;
    }

    public int g() {
        return this.f38516d;
    }

    public Variant h() {
        return this.f38517e;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesCtrHmacAeadParameters.class, Integer.valueOf(this.f38513a), Integer.valueOf(this.f38514b), Integer.valueOf(this.f38515c), Integer.valueOf(this.f38516d), this.f38517e, this.f38518f});
    }

    public String toString() {
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.f38517e) + ", hashType: " + String.valueOf(this.f38518f) + ", " + this.f38515c + "-byte IV, and " + this.f38516d + "-byte tags, and " + this.f38513a + "-byte AES key, and " + this.f38514b + "-byte HMAC key)";
    }

    private AesCtrHmacAeadParameters(int r3, int r4, int r5, int r6, Variant r7, HashType r8) {
        this.f38513a = r3;
        this.f38514b = r4;
        this.f38515c = r5;
        this.f38516d = r6;
        this.f38517e = r7;
        this.f38518f = r8;
    }
}
