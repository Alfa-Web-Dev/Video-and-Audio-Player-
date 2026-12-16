package com.google.crypto.tink.prf;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public interface Prf {
    byte[] a(byte[] r3, int r4);
}
