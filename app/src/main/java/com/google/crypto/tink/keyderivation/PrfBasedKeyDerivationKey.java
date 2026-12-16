package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.prf.PrfKey;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class PrfBasedKeyDerivationKey extends KeyDerivationKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PrfBasedKeyDerivationParameters f39470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrfKey f39471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f39472c;

    private PrfBasedKeyDerivationKey(PrfBasedKeyDerivationParameters r3, PrfKey r4, Integer r5) {
        this.f39470a = r3;
        this.f39471b = r4;
        this.f39472c = r5;
    }

    public static PrfBasedKeyDerivationKey d(PrfBasedKeyDerivationParameters r3, PrfKey r4, Integer r5) {
        if (r3.d().equals(r4.c()) == false) goto L19;
        if (r3.b().a() == false) goto L11;
        if (r5 != null) goto L11;
        throw new GeneralSecurityException("Derived key has an ID requirement, but no idRequirement was passed in on creation of this key");
    L11:
        if (r3.b().a() == true) goto L17;
        if (r5 == null) goto L17;
        throw new GeneralSecurityException("Derived key has no ID requirement, but idRequirement was passed in on creation of this key");
    L17:
        return new PrfBasedKeyDerivationKey(r3, r4, r5);
    L19:
        throw new GeneralSecurityException("PrfParameters of passed in PrfBasedKeyDerivationParameters and passed in prfKey parameters object must match. DerivationParameters gave: " + String.valueOf(r3.d()) + ", key gives: " + String.valueOf(r4.c()));
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f39472c;
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return e();
    }

    @Override // com.google.crypto.tink.keyderivation.KeyDerivationKey
    public /* bridge */ /* synthetic */ KeyDerivationParameters c() {
        return e();
    }

    public PrfBasedKeyDerivationParameters e() {
        return this.f39470a;
    }

    public PrfKey f() {
        return this.f39471b;
    }
}
