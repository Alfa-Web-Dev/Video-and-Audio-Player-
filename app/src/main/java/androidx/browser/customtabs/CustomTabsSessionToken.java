package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsSessionToken {
    private static final String TAG = "CustomTabsSessionToken";
    private final CustomTabsCallback mCallback;
    final ICustomTabsCallback mCallbackBinder;
    private final PendingIntent mSessionId;

    static class MockCallback extends ICustomTabsCallback.Stub {
        MockCallback() {
        }

        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String r3, Bundle r4) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(String r3, Bundle r4) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityLayout(int r3, int r4, int r5, int r6, int r7, Bundle r8) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onActivityResized(int r3, int r4, Bundle r5) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle r3) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMinimized(Bundle r3) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int r3, Bundle r4) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String r3, Bundle r4) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int r3, Uri r4, boolean r5, Bundle r6) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onUnminimized(Bundle r3) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onWarmupCompleted(Bundle r3) {
        }
    }

    CustomTabsSessionToken(ICustomTabsCallback r3, PendingIntent r4) {
        if (r3 != null) goto L8;
        if (r4 != null) goto L8;
        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
    L8:
        this.mCallbackBinder = r3;
        this.mSessionId = r4;
        if (r3 != null) goto L11;
        CustomTabsCallback r5 = null;
    L12:
        this.mCallback = r5;
        return;
    L11:
        r5 = new AnonymousClass1(this);
        goto L12
    }

    public static CustomTabsSessionToken createMockSessionTokenForTesting() {
        return new CustomTabsSessionToken(new MockCallback(), null);
    }

    private IBinder getCallbackBinderAssertNotNull() {
        ICustomTabsCallback r3 = this.mCallbackBinder;
        if (r3 == null) goto L7;
        return r3.asBinder();
    L7:
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    public static CustomTabsSessionToken getSessionTokenFromIntent(Intent r3) {
        Bundle r4 = r3.getExtras();
        ICustomTabsCallback r5 = null;
        if (r4 != null) goto L5;
        return null;
    L5:
        IBinder r6 = r4.getBinder(CustomTabsIntent.EXTRA_SESSION);
        PendingIntent r7 = (PendingIntent) r3.getParcelableExtra(CustomTabsIntent.EXTRA_SESSION_ID);
        if (r6 != null) goto L9;
        if (r7 != null) goto L9;
        return null;
    L9:
        if (r6 == null) goto L13;
        r5 = ICustomTabsCallback.Stub.asInterface(r6);
    L13:
        return new CustomTabsSessionToken(r5, r7);
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof CustomTabsSessionToken) == true) goto L5;
        return false;
    L5:
        CustomTabsSessionToken r7 = (CustomTabsSessionToken) r6;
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

    public CustomTabsCallback getCallback() {
        return this.mCallback;
    }

    IBinder getCallbackBinder() {
        ICustomTabsCallback r3 = this.mCallbackBinder;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.asBinder();
    }

    PendingIntent getId() {
        return this.mSessionId;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean hasCallback() {
        if (this.mCallbackBinder == null) goto L6;
        return true;
    L6:
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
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

    public boolean isAssociatedWith(CustomTabsSession r3) {
        return r3.getBinder().equals(this.mCallbackBinder);
    }
}
