package androidx.browser.auth;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface AuthTabCallback {
    void onExtraCallback(String r3, Bundle r4);

    Bundle onExtraCallbackWithResult(String r3, Bundle r4);

    void onNavigationEvent(int r3, Bundle r4);

    void onWarmupCompleted(Bundle r3);
}
