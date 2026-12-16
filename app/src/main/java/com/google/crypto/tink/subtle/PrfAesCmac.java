package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.prf.internal.PrfAesCmacConscrypt;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public final class PrfAesCmac implements Prf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Prf f41548a;

    @Immutable
    private static class PrfImplementation implements Prf {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Prf f41549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Prf f41550b;

        /* synthetic */ PrfImplementation(Prf r3, Prf r4, b r5) {
            this(r3, r4);
        }

        @Override // com.google.crypto.tink.prf.Prf
        public byte[] a(byte[] r3, int r4) {
            if (r3.length > 64) goto L7;
            return this.f41549a.a(r3, r4);
        L7:
            return this.f41550b.a(r3, r4);
        }

        private PrfImplementation(Prf r3, Prf r4) {
            this.f41549a = r3;
            this.f41550b = r4;
        }
    }

    public static Prf b(AesCmacPrfKey r3) {
        Prf r4 = com.google.crypto.tink.prf.internal.PrfAesCmac.c(r3);
        return new PrfImplementation(r4, PrfAesCmacConscrypt.b(r3), null);
    L5:
        return r4;
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] r3, int r4) {
        return this.f41548a.a(r3, r4);
    }
}
