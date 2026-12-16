package com.iab.omid.library.vungle.webviewclient;

import ads_mobile_sdk.aj4;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.vungle.attestation.c;
import com.iab.omid.library.vungle.internal.g;
import com.iab.omid.library.vungle.internal.j;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(@NonNull WebView r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return;
    L5:
        if (c.a(g.b().a()).b() == false) goto L9;
        r3.setWebViewClient(new b(aj4.a(r3)));
        return;
    }

    public static boolean a(String r3) {
        if (r3 != null) goto L5;
    L12:
        return false;
    L5:
        if (r3.startsWith("omid-native") == false) goto L12;
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L13
        if ("omid-native".equals(r4.getScheme()) == false) goto L12;
        j.b(r4);     // Catch: Exception -> L13
        return true;
    }
}
