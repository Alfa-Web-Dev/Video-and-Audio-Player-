package ads_mobile_sdk;

import androidx.webkit.WebViewCompat;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class bt1 extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ct1 f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Timer f1518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dt1 f1519c;

    public bt1(dt1 r3, ct1 r4, Timer r5) {
        this.f1519c = r3;
        this.f1517a = r4;
        this.f1518b = r5;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ib4 r3 = this.f1519c.f3206g;
        WebViewCompat.removeWebMessageListener(r3.f6928a, r3.f6929b.a());
        this.f1517a.a(true);
        this.f1518b.cancel();
    }
}
