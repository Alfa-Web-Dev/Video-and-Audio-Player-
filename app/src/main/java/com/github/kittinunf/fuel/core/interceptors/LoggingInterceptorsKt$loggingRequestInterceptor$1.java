package com.github.kittinunf.fuel.core.interceptors;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlin/Function1;", "next", "a", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;"}, k = 3, mv = {1, 4, 0})
final class LoggingInterceptorsKt$loggingRequestInterceptor$1 extends Lambda implements Function1<Function1<Object, Object>, Function1<Object, Object>> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LoggingInterceptorsKt$loggingRequestInterceptor$1 f32329i = null;

    static {
        f32329i = new LoggingInterceptorsKt$loggingRequestInterceptor$1();
    }

    LoggingInterceptorsKt$loggingRequestInterceptor$1() {
        super(1);
    }

    public final Function1 a(final Function1 r3) {
        Intrinsics.h(r3, "next");
        return new AnonymousClass1(r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Function1) r3);
    }
}
