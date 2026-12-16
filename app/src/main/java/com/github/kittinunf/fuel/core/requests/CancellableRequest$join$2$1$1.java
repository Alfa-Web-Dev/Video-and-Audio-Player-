package com.github.kittinunf.fuel.core.requests;

import com.github.kittinunf.fuel.core.Response;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/String;"}, k = 3, mv = {1, 4, 0})
final class CancellableRequest$join$2$1$1 extends Lambda implements Function0<String> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Response f32349i;

    public final String d() {
        return "[CancellableRequest] joined to " + this.f32349i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return d();
    }
}
