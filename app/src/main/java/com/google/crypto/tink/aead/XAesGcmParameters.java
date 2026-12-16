package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class XAesGcmParameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Variant f38679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38680b;

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38681b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38682c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38683a;

        static {
            f38681b = new Variant("TINK");
            f38682c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38683a = r3;
        }

        public String toString() {
            return this.f38683a;
        }
    }

    private XAesGcmParameters(Variant r3, int r4) {
        this.f38679a = r3;
        this.f38680b = r4;
    }

    public static XAesGcmParameters b(Variant r3, int r4) {
        if (r4 < 8) goto L9;
        if (r4 > 12) goto L9;
        return new XAesGcmParameters(r3, r4);
    L9:
        throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38679a == Variant.f38682c) goto L6;
        return true;
    L6:
        return false;
    }

    public int c() {
        return this.f38680b;
    }

    public Variant d() {
        return this.f38679a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof XAesGcmParameters) == true) goto L5;
        return false;
    L5:
        XAesGcmParameters r5 = (XAesGcmParameters) r4;
        if (r5.d() == d()) goto L8;
    L11:
        return false;
    L8:
        if (r5.c() != c()) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{XAesGcmParameters.class, this.f38679a, Integer.valueOf(this.f38680b)});
    }

    public String toString() {
        return "X-AES-GCM Parameters (variant: " + String.valueOf(this.f38679a) + "salt_size_bytes: " + this.f38680b + ")";
    }
}
