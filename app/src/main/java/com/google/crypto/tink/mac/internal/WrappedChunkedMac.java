package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.PrefixMap;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.ChunkedMacVerification;
import com.google.crypto.tink.mac.MacKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class WrappedChunkedMac {

    @Immutable
    private static class WrappedChunkedMacImpl implements ChunkedMac {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final PrefixMap f39605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ChunkedMac f39606b;

        /* synthetic */ WrappedChunkedMacImpl(PrefixMap r3, ChunkedMac r4, i r5) {
            this(r3, r4);
        }

        private WrappedChunkedMacImpl(PrefixMap r3, ChunkedMac r4) {
            this.f39605a = r3;
            this.f39606b = r4;
        }
    }

    private static class WrappedChunkedMacVerification implements ChunkedMacVerification {
    }

    public static ChunkedMac a(KeysetHandleInterface r6, PrimitiveWrapper.PrimitiveFactory r7) {
        if (Util.d(r6) == false) goto L14;
        KeysetHandleInterface.Entry r3 = r6.b();
        PrefixMap.Builder r4 = new PrefixMap.Builder();
        int r5 = 0;
    L6:
        if (r5 >= r6.size()) goto L11;
        KeysetHandleInterface.Entry r8 = r6.a(r5);
        if (r8.getStatus().equals(KeyStatus.f38391b) == false) goto L10;
        ChunkedMac r9 = (ChunkedMac) r7.a(r8);
        r4.d(b(r8.getKey()), r9);
    L10:
        r5 = r5 + 1;
        goto L6
    L11:
        ChunkedMac r10 = (ChunkedMac) r7.a(r3);
        return new WrappedChunkedMacImpl(r4.c(), r10, null);
    L14:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    }

    private static Bytes b(Key r4) {
        if ((r4 instanceof MacKey) == false) goto L7;
        return ((MacKey) r4).c();
    L7:
        if ((r4 instanceof LegacyProtoKey) == false) goto L11;
        return ((LegacyProtoKey) r4).d();
    L11:
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + r4.getClass().getName() + " with parameters " + String.valueOf(r4.b()));
    }
}
