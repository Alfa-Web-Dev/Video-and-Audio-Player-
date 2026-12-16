package ads_mobile_sdk;

import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qp0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f13199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rp0 f13200b;

    public qp0(rp0 r3, float r4) {
        this.f13200b = r3;
        this.f13199a = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        pp0 r3 = this.f13200b.f13938a.f14679e;
        float r4 = this.f13199a;
        li2 r5 = (li2) r3;
        r5.f9449a = r4;
        if (r5.f9453e != null) goto L5;
        r5.f9453e = da.f2641c;
    L5:
        Iterator r6 = Collections.unmodifiableCollection(r5.f9453e.f2643b).iterator();
    L7:
        if (r6.hasNext() == false) goto L9;
        ea r7 = ((ca) r6.next()).f1852d;
        zg2 r8 = zg2.f19897a;
        WebView r9 = (WebView) r7.f3564b.get();
        String r10 = r7.f3563a;
        r8.a(r9, "setDeviceVolume", new Object[]{Float.valueOf(r4), r10});
        goto L7
    }
}
