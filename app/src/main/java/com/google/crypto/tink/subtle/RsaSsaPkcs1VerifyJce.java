package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1PureJava;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1VerifyConscrypt;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class RsaSsaPkcs1VerifyJce implements PublicKeyVerify {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41569b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeyVerify f41570a;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41571a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41571a = r3;
            r3[Enums.HashType.f41527c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f41571a[Enums.HashType.f41528d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f41571a[Enums.HashType.f41529e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f41569b = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public static PublicKeyVerify b(RsaSsaPkcs1PublicKey r3) {
        return RsaSsaPkcs1VerifyConscrypt.c(r3);
    L5:
        return RsaSsaPkcs1PureJava.b(r3);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r3, byte[] r4) {
        this.f41570a.a(r3, r4);
    }
}
