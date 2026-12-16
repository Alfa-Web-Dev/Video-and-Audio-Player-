package ads_mobile_sdk;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class yg2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f19057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zg2 f19059c;

    public yg2(zg2 r3, WebView r4, String r5) {
        this.f19059c = r3;
        this.f19057a = r4;
        this.f19058b = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zg2 r3 = this.f19059c;
        WebView r4 = this.f19057a;
        String r5 = this.f19058b;
        r3.getClass();
        zg2.a(r4, r5);
    }
}
