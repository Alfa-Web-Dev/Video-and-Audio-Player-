package com.inmobi.media;

import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ge implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f46644a;

    public Ge(WebView r3) {
        Intrinsics.h(r3, "webView");
        this.f46644a = new WeakReference(r3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView r3 = (WebView) this.f46644a.get();
        if (r3 == null) goto L8;
        WebSettings r4 = r3.getSettings();
        if (r4 == null) goto L9;
        r4.setBlockNetworkLoads(true);
        return;
    L9:
        return;
    }
}
