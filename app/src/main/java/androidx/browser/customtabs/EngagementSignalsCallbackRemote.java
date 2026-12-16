package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IEngagementSignalsCallback;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class EngagementSignalsCallbackRemote implements EngagementSignalsCallback {
    private static final String TAG = "EngagementSigsCallbkRmt";
    private final IEngagementSignalsCallback mCallbackBinder;

    private EngagementSignalsCallbackRemote(IEngagementSignalsCallback r3) {
        this.mCallbackBinder = r3;
    }

    static EngagementSignalsCallbackRemote fromBinder(IBinder r3) {
        return new EngagementSignalsCallbackRemote(IEngagementSignalsCallback.Stub.asInterface(r3));
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onGreatestScrollPercentageIncreased(@IntRange(from = 1, to = 100) int r3, Bundle r4) {
        this.mCallbackBinder.onGreatestScrollPercentageIncreased(r3, r4);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onSessionEnded(boolean r3, Bundle r4) {
        this.mCallbackBinder.onSessionEnded(r3, r4);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public void onVerticalScrollEvent(boolean r3, Bundle r4) {
        this.mCallbackBinder.onVerticalScrollEvent(r3, r4);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e(TAG, "RemoteException during IEngagementSignalsCallback transaction");
    }
}
