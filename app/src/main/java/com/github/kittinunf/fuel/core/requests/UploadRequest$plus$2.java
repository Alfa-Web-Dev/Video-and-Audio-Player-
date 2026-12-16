package com.github.kittinunf.fuel.core.requests;

import com.github.kittinunf.fuel.core.DataPart;
import com.github.kittinunf.fuel.core.Request;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/github/kittinunf/fuel/core/Request;", "it", "Lcom/github/kittinunf/fuel/core/DataPart;", "a", "(Lcom/github/kittinunf/fuel/core/Request;)Lcom/github/kittinunf/fuel/core/DataPart;"}, k = 3, mv = {1, 4, 0})
final class UploadRequest$plus$2 extends Lambda implements Function1<Request, DataPart> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ DataPart f32448i;

    public final DataPart a(Request r3) {
        Intrinsics.h(r3, "it");
        return this.f32448i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Request) r3);
    }
}
