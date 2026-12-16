package com.google.crypto.tink.daead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesSivParameters extends DeterministicAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Variant f38798b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f38799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Variant f38800b;

        /* synthetic */ Builder(e r3) {
            this();
        }

        public AesSivParameters a() {
            Integer r3 = this.f38799a;
            if (r3 == null) goto L11;
            if (this.f38800b == null) goto L9;
            return new AesSivParameters(r3.intValue(), this.f38800b, null);
        L9:
            throw new GeneralSecurityException("Variant is not set");
        L11:
            throw new GeneralSecurityException("Key size is not set");
        }

        public Builder b(int r3) {
            if (r3 != 32) goto L5;
        L11:
            this.f38799a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 48) goto L11;
            if (r3 == 64) goto L11;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder c(Variant r3) {
            this.f38800b = r3;
            return this;
        }

        private Builder() {
            this.f38799a = null;
            this.f38800b = Variant.f38803d;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38801b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38802c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38803d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38804a;

        static {
            f38801b = new Variant("TINK");
            f38802c = new Variant("CRUNCHY");
            f38803d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38804a = r3;
        }

        public String toString() {
            return this.f38804a;
        }
    }

    /* synthetic */ AesSivParameters(int r3, Variant r4, e r5) {
        this(r3, r4);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38798b == Variant.f38803d) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38797a;
    }

    public Variant d() {
        return this.f38798b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesSivParameters) == true) goto L5;
        return false;
    L5:
        AesSivParameters r5 = (AesSivParameters) r4;
        if (r5.c() == c()) goto L8;
    L11:
        return false;
    L8:
        if (r5.d() != d()) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesSivParameters.class, Integer.valueOf(this.f38797a), this.f38798b});
    }

    public String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.f38798b) + ", " + this.f38797a + "-byte key)";
    }

    private AesSivParameters(int r3, Variant r4) {
        this.f38797a = r3;
        this.f38798b = r4;
    }
}
