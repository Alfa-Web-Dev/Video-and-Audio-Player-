package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmSivParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Variant f38593b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f38594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Variant f38595b;

        /* synthetic */ Builder(a1 r3) {
            this();
        }

        public AesGcmSivParameters a() {
            Integer r3 = this.f38594a;
            if (r3 == null) goto L11;
            if (this.f38595b == null) goto L9;
            return new AesGcmSivParameters(r3.intValue(), this.f38595b, null);
        L9:
            throw new GeneralSecurityException("Variant is not set");
        L11:
            throw new GeneralSecurityException("Key size is not set");
        }

        public Builder b(int r3) {
            if (r3 != 16) goto L5;
        L9:
            this.f38594a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 32) goto L9;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder c(Variant r3) {
            this.f38595b = r3;
            return this;
        }

        private Builder() {
            this.f38594a = null;
            this.f38595b = Variant.f38598d;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38596b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38597c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38598d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38599a;

        static {
            f38596b = new Variant("TINK");
            f38597c = new Variant("CRUNCHY");
            f38598d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38599a = r3;
        }

        public String toString() {
            return this.f38599a;
        }
    }

    /* synthetic */ AesGcmSivParameters(int r3, Variant r4, a1 r5) {
        this(r3, r4);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38593b == Variant.f38598d) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38592a;
    }

    public Variant d() {
        return this.f38593b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesGcmSivParameters) == true) goto L5;
        return false;
    L5:
        AesGcmSivParameters r5 = (AesGcmSivParameters) r4;
        if (r5.c() == c()) goto L8;
    L11:
        return false;
    L8:
        if (r5.d() != d()) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesGcmSivParameters.class, Integer.valueOf(this.f38592a), this.f38593b});
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.f38593b) + ", " + this.f38592a + "-byte key)";
    }

    private AesGcmSivParameters(int r3, Variant r4) {
        this.f38592a = r3;
        this.f38593b = r4;
    }
}
