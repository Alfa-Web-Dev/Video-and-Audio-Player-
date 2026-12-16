package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.keyderivation.KeysetDeriver;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class KeysetDeriverWrapper implements PrimitiveWrapper<KeyDeriver, KeysetDeriver> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KeysetDeriverWrapper f39480a = null;

    private static class DeriverWithId {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final KeyDeriver f39481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f39482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f39483c;

        DeriverWithId(KeyDeriver r3, int r4, boolean r5) {
            this.f39481a = r3;
            this.f39482b = r4;
            this.f39483c = r5;
        }
    }

    @Immutable
    private static class WrappedKeysetDeriver implements KeysetDeriver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f39484a;

        /* synthetic */ WrappedKeysetDeriver(List r3, c0 r4) {
            this(r3);
        }

        private WrappedKeysetDeriver(List r3) {
            this.f39484a = r3;
        }
    }

    static {
        f39480a = new KeysetDeriverWrapper();
    }

    KeysetDeriverWrapper() {
    }

    private static void d(KeysetHandleInterface r3) {
        if (Util.d(r3) == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return KeysetDeriver.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return e(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return KeyDeriver.class;
    }

    public KeysetDeriver e(KeysetHandleInterface r7, PrimitiveWrapper.PrimitiveFactory r8) {
        d(r7);
        ArrayList r3 = new ArrayList(r7.size());
        int r4 = 0;
    L4:
        if (r4 >= r7.size()) goto L10;
        KeysetHandleInterface.Entry r5 = r7.a(r4);
        if (r5.getStatus().equals(KeyStatus.f38391b) == false) goto L8;
        r3.add(new DeriverWithId((KeyDeriver) r8.a(r5), r5.getId(), r5.r()));
    L8:
        r4 = r4 + 1;
        goto L4
    L10:
        return new WrappedKeysetDeriver(r3, null);
    }
}
