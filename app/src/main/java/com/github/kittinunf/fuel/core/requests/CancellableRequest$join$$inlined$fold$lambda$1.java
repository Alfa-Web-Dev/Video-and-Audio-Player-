package com.github.kittinunf.fuel.core.requests;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "d", "()Ljava/lang/String;", "com/github/kittinunf/fuel/core/requests/CancellableRequest$$special$$inlined$also$lambda$1"}, k = 3, mv = {1, 4, 0})
final class CancellableRequest$join$$inlined$fold$lambda$1 extends Lambda implements Function0<String> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Throwable f32348i;

    public final String d() {
        return "[CancellableRequest] joined to " + this.f32348i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return d();
    }
}
