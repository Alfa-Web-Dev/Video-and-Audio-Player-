package ads_mobile_sdk;

import android.hardware.display.DisplayManager;

/* JADX INFO: loaded from: classes.dex */
public final class xh2 implements DisplayManager.DisplayListener {
    public xh2() {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int r3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int r3) {
        yh2.f19072a.submit(new wh2());
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int r3) {
    }
}
