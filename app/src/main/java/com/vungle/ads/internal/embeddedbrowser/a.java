package com.vungle.ads.internal.embeddedbrowser;

import android.content.Context;
import android.webkit.WebView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f80492a = null;

    static {
        f80492a = new a();
    }

    public a() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        Context r4 = (Context) r3;
        Intrinsics.h(r4, "it");
        return new WebView(r4);
    }
}
