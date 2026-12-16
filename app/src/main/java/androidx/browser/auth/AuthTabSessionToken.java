package androidx.browser.auth;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.IntentCompat;

/* JADX INFO: loaded from: classes.dex */
public final class AuthTabSessionToken {
    private static final String TAG = "AuthTabSessionToken";
    private final AuthTabCallback mCallback;
    private final IAuthTabCallback mCallbackBinder;
    private final PendingIntent mSessionId;

    static class MockCallback extends IAuthTabCallback.Stub {
        MockCallback() {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onExtraCallback(String r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public Bundle onExtraCallbackWithResult(String r3, Bundle r4) throws RemoteException {
            return Bundle.EMPTY;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onNavigationEvent(int r3, Bundle r4) throws RemoteException {
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onWarmupCompleted(Bundle r3) throws RemoteException {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AuthTabSessionToken(IAuthTabCallback r3, PendingIntent r4) {
        if (r3 != null) goto L8;
        if (r4 != null) goto L8;
        throw new IllegalStateException("AuthTabSessionToken must have either a session id or a callback (or both).");
    L8:
        this.mCallbackBinder = r3;
        this.mSessionId = r4;
        if (r3 != null) goto L11;
        AuthTabCallback r5 = null;
    L12:
        this.mCallback = r5;
        return;
    L11:
        r5 = new AnonymousClass1(this);
        goto L12
    }

    static /* synthetic */ IAuthTabCallback access$000(AuthTabSessionToken r3) {
        return r3.mCallbackBinder;
    }

    public static AuthTabSessionToken createSessionTokenFromIntent(Intent r4) {
        Bundle r3 = r4.getExtras();
        IAuthTabCallback r5 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        IBinder r6 = r3.getBinder(CustomTabsIntent.EXTRA_SESSION);
        PendingIntent r7 = (PendingIntent) IntentCompat.getParcelableExtra(r4, CustomTabsIntent.EXTRA_SESSION_ID, PendingIntent.class);
        if (r6 != null) goto L9;
        if (r7 != null) goto L9;
        return null;
    L9:
        if (r6 == null) goto L13;
        r5 = IAuthTabCallback.Stub.asInterface(r6);
    L13:
        return new AuthTabSessionToken(r5, r7);
    }

    private IBinder getCallbackBinderAssertNotNull() {
        IAuthTabCallback r3 = this.mCallbackBinder;
        if (r3 == null) goto L7;
        return r3.asBinder();
    L7:
        throw new IllegalStateException("AuthTabSessionToken must have valid binder or pending session");
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof AuthTabSessionToken) == true) goto L5;
        return false;
    L5:
        AuthTabSessionToken r7 = (AuthTabSessionToken) r6;
        PendingIntent r3 = r7.getId();
        PendingIntent r4 = this.mSessionId;
        boolean r5 = true;
        if (r4 != null) goto L8;
        boolean r8 = true;
    L9:
        if (r3 == null) goto L12;
        r5 = false;
    L12:
        if (r8 == r5) goto L14;
        return false;
    L14:
        if (r4 == null) goto L18;
        return r4.equals(r3);
    L18:
        return getCallbackBinderAssertNotNull().equals(r7.getCallbackBinderAssertNotNull());
    L8:
        r8 = false;
        goto L9
    }

    public AuthTabCallback getCallback() {
        return this.mCallback;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IBinder getCallbackBinder() {
        IAuthTabCallback r3 = this.mCallbackBinder;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.asBinder();
    }

    public PendingIntent getId() {
        return this.mSessionId;
    }

    public boolean hasId() {
        if (this.mSessionId == null) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        PendingIntent r3 = this.mSessionId;
        if (r3 == null) goto L7;
        return r3.hashCode();
    L7:
        return getCallbackBinderAssertNotNull().hashCode();
    }

    public boolean isAssociatedWith(AuthTabSession r3) {
        return r3.getBinder().equals(this.mCallbackBinder);
    }
}
