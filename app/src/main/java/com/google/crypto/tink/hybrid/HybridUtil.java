package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.proto.HashType;

/* JADX INFO: loaded from: classes4.dex */
final class HybridUtil {

    /* JADX INFO: renamed from: com.google.crypto.tink.hybrid.HybridUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38929a = null;

        static {
            int[] r3 = new int[HashType.values().length];
            f38929a = r3;
            r3[HashType.f39787c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f38929a[HashType.f39791g.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f38929a[HashType.f39789e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f38929a[HashType.f39788d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f38929a[HashType.f39790f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }
}
