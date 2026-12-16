package com.github.kittinunf.result;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010\u0003*\u00060\u0001j\u0002`\u0002\"\f\b\u0002\u0010\u0004*\u00060\u0001j\u0002`\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/lang/Exception;", "Lkotlin/Exception;", ExifInterface.LONGITUDE_EAST, "E2", "Lcom/github/kittinunf/result/Result;", "Lkotlin/Function1;", "transform", "a", "(Lcom/github/kittinunf/result/Result;Lkotlin/jvm/functions/Function1;)Lcom/github/kittinunf/result/Result;", "result"}, k = 2, mv = {1, 4, 0})
public final class ResultKt {
    public static final Result a(Result r3, Function1 r4) {
        Intrinsics.h(r3, "$this$mapError");
        Intrinsics.h(r4, "transform");
        if ((r3 instanceof Result.Success) == false) goto L7;
        return new Result.Success(((Result.Success) r3).b());
    L7:
        if ((r3 instanceof Result.Failure) == false) goto L11;
        return new Result.Failure((Exception) r4.invoke(((Result.Failure) r3).c()));
    L11:
        throw new NoWhenBranchMatchedException();
    }
}
