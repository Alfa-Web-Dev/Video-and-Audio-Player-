package com.google.common.collect;

import com.google.common.base.Function;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function {
    public /* synthetic */ b() {
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object r3) {
        return ((Iterable) r3).iterator();
    }
}
