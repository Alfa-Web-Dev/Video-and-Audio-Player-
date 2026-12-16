package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;
import android.util.Log;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class PostMessageServiceConnection implements PostMessageBackend, ServiceConnection {
    private static final String TAG = "PostMessageServConn";
    private final Object mLock;
    private boolean mMessageChannelCreated;
    private String mPackageName;
    private IPostMessageService mService;
    private final ICustomTabsCallback mSessionBinder;

    public PostMessageServiceConnection(CustomTabsSessionToken r3) {
        this.mLock = new Object();
        IBinder r4 = r3.getCallbackBinder();
        if (r4 == null) goto L7;
        this.mSessionBinder = ICustomTabsCallback.Stub.asInterface(r4);
        return;
    L7:
        throw new IllegalArgumentException("Provided session must have binder.");
    }

    private boolean isBoundToService() {
        if (this.mService == null) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean notifyMessageChannelReadyInternal(Bundle r5) {
        if (this.mService != null) goto L5;
        return false;
    L5:
        Object r3 = this.mLock;
        monitor-enter(r3);
        this.mService.onMessageChannelReady(this.mSessionBinder, r5);     // Catch: Throwable -> L11 RemoteException -> L13
        monitor-exit(r3);     // Catch: Throwable -> L11
        return true;
    L11:
        th = move-exception;
        throw th;
    L14:
        return false;
    }

    public boolean bindSessionToPostMessageService(Context r3, String r4) {
        Intent r5 = new Intent();
        r5.setClassName(r4, PostMessageService.class.getName());
        boolean r6 = r3.bindService(r5, this, 1);
        if (r6 == true) goto L5;
        Log.w(TAG, "Could not bind to PostMessageService in client.");
    L5:
        return r6;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void cleanup(Context r3) {
        if (isBoundToService() == false) goto L6;
        unbindFromContext(r3);
        return;
    }

    public final boolean notifyMessageChannelReady(Bundle r3) {
        this.mMessageChannelCreated = true;
        return notifyMessageChannelReadyInternal(r3);
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void onDisconnectChannel(Context r3) {
        unbindFromContext(r3);
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean onNotifyMessageChannelReady(Bundle r3) {
        return notifyMessageChannelReady(r3);
    }

    @Override // androidx.browser.customtabs.PostMessageBackend
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean onPostMessage(String r3, Bundle r4) {
        return postMessage(r3, r4);
    }

    public void onPostMessageServiceConnected() {
        if (this.mMessageChannelCreated == false) goto L6;
        notifyMessageChannelReadyInternal(null);
        return;
    }

    public void onPostMessageServiceDisconnected() {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        this.mService = IPostMessageService.Stub.asInterface(r4);
        onPostMessageServiceConnected();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        this.mService = null;
        onPostMessageServiceDisconnected();
    }

    public final boolean postMessage(String r5, Bundle r6) {
        if (this.mService != null) goto L5;
        return false;
    L5:
        Object r3 = this.mLock;
        monitor-enter(r3);
        this.mService.onPostMessage(this.mSessionBinder, r5, r6);     // Catch: Throwable -> L11 RemoteException -> L13
        monitor-exit(r3);     // Catch: Throwable -> L11
        return true;
    L11:
        th = move-exception;
        throw th;
    L14:
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setPackageName(String r3) {
        this.mPackageName = r3;
    }

    public void unbindFromContext(Context r3) {
        if (isBoundToService() == false) goto L6;
        r3.unbindService(this);
        this.mService = null;
        return;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean bindSessionToPostMessageService(Context r3) {
        String r4 = this.mPackageName;
        if (r4 == null) goto L7;
        return bindSessionToPostMessageService(r3, r4);
    L7:
        throw new IllegalStateException("setPackageName must be called before bindSessionToPostMessageService.");
    }
}
