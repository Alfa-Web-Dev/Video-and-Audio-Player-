package com.vungle.ads.internal.embeddedbrowser;

import android.webkit.WebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f80494a;

    public b(WebView r3) {
        this.f80494a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f80494a.goBack();
        return Unit.f86163a;
    }
}
