package androidx.browser.trusted;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: loaded from: classes.dex */
public class TrustedWebActivityCallbackRemote {
    private final ITrustedWebActivityCallback mCallbackBinder;

    private TrustedWebActivityCallbackRemote(ITrustedWebActivityCallback r3) {
        this.mCallbackBinder = r3;
    }

    static TrustedWebActivityCallbackRemote fromBinder(IBinder r3) {
        if (r3 != null) goto L5;
        ITrustedWebActivityCallback r4 = null;
    L6:
        if (r4 != null) goto L9;
        return null;
    L9:
        return new TrustedWebActivityCallbackRemote(r4);
    L5:
        r4 = ITrustedWebActivityCallback.Stub.asInterface(r3);
        goto L6
    }

    public void runExtraCallback(String r3, Bundle r4) throws RemoteException {
        this.mCallbackBinder.onExtraCallback(r3, r4);
    }
}
