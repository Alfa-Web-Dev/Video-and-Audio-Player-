package ads_mobile_sdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class y34 implements Runnable {
    public y34() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler r3 = z34.f19655i;
        if (r3 == null) goto L6;
        r3.post(z34.f19656j);
        z34.f19655i.postDelayed(z34.f19657k, 200);
        return;
    }
}
