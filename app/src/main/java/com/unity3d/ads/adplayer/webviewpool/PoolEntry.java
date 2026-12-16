package com.unity3d.ads.adplayer.webviewpool;

import android.webkit.WebView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "", "webView", "Landroid/webkit/WebView;", "client", "Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "<init>", "(Landroid/webkit/WebView;Lcom/unity3d/ads/adplayer/AndroidWebViewClient;)V", "getWebView", "()Landroid/webkit/WebView;", "getClient", "()Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PoolEntry {

    @NotNull
    private final AndroidWebViewClient client;

    @NotNull
    private final WebView webView;

    public PoolEntry(@NotNull WebView r3, @NotNull AndroidWebViewClient r4) {
        Intrinsics.h(r3, "webView");
        Intrinsics.h(r4, "client");
        this.webView = r3;
        this.client = r4;
    }

    public static /* synthetic */ PoolEntry copy$default(PoolEntry r3, WebView r4, AndroidWebViewClient r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.webView;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.client;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final WebView component1() {
        return this.webView;
    }

    @NotNull
    public final AndroidWebViewClient component2() {
        return this.client;
    }

    @NotNull
    public final PoolEntry copy(@NotNull WebView r3, @NotNull AndroidWebViewClient r4) {
        Intrinsics.h(r3, "webView");
        Intrinsics.h(r4, "client");
        return new PoolEntry(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PoolEntry) == true) goto L8;
        return false;
    L8:
        PoolEntry r6 = (PoolEntry) r5;
        if (Intrinsics.c(this.webView, r6.webView) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.client, r6.client) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final AndroidWebViewClient getClient() {
        return this.client;
    }

    @NotNull
    public final WebView getWebView() {
        return this.webView;
    }

    public int hashCode() {
        return (this.webView.hashCode() * 31) + this.client.hashCode();
    }

    @NotNull
    public String toString() {
        return "PoolEntry(webView=" + this.webView + ", client=" + this.client + ')';
    }
}
