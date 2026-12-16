package com.google.crypto.tink.hybrid.internal;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface HpkeKem {
    HpkeKemEncapOutput a(byte[] r3);

    byte[] b();
}
