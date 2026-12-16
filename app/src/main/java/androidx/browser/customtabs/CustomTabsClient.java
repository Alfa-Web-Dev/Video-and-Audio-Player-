package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.util.Log;
import androidx.browser.auth.AuthTabCallback;
import androidx.browser.auth.AuthTabSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsClient {
    private static final String TAG = "CustomTabsClient";
    private final Context mApplicationContext;
    private final ICustomTabsService mService;
    private final ComponentName mServiceComponentName;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsClient$2, reason: invalid class name */
    class AnonymousClass2 extends IAuthTabCallback.Stub {
        private final Executor mExecutor;
        final /* synthetic */ CustomTabsClient this$0;
        final /* synthetic */ AuthTabCallback val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(CustomTabsClient r3, Executor r4, AuthTabCallback r5) {
            this.this$0 = r3;
            this.val$executor = r4;
            this.val$callback = r5;
            if (r4 != null) goto L6;
            r4 = new f(new Handler(Looper.getMainLooper()));
        L6:
            this.mExecutor = r4;
        }

        public static /* synthetic */ void N(AuthTabCallback r3, Bundle r4) {
            r3.onWarmupCompleted(r4);
        }

        public static /* synthetic */ void O(AuthTabCallback r3, int r4, Bundle r5) {
            r3.onNavigationEvent(r4, r5);
        }

        public static /* synthetic */ void P(AuthTabCallback r3, String r4, Bundle r5) {
            r3.onExtraCallback(r4, r5);
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onExtraCallback(final String r6, final Bundle r7) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r5 = this.val$callback;     // Catch: Throwable -> L9
            r4.execute(new c(r5, r6, r7));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r3);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public Bundle onExtraCallbackWithResult(String r4, Bundle r5) throws RemoteException {
            if (this.val$callback == null) goto L5;
            long r3 = Binder.clearCallingIdentity();
            Bundle r6 = this.val$callback.onExtraCallbackWithResult(r4, r5);     // Catch: Throwable -> L10
            Binder.restoreCallingIdentity(r3);
            return r6;
        L10:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        L5:
            return Bundle.EMPTY;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onNavigationEvent(final int r6, final Bundle r7) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r5 = this.val$callback;     // Catch: Throwable -> L9
            r4.execute(new d(r5, r6, r7));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r3);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        @Override // android.support.customtabs.IAuthTabCallback
        public void onWarmupCompleted(final Bundle r6) throws RemoteException {
            if (this.val$callback != null) goto L5;
            return;
        L5:
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L9
            final AuthTabCallback r5 = this.val$callback;     // Catch: Throwable -> L9
            r4.execute(new e(r5, r6));     // Catch: Throwable -> L9
            Binder.restoreCallingIdentity(r3);
            return;
        L9:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }
    }

    CustomTabsClient(ICustomTabsService r3, ComponentName r4, Context r5) {
        this.mService = r3;
        this.mServiceComponentName = r4;
        this.mApplicationContext = r5;
    }

    public static boolean bindCustomTabsService(Context r3, String r4, CustomTabsServiceConnection r5) {
        r5.setApplicationContext(r3.getApplicationContext());
        Intent r6 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (r4.isEmpty() == true) goto L7;
        r6.setPackage(r4);
        return r3.bindService(r6, r5, 33);
    L7:
        throw new IllegalArgumentException("Service Intents must be explicit");
    }

    public static boolean bindCustomTabsServicePreservePriority(Context r3, String r4, CustomTabsServiceConnection r5) {
        r5.setApplicationContext(r3.getApplicationContext());
        Intent r6 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        if (r4.isEmpty() == true) goto L7;
        r6.setPackage(r4);
        return r3.bindService(r6, r5, 1);
    L7:
        throw new IllegalArgumentException("Service Intents must be explicit");
    }

    public static boolean connectAndInitialize(Context r3, String r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        final Context r5 = r3.getApplicationContext();
        return bindCustomTabsService(r5, r4, new AnonymousClass1(r5));
    L8:
        return false;
    }

    private IAuthTabCallback.Stub createAuthTabCallbackWrapper(AuthTabCallback r3, Executor r4) {
        return new AnonymousClass2(this, r4, r3);
    }

    private ICustomTabsCallback.Stub createCallbackWrapper(final CustomTabsCallback r3) {
        return new AnonymousClass3(this, r3);
    }

    @ExperimentalPendingSession
    public static AuthTabSession.PendingSession createPendingAuthTabSession(Context r3, int r4, Executor r5, AuthTabCallback r6) {
        return new AuthTabSession.PendingSession(createSessionId(r3, r4), r5, r6);
    }

    private static PendingIntent createSessionId(Context r3, int r4) {
        return PendingIntent.getActivity(r3, r4, new Intent(), 67108864);
    }

    public static String getPackageName(Context r3, List<String> r4) {
        return getPackageName(r3, r4, false);
    }

    public static boolean isAuthTabSupported(Context r3, String r4) {
        return packageHasCategory(r3, r4, CustomTabsService.CATEGORY_AUTH_TAB);
    }

    public static boolean isEphemeralBrowsingSupported(Context r3, String r4) {
        return packageHasCategory(r3, r4, CustomTabsService.CATEGORY_EPHEMERAL_BROWSING);
    }

    public static boolean isSetNetworkSupported(Context r3, String r4) {
        return packageHasCategory(r3, r4, CustomTabsService.CATEGORY_SET_NETWORK);
    }

    private AuthTabSession newAuthTabSessionInternal(AuthTabCallback r3, Executor r4, PendingIntent r5) {
        IAuthTabCallback.Stub r6 = createAuthTabCallbackWrapper(r3, r4);
        Bundle r7 = new Bundle();     // Catch: RemoteException -> L8
        r7.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r5);     // Catch: RemoteException -> L8
        if (this.mService.newAuthTabSession(r6, r7) == true) goto L7;
        return null;
    L7:
        return new AuthTabSession(r6, this.mServiceComponentName, r5);
    L11:
        return null;
    }

    public static CustomTabsSession.PendingSession newPendingSession(Context r3, CustomTabsCallback r4, int r5) {
        return new CustomTabsSession.PendingSession(r4, createSessionId(r3, r5));
    }

    private CustomTabsSession newSessionInternal(CustomTabsCallback r4, PendingIntent r5) {
        ICustomTabsCallback.Stub r6 = createCallbackWrapper(r4);
        if (r5 == null) goto L5;
        Bundle r3 = new Bundle();     // Catch: RemoteException -> L10
        r3.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r5);     // Catch: RemoteException -> L10
        boolean r7 = this.mService.newSessionWithExtras(r6, r3);     // Catch: RemoteException -> L10
    L6:
        if (r7 == true) goto L9;
        return null;
    L9:
        return new CustomTabsSession(this.mService, r6, this.mServiceComponentName, r5);
    L5:
        r7 = this.mService.newSession(r6);     // Catch: RemoteException -> L10
    L13:
        return null;
    }

    private static boolean packageHasCategory(Context r3, String r4, String r5) {
        Iterator<ResolveInfo> r6 = r3.getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 64).iterator();
    L4:
        if (r6.hasNext() == false) goto L15;
        ResolveInfo r7 = r6.next();
        ServiceInfo r8 = r7.serviceInfo;
        if (r8 == null) goto L4;
        if (r4.equals(r8.packageName) == false) goto L4;
        IntentFilter r9 = r7.filter;
        if (r9 == null) goto L4;
        if (r9.hasCategory(r5) == false) goto L4;
        return true;
    L15:
        return false;
    }

    @ExperimentalPendingSession
    public AuthTabSession attachAuthTabSession(AuthTabSession.PendingSession r3) {
        return newAuthTabSessionInternal(r3.getCallback(), r3.getExecutor(), r3.getId());
    }

    public CustomTabsSession attachSession(CustomTabsSession.PendingSession r3) {
        return newSessionInternal(r3.getCallback(), r3.getId());
    }

    public Bundle extraCommand(String r3, Bundle r4) {
        return this.mService.extraCommand(r3, r4);
    L4:
        return null;
    }

    public AuthTabSession newAuthTabSession(AuthTabCallback r3, Executor r4) {
        return newAuthTabSessionInternal(r3, r4, null);
    }

    public CustomTabsSession newSession(CustomTabsCallback r3) {
        return newSessionInternal(r3, null);
    }

    public boolean warmup(long r3) {
        return this.mService.warmup(r3);
    L4:
        return false;
    }

    public static String getPackageName(Context r4, List<String> r5, boolean r6) {
        PackageManager r7 = r4.getPackageManager();
        if (r5 != null) goto L5;
        List<String> r3 = new ArrayList();
    L6:
        Intent r8 = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (r6 == true) goto L14;
        ResolveInfo r9 = r7.resolveActivity(r8, 0);
        if (r9 == null) goto L14;
        String r10 = r9.activityInfo.packageName;
        ArrayList r11 = new ArrayList(r3.size() + 1);
        r11.add(r10);
        if (r5 == null) goto L13;
        r11.addAll(r5);
    L13:
        r3 = r11;
    L14:
        Intent r12 = new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION);
        Iterator<String> r13 = r3.iterator();
    L16:
        if (r13.hasNext() == false) goto L21;
        String r14 = r13.next();
        r12.setPackage(r14);
        if (r7.resolveService(r12, 0) == null) goto L16;
        return r14;
    L21:
        if (Build.VERSION.SDK_INT < 30) goto L28;
        Log.w(TAG, "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    L28:
        return null;
    L5:
        r3 = r5;
        goto L6
    }

    public AuthTabSession newAuthTabSession(AuthTabCallback r3, Executor r4, int r5) {
        return newAuthTabSessionInternal(r3, r4, createSessionId(this.mApplicationContext, r5));
    }

    public CustomTabsSession newSession(CustomTabsCallback r3, int r4) {
        return newSessionInternal(r3, createSessionId(this.mApplicationContext, r4));
    }

    @ExperimentalPendingSession
    public static AuthTabSession.PendingSession createPendingAuthTabSession(Context r3, int r4) {
        return new AuthTabSession.PendingSession(createSessionId(r3, r4), null, null);
    }
}
