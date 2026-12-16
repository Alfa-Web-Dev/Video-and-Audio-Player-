package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@Beta
@ElementTypesAreNonnullByDefault
public interface Funnel<T> extends Serializable {
    void l(Object r3, PrimitiveSink r4);
}
