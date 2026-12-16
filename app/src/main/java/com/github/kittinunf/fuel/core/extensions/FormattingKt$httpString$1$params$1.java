package com.github.kittinunf.fuel.core.extensions;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Pair;", "", "", "it", "", "a", "(Lkotlin/Pair;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 4, 0})
final class FormattingKt$httpString$1$params$1 extends Lambda implements Function1<Pair<? extends String, ? extends Object>, CharSequence> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FormattingKt$httpString$1$params$1 f32320i = null;

    static {
        f32320i = new FormattingKt$httpString$1$params$1();
    }

    FormattingKt$httpString$1$params$1() {
        super(1);
    }

    public final CharSequence a(Pair r3) {
        Intrinsics.h(r3, "it");
        return ((String) r3.j()) + '=' + r3.k();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        return a((Pair) r3);
    }
}
