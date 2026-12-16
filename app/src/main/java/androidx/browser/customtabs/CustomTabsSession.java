package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.IAuthTabCallback;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import android.widget.RemoteViews;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabsSession {
    private static final String TAG = "CustomTabsSession";
    static final String TARGET_ORIGIN_KEY = "target_origin";
    private final ICustomTabsCallback mCallback;
    private final ComponentName mComponentName;
    private final PendingIntent mId;
    private final Object mLock;
    private final ICustomTabsService mService;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$1, reason: invalid class name */
    class AnonymousClass1 extends IEngagementSignalsCallback.Stub {
        private final Handler mHandler;
        final /* synthetic */ CustomTabsSession this$0;
        final /* synthetic */ EngagementSignalsCallback val$callback;

        AnonymousClass1(CustomTabsSession r3, EngagementSignalsCallback r4) {
            this.this$0 = r3;
            this.val$callback = r4;
            this.mHandler = new Handler(Looper.getMainLooper());
        }

        public static /* synthetic */ void N(EngagementSignalsCallback r3, boolean r4, Bundle r5) {
            r3.onVerticalScrollEvent(r4, r5);
        }

        public static /* synthetic */ void O(EngagementSignalsCallback r3, boolean r4, Bundle r5) {
            r3.onSessionEnded(r4, r5);
        }

        public static /* synthetic */ void P(EngagementSignalsCallback r3, int r4, Bundle r5) {
            r3.onGreatestScrollPercentageIncreased(r4, r5);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int r4, final Bundle r5) {
            Handler r3 = this.mHandler;
            final EngagementSignalsCallback r6 = this.val$callback;
            r3.post(new l(r6, r4, r5));
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean r4, final Bundle r5) {
            Handler r3 = this.mHandler;
            final EngagementSignalsCallback r6 = this.val$callback;
            r3.post(new k(r6, r4, r5));
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean r4, final Bundle r5) {
            Handler r3 = this.mHandler;
            final EngagementSignalsCallback r6 = this.val$callback;
            r3.post(new m(r6, r4, r5));
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$2, reason: invalid class name */
    class AnonymousClass2 extends IEngagementSignalsCallback.Stub {
        private final Executor mExecutor;
        final /* synthetic */ CustomTabsSession this$0;
        final /* synthetic */ EngagementSignalsCallback val$callback;
        final /* synthetic */ Executor val$executor;

        AnonymousClass2(CustomTabsSession r3, Executor r4, EngagementSignalsCallback r5) {
            this.this$0 = r3;
            this.val$executor = r4;
            this.val$callback = r5;
            this.mExecutor = r4;
        }

        public static /* synthetic */ void N(EngagementSignalsCallback r3, int r4, Bundle r5) {
            r3.onGreatestScrollPercentageIncreased(r4, r5);
        }

        public static /* synthetic */ void O(EngagementSignalsCallback r3, boolean r4, Bundle r5) {
            r3.onSessionEnded(r4, r5);
        }

        public static /* synthetic */ void P(EngagementSignalsCallback r3, boolean r4, Bundle r5) {
            r3.onVerticalScrollEvent(r4, r5);
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int r6, final Bundle r7) {
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r5 = this.val$callback;     // Catch: Throwable -> L6
            r4.execute(new o(r5, r6, r7));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r3);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean r6, final Bundle r7) {
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r5 = this.val$callback;     // Catch: Throwable -> L6
            r4.execute(new p(r5, r6, r7));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r3);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean r6, final Bundle r7) {
            long r3 = Binder.clearCallingIdentity();
            Executor r4 = this.mExecutor;     // Catch: Throwable -> L6
            final EngagementSignalsCallback r5 = this.val$callback;     // Catch: Throwable -> L6
            r4.execute(new n(r5, r6, r7));     // Catch: Throwable -> L6
            Binder.restoreCallingIdentity(r3);
            return;
        L6:
            th = move-exception;
            Binder.restoreCallingIdentity(r3);
            throw th;
        }
    }

    static class MockSession extends ICustomTabsService.Stub {
        MockSession() {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String r3, Bundle r4) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean isEngagementSignalsApiAvailable(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback r3, Uri r4, Bundle r5, List<Bundle> r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newAuthTabSession(IAuthTabCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback r3) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback r3, String r4, Bundle r5) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        @ExperimentalPrefetch
        public void prefetch(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        @ExperimentalPrefetch
        public void prefetchWithMultipleUrls(ICustomTabsCallback r3, List<Uri> r4, Bundle r5) throws RemoteException {
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback r3, Uri r4, int r5, Bundle r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback r3, Uri r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback r3, Uri r4, Bundle r5) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean setEngagementSignalsCallback(ICustomTabsCallback r3, IBinder r4, Bundle r5) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback r3, Bundle r4) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback r3, int r4, Uri r5, Bundle r6) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long r3) throws RemoteException {
            return false;
        }
    }

    public static class PendingSession {
        private final CustomTabsCallback mCallback;
        private final PendingIntent mId;

        PendingSession(CustomTabsCallback r3, PendingIntent r4) {
            this.mCallback = r3;
            this.mId = r4;
        }

        CustomTabsCallback getCallback() {
            return this.mCallback;
        }

        PendingIntent getId() {
            return this.mId;
        }
    }

    CustomTabsSession(ICustomTabsService r3, ICustomTabsCallback r4, ComponentName r5, PendingIntent r6) {
        this.mLock = new Object();
        this.mService = r3;
        this.mCallback = r4;
        this.mComponentName = r5;
        this.mId = r6;
    }

    private void addIdToBundle(Bundle r3) {
        PendingIntent r4 = this.mId;
        if (r4 == null) goto L6;
        r3.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r4);
        return;
    }

    private Bundle createBundleWithId(Bundle r3) {
        Bundle r4 = new Bundle();
        if (r3 == null) goto L5;
        r4.putAll(r3);
    L5:
        addIdToBundle(r4);
        return r4;
    }

    private IEngagementSignalsCallback.Stub createEngagementSignalsCallbackWrapper(EngagementSignalsCallback r3) {
        return new AnonymousClass1(this, r3);
    }

    @VisibleForTesting
    public static CustomTabsSession createMockSessionForTesting(ComponentName r4) {
        return new CustomTabsSession(new MockSession(), new CustomTabsSessionToken.MockCallback(), r4, null);
    }

    private Bundle createPostMessageExtraBundle(Uri r3) {
        Bundle r4 = new Bundle();
        if (r3 == null) goto L6;
        r4.putParcelable(TARGET_ORIGIN_KEY, r3);
    L6:
        if (this.mId == null) goto L9;
        addIdToBundle(r4);
    L9:
        if (r4.isEmpty() == false) goto L12;
        return null;
    L12:
        return r4;
    }

    IBinder getBinder() {
        return this.mCallback.asBinder();
    }

    ComponentName getComponentName() {
        return this.mComponentName;
    }

    PendingIntent getId() {
        return this.mId;
    }

    public boolean isEngagementSignalsApiAvailable(Bundle r3) throws RemoteException {
        Bundle r4 = createBundleWithId(r3);
        return this.mService.isEngagementSignalsApiAvailable(this.mCallback, r4);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    public boolean mayLaunchUrl(Uri r3, Bundle r4, List<Bundle> r5) {
        Bundle r6 = createBundleWithId(r4);
        return this.mService.mayLaunchUrl(this.mCallback, r3, r6, r5);
    L5:
        return false;
    }

    public int postMessage(String r4, Bundle r5) {
        Bundle r6 = createBundleWithId(r5);
        Object r3 = this.mLock;
        monitor-enter(r3);
        int r7 = this.mService.postMessage(this.mCallback, r4, r6);     // Catch: Throwable -> L7 RemoteException -> L9
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r7;
    L7:
        th = move-exception;
        throw th;
    L10:
        return -2;
    }

    @ExperimentalPrefetch
    public void prefetch(Uri r3, PrefetchOptions r4) {
        Bundle r5 = createBundleWithId(r4.toBundle());
        this.mService.prefetch(this.mCallback, r3, r5);     // Catch: RemoteException -> L5
        return;
    }

    public boolean receiveFile(Uri r3, int r4, Bundle r5) {
        Bundle r6 = createBundleWithId(r5);
        return this.mService.receiveFile(this.mCallback, r3, r4, r6);
    L5:
        return false;
    }

    public boolean requestPostMessageChannel(Uri r3) {
        return requestPostMessageChannel(r3, null, new Bundle());
    }

    public boolean setActionButton(Bitmap r3, String r4) {
        Bundle r5 = new Bundle();
        r5.putParcelable(CustomTabsIntent.KEY_ICON, r3);
        r5.putString(CustomTabsIntent.KEY_DESCRIPTION, r4);
        Bundle r6 = new Bundle();
        r6.putBundle(CustomTabsIntent.EXTRA_ACTION_BUTTON_BUNDLE, r5);
        addIdToBundle(r5);
        return this.mService.updateVisuals(this.mCallback, r6);
    L5:
        return false;
    }

    public boolean setEngagementSignalsCallback(EngagementSignalsCallback r3, Bundle r4) throws RemoteException {
        Bundle r5 = createBundleWithId(r4);
        IEngagementSignalsCallback.Stub r6 = createEngagementSignalsCallbackWrapper(r3);
        return this.mService.setEngagementSignalsCallback(this.mCallback, r6.asBinder(), r5);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }

    public boolean setSecondaryToolbarSwipeUpGesture(PendingIntent r3) {
        Bundle r4 = new Bundle();
        r4.putParcelable(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE, r3);
        addIdToBundle(r4);
        return this.mService.updateVisuals(this.mCallback, r4);
    L5:
        return false;
    }

    public boolean setSecondaryToolbarViews(RemoteViews r3, int[] r4, PendingIntent r5) {
        Bundle r6 = new Bundle();
        r6.putParcelable(CustomTabsIntent.EXTRA_REMOTEVIEWS, r3);
        r6.putIntArray(CustomTabsIntent.EXTRA_REMOTEVIEWS_VIEW_IDS, r4);
        r6.putParcelable(CustomTabsIntent.EXTRA_REMOTEVIEWS_PENDINGINTENT, r5);
        addIdToBundle(r6);
        return this.mService.updateVisuals(this.mCallback, r6);
    L5:
        return false;
    }

    @Deprecated
    public boolean setToolbarItem(int r3, Bitmap r4, String r5) {
        Bundle r6 = new Bundle();
        r6.putInt(CustomTabsIntent.KEY_ID, r3);
        r6.putParcelable(CustomTabsIntent.KEY_ICON, r4);
        r6.putString(CustomTabsIntent.KEY_DESCRIPTION, r5);
        Bundle r7 = new Bundle();
        r7.putBundle(CustomTabsIntent.EXTRA_ACTION_BUTTON_BUNDLE, r6);
        addIdToBundle(r7);
        return this.mService.updateVisuals(this.mCallback, r7);
    L5:
        return false;
    }

    public boolean validateRelationship(int r4, Uri r5, Bundle r6) {
        if (r4 >= 1) goto L5;
    L10:
        return false;
    L5:
        if (r4 > 2) goto L10;
        Bundle r7 = createBundleWithId(r6);
        return this.mService.validateRelationship(this.mCallback, r4, r5, r7);
    }

    private IEngagementSignalsCallback.Stub createEngagementSignalsCallbackWrapper(EngagementSignalsCallback r3, Executor r4) {
        return new AnonymousClass2(this, r4, r3);
    }

    public boolean requestPostMessageChannel(Uri r3, Uri r4, Bundle r5) {
        Bundle r6 = createPostMessageExtraBundle(r4);     // Catch: RemoteException -> L8
        if (r6 == null) goto L7;
        r5.putAll(r6);     // Catch: RemoteException -> L8
        return this.mService.requestPostMessageChannelWithExtras(this.mCallback, r3, r5);
    L7:
        return this.mService.requestPostMessageChannel(this.mCallback, r3);
    L8:
        return false;
    }

    @ExperimentalPrefetch
    public void prefetch(List<Uri> r3, PrefetchOptions r4) {
        Bundle r5 = createBundleWithId(r4.toBundle());
        this.mService.prefetchWithMultipleUrls(this.mCallback, r3, r5);     // Catch: RemoteException -> L5
        return;
    }

    public boolean setEngagementSignalsCallback(Executor r3, EngagementSignalsCallback r4, Bundle r5) throws RemoteException {
        Bundle r6 = createBundleWithId(r5);
        IEngagementSignalsCallback.Stub r7 = createEngagementSignalsCallbackWrapper(r4, r3);
        return this.mService.setEngagementSignalsCallback(this.mCallback, r7.asBinder(), r6);
    L5:
        e = move-exception;
        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
    }
}
