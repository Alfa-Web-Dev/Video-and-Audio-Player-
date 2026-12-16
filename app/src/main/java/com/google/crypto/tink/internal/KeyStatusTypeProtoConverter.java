package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.tinkkey.KeyHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyStatusTypeProtoConverter {

    /* JADX INFO: renamed from: com.google.crypto.tink.internal.KeyStatusTypeProtoConverter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39118a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f39119b = null;

        static {
            int[] r3 = new int[KeyHandle.KeyStatusType.values().length];
            f39119b = r3;
            r3[KeyHandle.KeyStatusType.f41671a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            f39119b[KeyHandle.KeyStatusType.f41672b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L23:
            f39119b[KeyHandle.KeyStatusType.f41673c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L8:
            int[] r4 = new int[KeyStatusType.values().length];
            f39118a = r4;
            r4[KeyStatusType.f39912c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L29:
            f39118a[KeyStatusType.f39913d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L19:
            f39118a[KeyStatusType.f39914e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            return;
        }
    }
}
