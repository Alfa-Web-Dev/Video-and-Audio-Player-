package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPkcs1SignJce implements PublicKeySign {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41566b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeySign f41567a;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41568a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41568a = r3;
            r3[Enums.HashType.f41527c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f41568a[Enums.HashType.f41528d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f41568a[Enums.HashType.f41529e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f41566b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public static PublicKeySign b(RsaSsaPkcs1PrivateKey r3) {
        return com.google.crypto.tink.signature.internal.RsaSsaPkcs1SignJce.b(r3);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r3) {
        return this.f41567a.a(r3);
    }
}
