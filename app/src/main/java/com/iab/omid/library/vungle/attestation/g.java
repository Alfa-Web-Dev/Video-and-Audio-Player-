package com.iab.omid.library.vungle.attestation;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.webkit.WebViewFeature;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static boolean a(@NonNull WebView r3) {
    L9:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error during initialization of AttestationMessageListener", e);
        return false;
    L11:
        com.iab.omid.library.vungle.utils.d.a("androidx.webkit not available, skipping attestation listener initialization");
        return false;
    L3:
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER) == true) goto L5;
        return false;
    L5:
        if (c.a(com.iab.omid.library.vungle.internal.g.b().a()).b() == false) goto L17;
        f.a(r3);     // Catch: Exception -> L9 NoClassDefFoundError -> L11
        return true;
    L17:
        return false;
    }
}
