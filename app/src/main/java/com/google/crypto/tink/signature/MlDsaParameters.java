package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MlDsaParameters extends SignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MlDsaInstance f40902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Variant f40903b;

    @Immutable
    public static final class MlDsaInstance {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MlDsaInstance f40904b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MlDsaInstance f40905c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MlDsaInstance f40906d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40907a;

        static {
            f40904b = new MlDsaInstance("ML_DSA_44");
            f40905c = new MlDsaInstance("ML_DSA_65");
            f40906d = new MlDsaInstance("ML_DSA_87");
        }

        private MlDsaInstance(String r3) {
            this.f40907a = r3;
        }

        public String toString() {
            return this.f40907a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f40908b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f40909c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40910a;

        static {
            f40908b = new Variant("TINK");
            f40909c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f40910a = r3;
        }

        public String toString() {
            return this.f40910a;
        }
    }

    private MlDsaParameters(MlDsaInstance r3, Variant r4) {
        this.f40902a = r3;
        this.f40903b = r4;
    }

    public static MlDsaParameters b(MlDsaInstance r3, Variant r4) {
        return new MlDsaParameters(r3, r4);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40903b == Variant.f40909c) goto L6;
        return true;
    L6:
        return false;
    }

    public MlDsaInstance c() {
        return this.f40902a;
    }

    public Variant d() {
        return this.f40903b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof MlDsaParameters) == true) goto L5;
        return false;
    L5:
        MlDsaParameters r5 = (MlDsaParameters) r4;
        if (r5.c() == c()) goto L8;
    L11:
        return false;
    L8:
        if (r5.d() != d()) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{MlDsaParameters.class, this.f40902a, this.f40903b});
    }

    public String toString() {
        return "ML-DSA Parameters (ML-DSA instance: " + String.valueOf(this.f40902a) + ", variant: " + String.valueOf(this.f40903b) + ")";
    }
}
