package androidx.webkit.internal;

import android.content.Context;
import android.net.Uri;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ValueCallback;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(27)
public class ApiHelperForOMR1 {
    private ApiHelperForOMR1() {
    }

    public static void backToSafety(SafeBrowsingResponse r3, boolean r4) {
        f.a(r3, r4);
    }

    public static Uri getSafeBrowsingPrivacyPolicyUrl() {
        return d.a();
    }

    public static void proceed(SafeBrowsingResponse r3, boolean r4) {
        i.a(r3, r4);
    }

    public static void setSafeBrowsingWhitelist(List<String> r3, ValueCallback<Boolean> r4) {
        e.a(r3, r4);
    }

    public static void showInterstitial(SafeBrowsingResponse r3, boolean r4) {
        h.a(r3, r4);
    }

    public static void startSafeBrowsing(Context r3, ValueCallback<Boolean> r4) {
        g.a(r3, r4);
    }
}
