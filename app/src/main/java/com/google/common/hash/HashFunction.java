package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@ElementTypesAreNonnullByDefault
public interface HashFunction {
    HashCode a(Object r3, Funnel r4);

    int d();

    Hasher g();
}
