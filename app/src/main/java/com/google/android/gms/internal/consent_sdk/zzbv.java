package com.google.android.gms.internal.consent_sdk;

import ads_mobile_sdk.pl4;
import ads_mobile_sdk.ql4;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzbv extends WebViewClient {
    final /* synthetic */ zzbx zza;

    /* synthetic */ zzbv(zzbx r3, zzbw r4) {
        Objects.requireNonNull(r3);
        this.zza = r3;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView r3, String r4) {
        zzbx r5 = this.zza;
        if (zzbx.zzf(r5, r4) == false) goto L6;
        zzbx.zza(r5).zze(r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r3, String r4) {
        zzbx r5 = this.zza;
        if (zzbx.zze(r5) == true) goto L6;
        Log.d("UserMessagingPlatform", "Wall html loaded.");
        zzbx.zzb(r5, true);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r3, int r4, String r5, String r6) {
        zzbx.zza(this.zza).zzf(r4, r5, r6);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(26)
    public final boolean onRenderProcessGone(WebView r5, RenderProcessGoneDetail r6) {
        if (r5 != null) goto L6;
        return true;
    L6:
        if (true == pl4.a(r6)) goto L8;
        String r3 = "was stopped by system";
    L9:
        Log.w("UserMessagingPlatform", "WebView render process " + r3 + ". Renderer priority at exit: " + ql4.a(r6));
        ViewGroup r7 = (ViewGroup) r5.getParent();
        if (r7 == null) goto L12;
        r7.removeView(r5);
    L12:
        r5.destroy();
        return true;
    L8:
        r3 = "crashed";
        goto L9
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(24)
    public final boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        String r5 = r4.getUrl().toString();
        zzbx r6 = this.zza;
        if (zzbx.zzf(r6, r5) == false) goto L6;
        zzbx.zza(r6).zze(r5);
        return true;
    L6:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r3, String r4) {
        zzbx r5 = this.zza;
        if (zzbx.zzf(r5, r4) == false) goto L6;
        zzbx.zza(r5).zze(r4);
        return true;
    L6:
        return false;
    }
}
