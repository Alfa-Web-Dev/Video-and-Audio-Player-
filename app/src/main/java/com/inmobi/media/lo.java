package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class lo extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48699a;

    public lo(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.f48699a = true;
        super.destroy();
    }
}
