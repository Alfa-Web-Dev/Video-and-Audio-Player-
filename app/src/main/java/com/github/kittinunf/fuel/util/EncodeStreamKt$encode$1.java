package com.github.kittinunf.fuel.util;

import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljava/io/OutputStream;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "", "a", "(Ljava/io/OutputStream;Ljava/lang/String;)Ljava/lang/Void;"}, k = 3, mv = {1, 4, 0})
final class EncodeStreamKt$encode$1 extends Lambda implements Function2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f32475i;

    public final Void a(OutputStream r3, String r4) {
        Intrinsics.h(r3, "<anonymous parameter 0>");
        Intrinsics.h(r4, "<anonymous parameter 1>");
        throw new UnsupportedOperationException("Encoding " + this.f32475i + " is not supported. Expected one of gzip, deflate, identity.");
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        return a((OutputStream) r3, (String) r4);
    }
}
