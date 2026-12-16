package com.google.crypto.tink.jwt;

import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.JwtEcdsaAlgorithm;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
class JwtEcdsaVerifyKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final PrimitiveConstructor f39237a = null;

    /* JADX INFO: renamed from: com.google.crypto.tink.jwt.JwtEcdsaVerifyKeyManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39238a = null;

        static {
            int[] r3 = new int[JwtEcdsaAlgorithm.values().length];
            f39238a = r3;
            r3[JwtEcdsaAlgorithm.f39842c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f39238a[JwtEcdsaAlgorithm.f39843d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f39238a[JwtEcdsaAlgorithm.f39844e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f39237a = PrimitiveConstructor.b(new l(), JwtEcdsaPublicKey.class, JwtPublicKeyVerify.class);
    }

    static String a() {
        return "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
    }
}
