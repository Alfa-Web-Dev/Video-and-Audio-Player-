package org.chromium.net;

import android.app.Activity;
import org.chromium.base.ApplicationStatus;

/* JADX INFO: loaded from: classes7.dex */
public class RegistrationPolicyApplicationStatus extends NetworkChangeNotifierAutoDetect.RegistrationPolicy implements org.chromium.base.zzc {
    private boolean mDestroyed;

    public RegistrationPolicyApplicationStatus() {
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.RegistrationPolicy
    protected void destroy() {
        if (this.mDestroyed == false) goto L5;
        return;
    L5:
        ApplicationStatus.e(this);
        ApplicationStatus.h(this);
        this.mDestroyed = true;
    }

    @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.RegistrationPolicy
    protected void init(NetworkChangeNotifierAutoDetect r3) {
        super.init(r3);
        ApplicationStatus.d(this);
        ApplicationStatus.g(this);
        onApplicationStateChange(0);
    }

    public void onApplicationStateChange(int r3) {
        ApplicationStatus.a();
        unregister();
    }

    public void onWindowFocusChanged(Activity r3, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        if (isRegistrationFailed() == false) goto L8;
        register();
        return;
    }
}
