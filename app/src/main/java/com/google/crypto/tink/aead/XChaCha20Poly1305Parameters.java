package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class XChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Variant f38692a;

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38693b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38694c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38695d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38696a;

        static {
            f38693b = new Variant("TINK");
            f38694c = new Variant("CRUNCHY");
            f38695d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38696a = r3;
        }

        public String toString() {
            return this.f38696a;
        }
    }

    private XChaCha20Poly1305Parameters(Variant r3) {
        this.f38692a = r3;
    }

    public static XChaCha20Poly1305Parameters b() {
        return new XChaCha20Poly1305Parameters(Variant.f38695d);
    }

    public static XChaCha20Poly1305Parameters c(Variant r3) {
        return new XChaCha20Poly1305Parameters(r3);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38692a == Variant.f38695d) goto L6;
        return true;
    L6:
        return false;
    }

    public Variant d() {
        return this.f38692a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof XChaCha20Poly1305Parameters) == true) goto L6;
        return false;
    L6:
        if (((XChaCha20Poly1305Parameters) r3).d() != d()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{XChaCha20Poly1305Parameters.class, this.f38692a});
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + String.valueOf(this.f38692a) + ")";
    }
}
