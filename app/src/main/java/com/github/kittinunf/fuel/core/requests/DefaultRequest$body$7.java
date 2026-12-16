package com.github.kittinunf.fuel.core.requests;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/io/InputStream;", "d", "()Ljava/io/InputStream;"}, k = 3, mv = {1, 4, 0})
final class DefaultRequest$body$7 extends Lambda implements Function0<InputStream> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ File f32374i;

    public final InputStream d() {
        return new FileInputStream(this.f32374i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return d();
    }
}
