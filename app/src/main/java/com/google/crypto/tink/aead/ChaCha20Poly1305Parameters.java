package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Variant f38607a;

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38608b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38609c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38610d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38611a;

        static {
            f38608b = new Variant("TINK");
            f38609c = new Variant("CRUNCHY");
            f38610d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38611a = r3;
        }

        public String toString() {
            return this.f38611a;
        }
    }

    private ChaCha20Poly1305Parameters(Variant r3) {
        this.f38607a = r3;
    }

    public static ChaCha20Poly1305Parameters b(Variant r3) {
        return new ChaCha20Poly1305Parameters(r3);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38607a == Variant.f38610d) goto L6;
        return true;
    L6:
        return false;
    }

    public Variant c() {
        return this.f38607a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof ChaCha20Poly1305Parameters) == true) goto L6;
        return false;
    L6:
        if (((ChaCha20Poly1305Parameters) r3).c() != c()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{ChaCha20Poly1305Parameters.class, this.f38607a});
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + String.valueOf(this.f38607a) + ")";
    }
}
