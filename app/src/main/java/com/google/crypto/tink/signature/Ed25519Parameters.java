package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519Parameters extends SignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Variant f40884a;

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f40885b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f40886c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f40887d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f40888e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40889a;

        static {
            f40885b = new Variant("TINK");
            f40886c = new Variant("CRUNCHY");
            f40887d = new Variant("LEGACY");
            f40888e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f40889a = r3;
        }

        public String toString() {
            return this.f40889a;
        }
    }

    private Ed25519Parameters(Variant r3) {
        this.f40884a = r3;
    }

    public static Ed25519Parameters b(Variant r3) {
        return new Ed25519Parameters(r3);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40884a == Variant.f40888e) goto L6;
        return true;
    L6:
        return false;
    }

    public Variant c() {
        return this.f40884a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Ed25519Parameters) == true) goto L6;
        return false;
    L6:
        if (((Ed25519Parameters) r3).c() != c()) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Ed25519Parameters.class, this.f40884a});
    }

    public String toString() {
        return "Ed25519 Parameters (variant: " + String.valueOf(this.f40884a) + ")";
    }
}
