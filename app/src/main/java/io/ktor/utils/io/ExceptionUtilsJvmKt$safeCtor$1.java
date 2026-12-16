package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "e", "a", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;"}, k = 3, mv = {1, 6, 0})
public final class ExceptionUtilsJvmKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Function1 f84740i;

    public final Throwable a(Throwable r3) {
        Intrinsics.h(r3, "e");
        Function1 r4 = this.f84740i;
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L5
        Object r6 = Result.b((Throwable) r4.invoke(r3));     // Catch: Throwable -> L5
    L8:
        if (Result.h(r6) == false) goto L11;
        r6 = null;
    L11:
        return (Throwable) r6;
    L5:
        th = move-exception;
        Result.Companion r7 = Result.f86128b;
        r6 = Result.b(ResultKt.a(th));
        goto L8
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Throwable) r3);
    }
}
