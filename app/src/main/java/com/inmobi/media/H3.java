package com.inmobi.media;

import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class H3 {
    public static final Object a(Function0 r3) {
        Intrinsics.h(r3, "block");
        Result.Companion r4 = Result.f86128b;     // Catch: Error -> L5 Exception -> L7
        return Result.b(r3.invoke());
    L5:
        e = move-exception;
        Result.Companion r5 = Result.f86128b;
        return Result.b(ResultKt.a(e));
    L7:
        e = move-exception;
        Result.Companion r6 = Result.f86128b;
        return Result.b(ResultKt.a(e));
    }

    public static final String a(String r6, Map r7) {
        Intrinsics.h(r6, "url");
        Intrinsics.h(r7, "macros");
        Iterator r8 = r7.entrySet().iterator();
        String r3 = r6;
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry r9 = (Map.Entry) r8.next();
        r3 = StringsKt.U(r3, (String) r9.getKey(), (String) r9.getValue(), false, 4, null);
        goto L4
    L6:
        return r3;
    }
}
