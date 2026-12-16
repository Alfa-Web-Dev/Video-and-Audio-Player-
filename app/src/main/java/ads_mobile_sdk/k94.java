package ads_mobile_sdk;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k94 {
    public static void a(WebView r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return;
    L5:
        if (((ArrayList) yo.a(pk1.f12427b.f12428a).a()).size() <= 0) goto L9;
        r3.setWebViewClient(new l94(aj4.a(r3)));
        return;
    }

    public static boolean b(String r3) {
        if (r3 != null) goto L5;
    L12:
        return false;
    L5:
        if (r3.startsWith("omid-native") == false) goto L12;
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L13
        if ("omid-native".equals(r4.getScheme()) == false) goto L12;
        gj2.a(r4);     // Catch: Exception -> L13
        return true;
    }
}
