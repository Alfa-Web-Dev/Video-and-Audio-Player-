package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.prf.PrfParameters;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class PrfBasedKeyDerivationParameters extends KeyDerivationParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrfParameters f39473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Parameters f39474b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PrfParameters f39475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Parameters f39476b;

        public Builder() {
            this.f39475a = null;
            this.f39476b = null;
        }

        public PrfBasedKeyDerivationParameters a() {
            PrfParameters r3 = this.f39475a;
            if (r3 == null) goto L11;
            Parameters r4 = this.f39476b;
            if (r4 == null) goto L9;
            return new PrfBasedKeyDerivationParameters(r3, r4, null);
        L9:
            throw new GeneralSecurityException("DerivedKeyParameters must be set.");
        L11:
            throw new GeneralSecurityException("PrfParameters must be set.");
        }

        public Builder b(Parameters r3) {
            this.f39476b = r3;
            return this;
        }

        public Builder c(PrfParameters r3) {
            this.f39475a = r3;
            return this;
        }
    }

    /* synthetic */ PrfBasedKeyDerivationParameters(PrfParameters r3, Parameters r4, e r5) {
        this(r3, r4);
    }

    public static Builder c() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationParameters
    public Parameters b() {
        return this.f39474b;
    }

    public PrfParameters d() {
        return this.f39473a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof PrfBasedKeyDerivationParameters) == true) goto L5;
        return false;
    L5:
        PrfBasedKeyDerivationParameters r5 = (PrfBasedKeyDerivationParameters) r4;
        if (r5.d().equals(d()) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.b().equals(b()) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{PrfBasedKeyDerivationParameters.class, this.f39473a, this.f39474b});
    }

    public String toString() {
        return String.format("PrfBasedKeyDerivationParameters(%s, %s)", new Object[]{this.f39473a, this.f39474b});
    }

    private PrfBasedKeyDerivationParameters(PrfParameters r3, Parameters r4) {
        this.f39473a = r3;
        this.f39474b = r4;
    }
}
