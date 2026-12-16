package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class t52 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f15138a;

    public t52(u52 r3) {
        this.f15138a = r3.f15842e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15138a.destroy();
    }
}
