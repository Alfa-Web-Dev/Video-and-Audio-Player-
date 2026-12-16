package com.google.crypto.tink.hybrid.internal;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface HpkeAead {
    byte[] a(byte[] r3, byte[] r4, byte[] r5, int r6, byte[] r7);

    int b();

    int c();

    byte[] d();
}
