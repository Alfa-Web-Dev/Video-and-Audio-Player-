package com.github.kittinunf.fuel.core.extensions;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "key", "value", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;"}, k = 3, mv = {1, 4, 0})
final class FormattingKt$httpString$1$appendHeaderWithValue$1 extends Lambda implements Function2<String, String, StringBuilder> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ StringBuilder f32319i;

    public final StringBuilder a(String r3, String r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        StringBuilder r5 = this.f32319i;
        r5.append(r3 + " : " + r4);
        Intrinsics.g(r5, "append(value)");
        return StringsKt.q(r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        return a((String) r3, (String) r4);
    }
}
