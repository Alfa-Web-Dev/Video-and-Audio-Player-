package com.github.kittinunf.fuel.util;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lkotlin/Function0;", "initializer", "Lkotlin/properties/ReadWriteProperty;", "", "a", "(Lkotlin/jvm/functions/Function0;)Lkotlin/properties/ReadWriteProperty;", "fuel"}, k = 2, mv = {1, 4, 0})
public final class DelegatesKt {
    public static final ReadWriteProperty a(Function0 r3) {
        Intrinsics.h(r3, "initializer");
        return new ReadWriteLazyVal(r3);
    }
}
