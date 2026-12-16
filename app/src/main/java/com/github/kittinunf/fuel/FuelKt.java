package com.github.kittinunf.fuel;

import com.github.kittinunf.fuel.core.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u00020\u0006*\u00020\u00002$\b\u0002\u0010\u0005\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u0001j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "", "Lkotlin/Pair;", "", "Lcom/github/kittinunf/fuel/core/Parameters;", "parameters", "Lcom/github/kittinunf/fuel/core/Request;", "a", "(Ljava/lang/String;Ljava/util/List;)Lcom/github/kittinunf/fuel/core/Request;", "fuel"}, k = 2, mv = {1, 4, 0})
public final class FuelKt {
    public static final Request a(String r3, List r4) {
        Intrinsics.h(r3, "$this$httpGet");
        return Fuel.f32153c.a(r3, r4);
    }

    public static /* synthetic */ Request b(String r3, List r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        return a(r3, r4);
    }
}
