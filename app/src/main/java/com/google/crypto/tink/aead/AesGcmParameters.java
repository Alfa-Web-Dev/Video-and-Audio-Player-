package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Variant f38572d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f38573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f38574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f38576d;

        /* synthetic */ Builder(v0 r3) {
            this();
        }

        public AesGcmParameters a() {
            Integer r3 = this.f38573a;
            if (r3 == null) goto L19;
            if (this.f38576d == null) goto L17;
            if (this.f38574b == null) goto L15;
            if (this.f38575c == null) goto L13;
            return new AesGcmParameters(r3.intValue(), this.f38574b.intValue(), this.f38575c.intValue(), this.f38576d, null);
        L13:
            throw new GeneralSecurityException("Tag size is not set");
        L15:
            throw new GeneralSecurityException("IV size is not set");
        L17:
            throw new GeneralSecurityException("Variant is not set");
        L19:
            throw new GeneralSecurityException("Key size is not set");
        }

        public Builder b(int r3) {
            if (r3 <= 0) goto L6;
            this.f38574b = Integer.valueOf(r3);
            return this;
        L6:
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder c(int r3) {
            if (r3 != 16) goto L5;
        L11:
            this.f38573a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 24) goto L11;
            if (r3 == 32) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder d(int r3) {
            if (r3 < 12) goto L9;
            if (r3 > 16) goto L9;
            this.f38575c = Integer.valueOf(r3);
            return this;
        L9:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be between 12 and 16 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder e(Variant r3) {
            this.f38576d = r3;
            return this;
        }

        private Builder() {
            this.f38573a = null;
            this.f38574b = null;
            this.f38575c = null;
            this.f38576d = Variant.f38579d;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38577b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38578c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38579d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38580a;

        static {
            f38577b = new Variant("TINK");
            f38578c = new Variant("CRUNCHY");
            f38579d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38580a = r3;
        }

        public String toString() {
            return this.f38580a;
        }
    }

    /* synthetic */ AesGcmParameters(int r3, int r4, int r5, Variant r6, v0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38572d == Variant.f38579d) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38570b;
    }

    public int d() {
        return this.f38569a;
    }

    public int e() {
        return this.f38571c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesGcmParameters) == true) goto L5;
        return false;
    L5:
        AesGcmParameters r5 = (AesGcmParameters) r4;
        if (r5.d() == d()) goto L8;
    L15:
        return false;
    L8:
        if (r5.c() != c()) goto L15;
        if (r5.e() != e()) goto L15;
        if (r5.f() != f()) goto L15;
        return true;
    }

    public Variant f() {
        return this.f38572d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesGcmParameters.class, Integer.valueOf(this.f38569a), Integer.valueOf(this.f38570b), Integer.valueOf(this.f38571c), this.f38572d});
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.f38572d) + ", " + this.f38570b + "-byte IV, " + this.f38571c + "-byte tag, and " + this.f38569a + "-byte key)";
    }

    private AesGcmParameters(int r3, int r4, int r5, Variant r6) {
        this.f38569a = r3;
        this.f38570b = r4;
        this.f38571c = r5;
        this.f38572d = r6;
    }
}
