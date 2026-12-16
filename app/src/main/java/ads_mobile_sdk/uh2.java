package ads_mobile_sdk;

import android.content.Context;
import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes.dex */
public final class uh2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f16064a;

    public uh2(Context r3) {
        this.f16064a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSettings.getDefaultUserAgent(this.f16064a);     // Catch: Throwable -> L4
        return;
    }
}
