package androidx.webkit.internal;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ void a(List r3, ValueCallback r4) {
        WebView.setSafeBrowsingWhitelist(r3, r4);
    }
}
