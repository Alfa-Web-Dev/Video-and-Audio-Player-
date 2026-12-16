package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public class HpkeKemPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bytes f38978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f38979b;

    public HpkeKemPrivateKey(Bytes r3, Bytes r4) {
        this.f38978a = r3;
        this.f38979b = r4;
    }
}
