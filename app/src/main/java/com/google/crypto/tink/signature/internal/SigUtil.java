package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.proto.EcdsaSignatureEncoding;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;

/* JADX INFO: loaded from: classes4.dex */
public final class SigUtil {

    /* JADX INFO: renamed from: com.google.crypto.tink.signature.internal.SigUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41265a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f41266b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f41267c = null;

        static {
            int[] r3 = new int[EcdsaSignatureEncoding.values().length];
            f41267c = r3;
            r3[EcdsaSignatureEncoding.f39759c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L24:
            f41267c[EcdsaSignatureEncoding.f39760d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L6:
            int[] r4 = new int[EllipticCurveType.values().length];
            f41266b = r4;
            r4[EllipticCurveType.f39776c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L32:
            f41266b[EllipticCurveType.f39777d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L38:
            f41266b[EllipticCurveType.f39778e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L11:
            int[] r5 = new int[HashType.values().length];
            f41265a = r5;
            r5[HashType.f39789e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L26:
            f41265a[HashType.f39788d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L30:
            f41265a[HashType.f39790f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }
}
