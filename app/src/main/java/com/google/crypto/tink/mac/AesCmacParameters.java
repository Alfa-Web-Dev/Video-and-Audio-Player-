package com.google.crypto.tink.mac;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f39518c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f39519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f39520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Variant f39521c;

        /* synthetic */ Builder(e r3) {
            this();
        }

        public AesCmacParameters a() {
            Integer r3 = this.f39519a;
            if (r3 == null) goto L15;
            if (this.f39520b == null) goto L13;
            if (this.f39521c == null) goto L11;
            return new AesCmacParameters(r3.intValue(), this.f39520b.intValue(), this.f39521c, null);
        L11:
            throw new GeneralSecurityException("variant not set");
        L13:
            throw new GeneralSecurityException("tag size not set");
        L15:
            throw new GeneralSecurityException("key size not set");
        }

        public Builder b(int r3) {
            if (r3 != 16) goto L5;
        L9:
            this.f39519a = Integer.valueOf(r3);
            return this;
        L5:
            if (r3 == 32) goto L9;
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(r3 * 8)}));
        }

        public Builder c(int r4) {
            if (r4 < 10) goto L9;
            if (16 < r4) goto L9;
            this.f39520b = Integer.valueOf(r4);
            return this;
        L9:
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + r4);
        }

        public Builder d(Variant r3) {
            this.f39521c = r3;
            return this;
        }

        private Builder() {
            this.f39519a = null;
            this.f39520b = null;
            this.f39521c = Variant.f39525e;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f39522b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f39523c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f39524d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f39525e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39526a;

        static {
            f39522b = new Variant("TINK");
            f39523c = new Variant("CRUNCHY");
            f39524d = new Variant("LEGACY");
            f39525e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f39526a = r3;
        }

        public String toString() {
            return this.f39526a;
        }
    }

    /* synthetic */ AesCmacParameters(int r3, int r4, Variant r5, e r6) {
        this(r3, r4, r5);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f39518c == Variant.f39525e) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f39517b;
    }

    public int d() {
        return this.f39516a;
    }

    public int e() {
        Variant r3 = this.f39518c;
        if (r3 != Variant.f39525e) goto L7;
        return c();
    L7:
        if (r3 != Variant.f39522b) goto L12;
        int r4 = c();
    L10:
        return r4 + 5;
    L12:
        if (r3 != Variant.f39523c) goto L15;
        r4 = c();
        goto L10
    L15:
        if (r3 != Variant.f39524d) goto L18;
        r4 = c();
        goto L10
    L18:
        throw new IllegalStateException("Unknown variant");
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesCmacParameters) == true) goto L5;
        return false;
    L5:
        AesCmacParameters r5 = (AesCmacParameters) r4;
        if (r5.d() == d()) goto L8;
    L13:
        return false;
    L8:
        if (r5.e() != e()) goto L13;
        if (r5.f() != f()) goto L13;
        return true;
    }

    public Variant f() {
        return this.f39518c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesCmacParameters.class, Integer.valueOf(this.f39516a), Integer.valueOf(this.f39517b), this.f39518c});
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + String.valueOf(this.f39518c) + ", " + this.f39517b + "-byte tags, and " + this.f39516a + "-byte key)";
    }

    private AesCmacParameters(int r3, int r4, Variant r5) {
        this.f39516a = r3;
        this.f39517b = r4;
        this.f39518c = r5;
    }
}
