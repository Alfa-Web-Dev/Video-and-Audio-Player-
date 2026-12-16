package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesEaxParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Variant f38548d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f38549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f38550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f38552d;

        /* synthetic */ Builder(r0 r3) {
            this();
        }

        public AesEaxParameters a() {
            Integer r3 = this.f38549a;
            if (r3 == null) goto L19;
            if (this.f38550b == null) goto L17;
            if (this.f38552d == null) goto L15;
            if (this.f38551c == null) goto L13;
            return new AesEaxParameters(r3.intValue(), this.f38550b.intValue(), this.f38551c.intValue(), this.f38552d, null);
        L13:
            throw new GeneralSecurityException("Tag size is not set");
        L15:
            throw new GeneralSecurityException("Variant is not set");
        L17:
            throw new GeneralSecurityException("IV size is not set");
        L19:
            throw new GeneralSecurityException("Key size is not set");
        }

        public Builder b(int r3) {
            if (r3 != 12) goto L5;
        L9:
            this.f38550b = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 16) goto L9;
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder c(int r3) {
            if (r3 != 16) goto L5;
        L11:
            this.f38549a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 24) goto L11;
            if (r3 == 32) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder d(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 16) goto L8;
            this.f38551c = Integer.valueOf(r3);
            return this;
        L8:
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder e(Variant r3) {
            this.f38552d = r3;
            return this;
        }

        private Builder() {
            this.f38549a = null;
            this.f38550b = null;
            this.f38551c = null;
            this.f38552d = Variant.f38555d;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38553b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38554c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38555d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38556a;

        static {
            f38553b = new Variant("TINK");
            f38554c = new Variant("CRUNCHY");
            f38555d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38556a = r3;
        }

        public String toString() {
            return this.f38556a;
        }
    }

    /* synthetic */ AesEaxParameters(int r3, int r4, int r5, Variant r6, r0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38548d == Variant.f38555d) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38546b;
    }

    public int d() {
        return this.f38545a;
    }

    public int e() {
        return this.f38547c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesEaxParameters) == true) goto L5;
        return false;
    L5:
        AesEaxParameters r5 = (AesEaxParameters) r4;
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
        return this.f38548d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesEaxParameters.class, Integer.valueOf(this.f38545a), Integer.valueOf(this.f38546b), Integer.valueOf(this.f38547c), this.f38548d});
    }

    public String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.f38548d) + ", " + this.f38546b + "-byte IV, " + this.f38547c + "-byte tag, and " + this.f38545a + "-byte key)";
    }

    private AesEaxParameters(int r3, int r4, int r5, Variant r6) {
        this.f38545a = r3;
        this.f38546b = r4;
        this.f38547c = r5;
        this.f38548d = r6;
    }
}
