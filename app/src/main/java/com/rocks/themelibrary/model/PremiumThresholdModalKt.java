package com.rocks.themelibrary.model;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"threshold", "", "Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;", "(Lcom/rocks/themelibrary/model/PremiumThresholdModal$ItemModal;)Ljava/lang/Long;", "optOption", "themelibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PremiumThresholdModalKt {
    @Nullable
    public static final Long optOption(@NotNull PremiumThresholdModal.ItemModal r3) {
        Intrinsics.h(r3, "<this>");
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L9
        String r5 = r3.getOpt_option();     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        return Long.valueOf(Long.parseLong(r5));
    L7:
        return null;
    L9:
        th = move-exception;
        Result.Companion r6 = Result.f86128b;
        Result.b(ResultKt.a(th));
        return 0L;
    }

    @Nullable
    public static final Long threshold(@NotNull PremiumThresholdModal.ItemModal r3) {
        Intrinsics.h(r3, "<this>");
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L7
        String r5 = r3.getThreshold();     // Catch: Throwable -> L7
        if (r5 == null) goto L9;
        return Long.valueOf(Long.parseLong(r5));
    L9:
        return null;
    L7:
        th = move-exception;
        Result.Companion r6 = Result.f86128b;
        Result.b(ResultKt.a(th));
        return null;
    }
}
