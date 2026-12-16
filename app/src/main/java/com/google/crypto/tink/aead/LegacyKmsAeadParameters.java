package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LegacyKmsAeadParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Variant f38628b;

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38629b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38630c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38631a;

        static {
            f38629b = new Variant("TINK");
            f38630c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38631a = r3;
        }

        public String toString() {
            return this.f38631a;
        }
    }

    private LegacyKmsAeadParameters(String r3, Variant r4) {
        this.f38627a = r3;
        this.f38628b = r4;
    }

    public static LegacyKmsAeadParameters b(String r3, Variant r4) {
        return new LegacyKmsAeadParameters(r3, r4);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38628b == Variant.f38630c) goto L6;
        return true;
    L6:
        return false;
    }

    public String c() {
        return this.f38627a;
    }

    public Variant d() {
        return this.f38628b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof LegacyKmsAeadParameters) == true) goto L5;
        return false;
    L5:
        LegacyKmsAeadParameters r5 = (LegacyKmsAeadParameters) r4;
        if (r5.f38627a.equals(this.f38627a) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.f38628b.equals(this.f38628b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{LegacyKmsAeadParameters.class, this.f38627a, this.f38628b});
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f38627a + ", variant: " + String.valueOf(this.f38628b) + ")";
    }
}
