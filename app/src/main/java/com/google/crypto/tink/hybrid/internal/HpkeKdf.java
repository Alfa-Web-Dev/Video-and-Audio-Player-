package com.google.crypto.tink.hybrid.internal;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface HpkeKdf {
    byte[] a(byte[] r3, byte[] r4, String r5, byte[] r6);

    byte[] b();

    byte[] c(byte[] r3, byte[] r4, String r5, byte[] r6, int r7);
}
