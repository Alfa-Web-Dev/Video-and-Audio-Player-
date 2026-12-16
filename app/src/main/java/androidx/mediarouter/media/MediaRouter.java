package androidx.mediarouter.media;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.ActivityManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.hardware.display.DisplayManagerCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pair;
import androidx.media.VolumeProviderCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouter {
    public static final int AVAILABILITY_FLAG_IGNORE_DEFAULT_ROUTE = 1;
    public static final int AVAILABILITY_FLAG_REQUIRE_MATCH = 2;
    public static final int CALLBACK_FLAG_FORCE_DISCOVERY = 8;
    public static final int CALLBACK_FLAG_PERFORM_ACTIVE_SCAN = 1;
    public static final int CALLBACK_FLAG_REQUEST_DISCOVERY = 4;
    public static final int CALLBACK_FLAG_UNFILTERED_EVENTS = 2;
    static final boolean DEBUG = false;
    static final String TAG = "MediaRouter";
    public static final int UNSELECT_REASON_DISCONNECTED = 1;
    public static final int UNSELECT_REASON_ROUTE_CHANGED = 3;
    public static final int UNSELECT_REASON_STOPPED = 2;
    public static final int UNSELECT_REASON_UNKNOWN = 0;
    static GlobalMediaRouter sGlobal;
    final ArrayList<CallbackRecord> mCallbackRecords;
    final Context mContext;

    public static abstract class Callback {
        public Callback() {
        }

        public void onProviderAdded(@NonNull MediaRouter r3, @NonNull ProviderInfo r4) {
        }

        public void onProviderChanged(@NonNull MediaRouter r3, @NonNull ProviderInfo r4) {
        }

        public void onProviderRemoved(@NonNull MediaRouter r3, @NonNull ProviderInfo r4) {
        }

        public void onRouteAdded(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        public void onRouteChanged(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        public void onRoutePresentationDisplayChanged(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        public void onRouteRemoved(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        @Deprecated
        public void onRouteSelected(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        @Deprecated
        public void onRouteUnselected(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        public void onRouteVolumeChanged(@NonNull MediaRouter r3, @NonNull RouteInfo r4) {
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public void onRouterParamsChanged(@NonNull MediaRouter r3, @Nullable MediaRouterParams r4) {
        }

        public void onRouteSelected(@NonNull MediaRouter r3, @NonNull RouteInfo r4, int r5) {
            onRouteSelected(r3, r4);
        }

        public void onRouteUnselected(@NonNull MediaRouter r3, @NonNull RouteInfo r4, int r5) {
            onRouteUnselected(r3, r4);
        }

        public void onRouteSelected(@NonNull MediaRouter r3, @NonNull RouteInfo r4, int r5, @NonNull RouteInfo r6) {
            onRouteSelected(r3, r4, r5);
        }
    }

    private static final class CallbackRecord {
        public final Callback mCallback;
        public int mFlags;
        public final MediaRouter mRouter;
        public MediaRouteSelector mSelector;
        public long mTimestamp;

        public CallbackRecord(MediaRouter r3, Callback r4) {
            this.mRouter = r3;
            this.mCallback = r4;
            this.mSelector = MediaRouteSelector.EMPTY;
        }

        public boolean filterRouteEvent(RouteInfo r3, int r4, RouteInfo r5, int r6) {
            if ((this.mFlags & 2) == 0) goto L5;
        L20:
            return true;
        L5:
            if (r3.matchesSelector(this.mSelector) == true) goto L20;
            if (MediaRouter.isTransferToLocalEnabled() == true) goto L10;
            return false;
        L10:
            if (r3.isDefaultOrBluetooth() == true) goto L12;
            return false;
        L12:
            if (r4 == 262) goto L14;
            return false;
        L14:
            if (r6 != 3) goto L23;
            if (r5 != null) goto L17;
            return false;
        L17:
            return !r5.isDefaultOrBluetooth();
        L23:
            return false;
        }
    }

    public static abstract class ControlRequestCallback {
        public ControlRequestCallback() {
        }

        public void onError(@Nullable String r3, @Nullable Bundle r4) {
        }

        public void onResult(@Nullable Bundle r3) {
        }
    }

    static final class GlobalMediaRouter implements SystemMediaRouteProvider.SyncCallback, RegisteredMediaRouteProviderWatcher.Callback {
        private MediaRouterActiveScanThrottlingHelper mActiveScanThrottlingHelper;
        final Context mApplicationContext;
        private RouteInfo mBluetoothRoute;
        private int mCallbackCount;
        final CallbackHandler mCallbackHandler;
        private MediaSessionCompat mCompatSession;
        RouteInfo mDefaultRoute;
        private MediaRouteDiscoveryRequest mDiscoveryRequest;
        private MediaRouteDiscoveryRequest mDiscoveryRequestForMr2Provider;
        private DisplayManagerCompat mDisplayManager;
        MediaRouteProvider.DynamicGroupRouteController.OnDynamicRoutesChangedListener mDynamicRoutesListener;
        boolean mIsInitialized;
        private final boolean mLowRam;
        private MediaSessionRecord mMediaSession;
        MediaRoute2Provider mMr2Provider;
        OnPrepareTransferListener mOnPrepareTransferListener;
        final RemoteControlClientCompat.PlaybackInfo mPlaybackInfo;
        private final ProviderCallback mProviderCallback;
        private final ArrayList<ProviderInfo> mProviders;
        MediaSessionCompat mRccMediaSession;

        @VisibleForTesting
        RegisteredMediaRouteProviderWatcher mRegisteredProviderWatcher;
        private final ArrayList<RemoteControlClientRecord> mRemoteControlClients;
        RouteInfo mRequestedRoute;
        MediaRouteProvider.RouteController mRequestedRouteController;
        final Map<String, MediaRouteProvider.RouteController> mRouteControllerMap;
        private MediaRouterParams mRouterParams;
        final ArrayList<WeakReference<MediaRouter>> mRouters;
        private final ArrayList<RouteInfo> mRoutes;
        RouteInfo mSelectedRoute;
        MediaRouteProvider.RouteController mSelectedRouteController;
        private final MediaSessionCompat.OnActiveChangeListener mSessionActiveListener;
        SystemMediaRouteProvider mSystemProvider;
        PrepareTransferNotifier mTransferNotifier;
        boolean mTransferReceiverDeclared;
        RouteInfo mTransferredRoute;
        MediaRouteProvider.RouteController mTransferredRouteController;
        private final Map<Pair<String, String>, String> mUniqueIdMap;

        private final class CallbackHandler extends Handler {
            public static final int MSG_PROVIDER_ADDED = 513;
            public static final int MSG_PROVIDER_CHANGED = 515;
            public static final int MSG_PROVIDER_REMOVED = 514;
            public static final int MSG_ROUTER_PARAMS_CHANGED = 769;
            public static final int MSG_ROUTE_ADDED = 257;
            public static final int MSG_ROUTE_ANOTHER_SELECTED = 264;
            public static final int MSG_ROUTE_CHANGED = 259;
            public static final int MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED = 261;
            public static final int MSG_ROUTE_REMOVED = 258;
            public static final int MSG_ROUTE_SELECTED = 262;
            public static final int MSG_ROUTE_UNSELECTED = 263;
            public static final int MSG_ROUTE_VOLUME_CHANGED = 260;
            private static final int MSG_TYPE_MASK = 65280;
            private static final int MSG_TYPE_PROVIDER = 512;
            private static final int MSG_TYPE_ROUTE = 256;
            private static final int MSG_TYPE_ROUTER = 768;
            private final List<RouteInfo> mDynamicGroupRoutes;
            private final ArrayList<CallbackRecord> mTempCallbackRecords;
            final /* synthetic */ GlobalMediaRouter this$0;

            CallbackHandler(GlobalMediaRouter r3) {
                this.this$0 = r3;
                this.mTempCallbackRecords = new ArrayList();
                this.mDynamicGroupRoutes = new ArrayList();
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void invokeCallback(CallbackRecord r6, int r7, Object r8, int r9) {
                MediaRouter r3 = r6.mRouter;
                Callback r4 = r6.mCallback;
                int r5 = 65280 & r7;
                if (r5 == 256) goto L24;
                if (r5 != 512) goto L7;
                ProviderInfo r10 = (ProviderInfo) r8;
                switch(r7) {
                    case 513: goto L21;
                    case 514: goto L19;
                    case 515: goto L17;
                    default: goto L59;
                };
            L17:
                r4.onProviderChanged(r3, r10);
                return;
            L19:
                r4.onProviderRemoved(r3, r10);
                return;
            L21:
                r4.onProviderAdded(r3, r10);
                return;
            L59:
                return;
            L7:
                if (r5 == 768) goto L10;
                return;
            L10:
                if (r7 != 769) goto L58;
                r4.onRouterParamsChanged(r3, (MediaRouterParams) r8);
                return;
            L58:
                return;
            L24:
                if (r7 == 264) goto L28;
                if (r7 == 262) goto L28;
                RouteInfo r11 = (RouteInfo) r8;
            L29:
                if (r7 == 264) goto L33;
                if (r7 == 262) goto L33;
                RouteInfo r12 = null;
            L34:
                if (r11 != null) goto L36;
                return;
            L36:
                if (r6.filterRouteEvent(r11, r7, r12, r9) == false) goto L60;
                switch(r7) {
                    case 257: goto L54;
                    case 258: goto L52;
                    case 259: goto L50;
                    case 260: goto L48;
                    case 261: goto L46;
                    case 262: goto L44;
                    case 263: goto L42;
                    case 264: goto L40;
                    default: goto L61;
                };
            L40:
                r4.onRouteSelected(r3, r11, r9, r12);
                return;
            L42:
                r4.onRouteUnselected(r3, r11, r9);
                return;
            L44:
                r4.onRouteSelected(r3, r11, r9, r11);
                return;
            L46:
                r4.onRoutePresentationDisplayChanged(r3, r11);
                return;
            L48:
                r4.onRouteVolumeChanged(r3, r11);
                return;
            L50:
                r4.onRouteChanged(r3, r11);
                return;
            L52:
                r4.onRouteRemoved(r3, r11);
                return;
            L54:
                r4.onRouteAdded(r3, r11);
                return;
            L61:
                return;
            L60:
                return;
            L33:
                r12 = (RouteInfo) ((Pair) r8).first;
            L28:
                r11 = (RouteInfo) ((Pair) r8).second;
                goto L29
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void syncWithSystemProvider(int r3, Object r4) {
                if (r3 != 262) goto L5;
                RouteInfo r5 = (RouteInfo) ((Pair) r4).second;
                this.this$0.mSystemProvider.onSyncRouteSelected(r5);
                if (this.this$0.mDefaultRoute != null) goto L19;
                return;
            L19:
                if (r5.isDefaultOrBluetooth() == false) goto L28;
                Iterator<RouteInfo> r6 = this.mDynamicGroupRoutes.iterator();
            L22:
                if (r6.hasNext() == false) goto L24;
                RouteInfo r7 = r6.next();
                this.this$0.mSystemProvider.onSyncRouteRemoved(r7);
                goto L22
            L24:
                this.mDynamicGroupRoutes.clear();
                return;
            L28:
                return;
            L5:
                if (r3 == 264) goto L14;
                switch(r3) {
                    case 257: goto L12;
                    case 258: goto L10;
                    case 259: goto L8;
                    default: goto L29;
                };
            L8:
                this.this$0.mSystemProvider.onSyncRouteChanged((RouteInfo) r4);
                return;
            L10:
                this.this$0.mSystemProvider.onSyncRouteRemoved((RouteInfo) r4);
                return;
            L12:
                this.this$0.mSystemProvider.onSyncRouteAdded((RouteInfo) r4);
                return;
            L29:
                return;
            L14:
                RouteInfo r8 = (RouteInfo) ((Pair) r4).second;
                this.mDynamicGroupRoutes.add(r8);
                this.this$0.mSystemProvider.onSyncRouteAdded(r8);
                this.this$0.mSystemProvider.onSyncRouteSelected(r8);
            }

            @Override // android.os.Handler
            public void handleMessage(Message r6) {
                int r3 = r6.what;
                Object r4 = r6.obj;
                int r7 = r6.arg1;
                if (r3 == 259) goto L5;
            L7:
                syncWithSystemProvider(r3, r4);
                int r5 = this.this$0.mRouters.size();     // Catch: Throwable -> L14
            L9:
                r5 = r5 - 1;     // Catch: Throwable -> L14
                if (r5 < 0) goto L17;
                MediaRouter r8 = this.this$0.mRouters.get(r5).get();     // Catch: Throwable -> L14
                if (r8 == null) goto L13;
                this.mTempCallbackRecords.addAll(r8.mCallbackRecords);     // Catch: Throwable -> L14
                goto L9
            L13:
                this.this$0.mRouters.remove(r5);     // Catch: Throwable -> L14
                goto L9
            L17:
                int r9 = this.mTempCallbackRecords.size();     // Catch: Throwable -> L14
                int r10 = 0;
            L18:
                if (r10 >= r9) goto L21;
                invokeCallback(this.mTempCallbackRecords.get(r10), r3, r4, r7);     // Catch: Throwable -> L14
                r10 = r10 + 1;
                goto L18
            L21:
                this.mTempCallbackRecords.clear();
                return;
            L14:
                th = move-exception;
                this.mTempCallbackRecords.clear();
                throw th;
            L5:
                if (this.this$0.getSelectedRoute().getId().equals(((RouteInfo) r4).getId()) == false) goto L7;
                this.this$0.updateSelectedRouteIfNeeded(true);
                goto L7
            }

            public void post(int r3, Object r4) {
                obtainMessage(r3, r4).sendToTarget();
            }

            public void post(int r3, Object r4, int r5) {
                Message r6 = obtainMessage(r3, r4);
                r6.arg1 = r5;
                r6.sendToTarget();
            }
        }

        private final class MediaSessionRecord {
            private int mControlType;
            private int mMaxVolume;
            private final MediaSessionCompat mMsCompat;
            private VolumeProviderCompat mVpCompat;
            final /* synthetic */ GlobalMediaRouter this$0;

            MediaSessionRecord(GlobalMediaRouter r3, Object r4) {
                this(r3, MediaSessionCompat.fromMediaSession(r3.mApplicationContext, r4));
            }

            public void clearVolumeHandling() {
                MediaSessionCompat r3 = this.mMsCompat;
                if (r3 == null) goto L6;
                r3.setPlaybackToLocal(this.this$0.mPlaybackInfo.playbackStream);
                this.mVpCompat = null;
                return;
            }

            public void configureVolume(final int r9, final int r10, final int r11, @Nullable final String r12) {
                if (this.mMsCompat == null) goto L15;
                VolumeProviderCompat r3 = this.mVpCompat;
                if (r3 != null) goto L7;
            L12:
                VolumeProviderCompat r4 = new AnonymousClass1(this, r9, r10, r11, r12);
                this.mVpCompat = r4;
                this.mMsCompat.setPlaybackToRemote(r4);
                return;
            L7:
                if (r9 != this.mControlType) goto L12;
                if (r10 != this.mMaxVolume) goto L12;
                r3.setCurrentVolume(r11);
                return;
            }

            public MediaSessionCompat.Token getToken() {
                MediaSessionCompat r3 = this.mMsCompat;
                if (r3 != null) goto L5;
                return null;
            L5:
                return r3.getSessionToken();
            }

            MediaSessionRecord(GlobalMediaRouter r3, MediaSessionCompat r4) {
                this.this$0 = r3;
                this.mMsCompat = r4;
            }
        }

        final class Mr2ProviderCallback extends MediaRoute2Provider.Callback {
            final /* synthetic */ GlobalMediaRouter this$0;

            Mr2ProviderCallback(GlobalMediaRouter r3) {
                this.this$0 = r3;
            }

            @Override // androidx.mediarouter.media.MediaRoute2Provider.Callback
            public void onReleaseController(@NonNull MediaRouteProvider.RouteController r3) {
                if (r3 != this.this$0.mSelectedRouteController) goto L7;
                selectRouteToFallbackRoute(2);
                return;
            L7:
                if (MediaRouter.DEBUG == false) goto L10;
                Log.d(MediaRouter.TAG, "A RouteController unrelated to the selected route is released. controller=" + r3);
                return;
            }

            @Override // androidx.mediarouter.media.MediaRoute2Provider.Callback
            public void onSelectFallbackRoute(int r3) {
                selectRouteToFallbackRoute(r3);
            }

            @Override // androidx.mediarouter.media.MediaRoute2Provider.Callback
            public void onSelectRoute(@NonNull String r5, int r6) {
                Iterator<RouteInfo> r3 = this.this$0.getRoutes().iterator();
            L4:
                if (r3.hasNext() == false) goto L11;
                RouteInfo r4 = r3.next();
                if (r4.getProviderInstance() != this.this$0.mMr2Provider) goto L4;
                if (TextUtils.equals(r5, r4.getDescriptorId()) == false) goto L4;
            L12:
                if (r4 != null) goto L15;
                Log.w(MediaRouter.TAG, "onSelectRoute: The target RouteInfo is not found for descriptorId=" + r5);
                return;
            L15:
                this.this$0.selectRouteInternal(r4, r6);
                return;
            L11:
                r4 = null;
                goto L12
            }

            void selectRouteToFallbackRoute(int r3) {
                RouteInfo r4 = this.this$0.chooseFallbackRoute();
                if (this.this$0.getSelectedRoute() == r4) goto L6;
                this.this$0.selectRouteInternal(r4, r3);
                return;
            }
        }

        private final class ProviderCallback extends MediaRouteProvider.Callback {
            final /* synthetic */ GlobalMediaRouter this$0;

            ProviderCallback(GlobalMediaRouter r3) {
                this.this$0 = r3;
            }

            @Override // androidx.mediarouter.media.MediaRouteProvider.Callback
            public void onDescriptorChanged(@NonNull MediaRouteProvider r3, MediaRouteProviderDescriptor r4) {
                this.this$0.updateProviderDescriptor(r3, r4);
            }
        }

        private final class RemoteControlClientRecord implements RemoteControlClientCompat.VolumeCallback {
            private boolean mDisconnected;
            private final RemoteControlClientCompat mRccCompat;
            final /* synthetic */ GlobalMediaRouter this$0;

            public RemoteControlClientRecord(GlobalMediaRouter r3, Object r4) {
                this.this$0 = r3;
                RemoteControlClientCompat r5 = RemoteControlClientCompat.obtain(r3.mApplicationContext, r4);
                this.mRccCompat = r5;
                r5.setVolumeCallback(this);
                updatePlaybackInfo();
            }

            public void disconnect() {
                this.mDisconnected = true;
                this.mRccCompat.setVolumeCallback(null);
            }

            public Object getRemoteControlClient() {
                return this.mRccCompat.getRemoteControlClient();
            }

            @Override // androidx.mediarouter.media.RemoteControlClientCompat.VolumeCallback
            public void onVolumeSetRequest(int r3) {
                if (this.mDisconnected == true) goto L8;
                RouteInfo r4 = this.this$0.mSelectedRoute;
                if (r4 == null) goto L9;
                r4.requestSetVolume(r3);
                return;
            L9:
                return;
            }

            @Override // androidx.mediarouter.media.RemoteControlClientCompat.VolumeCallback
            public void onVolumeUpdateRequest(int r3) {
                if (this.mDisconnected == true) goto L8;
                RouteInfo r4 = this.this$0.mSelectedRoute;
                if (r4 == null) goto L9;
                r4.requestUpdateVolume(r3);
                return;
            L9:
                return;
            }

            public void updatePlaybackInfo() {
                this.mRccCompat.setPlaybackInfo(this.this$0.mPlaybackInfo);
            }
        }

        GlobalMediaRouter(Context r3) {
            this.mRouters = new ArrayList();
            this.mRoutes = new ArrayList();
            this.mUniqueIdMap = new HashMap();
            this.mProviders = new ArrayList();
            this.mRemoteControlClients = new ArrayList();
            this.mPlaybackInfo = new RemoteControlClientCompat.PlaybackInfo();
            this.mProviderCallback = new ProviderCallback(this);
            this.mCallbackHandler = new CallbackHandler(this);
            this.mRouteControllerMap = new HashMap();
            this.mSessionActiveListener = new AnonymousClass1(this);
            this.mDynamicRoutesListener = new AnonymousClass3(this);
            this.mApplicationContext = r3;
            this.mLowRam = ActivityManagerCompat.isLowRamDevice((ActivityManager) r3.getSystemService("activity"));
        }

        private ProviderInfo findProviderInfo(MediaRouteProvider r4) {
            int r3 = this.mProviders.size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L9;
            if (this.mProviders.get(r5).mProviderInstance == r4) goto L7;
            r5 = r5 + 1;
            goto L3
        L7:
            return this.mProviders.get(r5);
        L9:
            return null;
        }

        private int findRemoteControlClientRecord(Object r4) {
            int r3 = this.mRemoteControlClients.size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            if (this.mRemoteControlClients.get(r5).getRemoteControlClient() == r4) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r5;
        L8:
            return -1;
        }

        private int findRouteByUniqueId(String r4) {
            int r3 = this.mRoutes.size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            if (this.mRoutes.get(r5).mUniqueId.equals(r4) == true) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r5;
        L8:
            return -1;
        }

        private boolean isSystemDefaultRoute(RouteInfo r3) {
            if (r3.getProviderInstance() == this.mSystemProvider) goto L5;
            return false;
        L5:
            if (r3.mDescriptorId.equals(SystemMediaRouteProvider.DEFAULT_ROUTE_ID) == false) goto L10;
            return true;
        L10:
            return false;
        }

        private boolean isSystemLiveAudioOnlyRoute(RouteInfo r3) {
            if (r3.getProviderInstance() == this.mSystemProvider) goto L5;
            return false;
        L5:
            if (r3.supportsControlCategory(MediaControlIntent.CATEGORY_LIVE_AUDIO) == true) goto L7;
            return false;
        L7:
            if (r3.supportsControlCategory(MediaControlIntent.CATEGORY_LIVE_VIDEO) == true) goto L13;
            return true;
        L13:
            return false;
        }

        private void setMediaSessionRecord(MediaSessionRecord r3) {
            MediaSessionRecord r4 = this.mMediaSession;
            if (r4 == null) goto L5;
            r4.clearVolumeHandling();
        L5:
            this.mMediaSession = r3;
            if (r3 == null) goto L9;
            updatePlaybackInfoFromSelectedRoute();
            return;
        }

        private void start() {
            this.mActiveScanThrottlingHelper = new MediaRouterActiveScanThrottlingHelper(new AnonymousClass2(this));
            addProvider(this.mSystemProvider);
            MediaRoute2Provider r3 = this.mMr2Provider;
            if (r3 == null) goto L5;
            addProvider(r3);
        L5:
            RegisteredMediaRouteProviderWatcher r4 = new RegisteredMediaRouteProviderWatcher(this.mApplicationContext, this);
            this.mRegisteredProviderWatcher = r4;
            r4.start();
        }

        private void updateMr2ProviderDiscoveryRequest(@NonNull MediaRouteSelector r3, boolean r4) {
            if (isMediaTransferEnabled() == false) goto L25;
            MediaRouteDiscoveryRequest r5 = this.mDiscoveryRequestForMr2Provider;
            if (r5 == null) goto L13;
            if (r5.getSelector().equals(r3) == false) goto L13;
            if (this.mDiscoveryRequestForMr2Provider.isActiveScan() != r4) goto L13;
            return;
        L13:
            if (r3.isEmpty() == false) goto L19;
            if (r4 == true) goto L19;
            if (this.mDiscoveryRequestForMr2Provider != null) goto L18;
            return;
        L18:
            this.mDiscoveryRequestForMr2Provider = null;
        L21:
            if (MediaRouter.DEBUG == false) goto L23;
            Log.d(MediaRouter.TAG, "Updated MediaRoute2Provider's discovery request: " + this.mDiscoveryRequestForMr2Provider);
        L23:
            this.mMr2Provider.setDiscoveryRequest(this.mDiscoveryRequestForMr2Provider);
            return;
        L19:
            this.mDiscoveryRequestForMr2Provider = new MediaRouteDiscoveryRequest(r3, r4);
            goto L21
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void updateProviderContents(ProviderInfo r13, MediaRouteProviderDescriptor r14) {
            if (r13.updateDescriptor(r14) == true) goto L5;
            return;
        L5:
            int r3 = 0;
            if (r14 != null) goto L8;
        L56:
            Log.w(MediaRouter.TAG, "Ignoring invalid provider descriptor: " + r14);
            boolean r5 = false;
        L57:
            int r15 = r13.mRoutes.size() - 1;
        L58:
            if (r15 < r3) goto L60;
            RouteInfo r4 = r13.mRoutes.get(r15);
            r4.maybeUpdateDescriptor(null);
            this.mRoutes.remove(r4);
            r15 = r15 - 1;
            goto L58
        L60:
            updateSelectedRouteIfNeeded(r5);
            int r16 = r13.mRoutes.size() - 1;
        L61:
            if (r16 < r3) goto L67;
            RouteInfo r6 = r13.mRoutes.remove(r16);
            if (MediaRouter.DEBUG == false) goto L65;
            Log.d(MediaRouter.TAG, "Route removed: " + r6);
        L65:
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTE_REMOVED, r6);
            r16 = r16 - 1;
            goto L61
        L67:
            if (MediaRouter.DEBUG == false) goto L69;
            Log.d(MediaRouter.TAG, "Provider changed: " + r13);
        L69:
            this.mCallbackHandler.post(CallbackHandler.MSG_PROVIDER_CHANGED, r13);
            return;
        L8:
            if (r14.isValid() == false) goto L10;
        L11:
            List<MediaRouteDescriptor> r17 = r14.getRoutes();
            ArrayList r7 = new ArrayList();
            ArrayList r8 = new ArrayList();
            Iterator<MediaRouteDescriptor> r18 = r17.iterator();
            r5 = false;
        L13:
            if (r18.hasNext() == false) goto L41;
            MediaRouteDescriptor r9 = r18.next();
            if (r9 == null) goto L40;
            if (r9.isValid() == false) goto L40;
            String r10 = r9.getId();
            int r11 = r13.findRouteIndexByDescriptorId(r10);
            if (r11 < 0) goto L21;
            if (r11 < r3) goto L30;
            RouteInfo r12 = r13.mRoutes.get(r11);
            int r19 = r3 + 1;
            Collections.swap(r13.mRoutes, r11, r3);
            if (r9.getGroupMemberIds().size() <= 0) goto L35;
            r8.add(new Pair(r12, r9));
        L39:
            r3 = r19;
            goto L13
        L35:
            if (updateRouteDescriptorAndNotify(r12, r9) == 0) goto L39;
            if (r12 != this.mSelectedRoute) goto L39;
            r5 = true;
            goto L39
        L30:
            Log.w(MediaRouter.TAG, "Ignoring route descriptor with duplicate id: " + r9);
            goto L13
        L21:
            RouteInfo r110 = new RouteInfo(r13, r10, assignRouteUniqueId(r13, r10));
            int r111 = r3 + 1;
            r13.mRoutes.add(r3, r110);
            this.mRoutes.add(r110);
            if (r9.getGroupMemberIds().size() <= 0) goto L24;
            r7.add(new Pair(r110, r9));
        L28:
            r3 = r111;
            goto L13
        L24:
            r110.maybeUpdateDescriptor(r9);
            if (MediaRouter.DEBUG == false) goto L27;
            Log.d(MediaRouter.TAG, "Route added: " + r110);
        L27:
            this.mCallbackHandler.post(257, r110);
        L40:
            Log.w(MediaRouter.TAG, "Ignoring invalid system route descriptor: " + r9);
            goto L13
        L41:
            Iterator r112 = r7.iterator();
        L43:
            if (r112.hasNext() == false) goto L48;
            Pair r20 = (Pair) r112.next();
            RouteInfo r21 = (RouteInfo) r20.first;
            r21.maybeUpdateDescriptor((MediaRouteDescriptor) r20.second);
            if (MediaRouter.DEBUG == false) goto L47;
            Log.d(MediaRouter.TAG, "Route added: " + r21);
        L47:
            this.mCallbackHandler.post(257, r21);
            goto L43
        L48:
            Iterator r113 = r8.iterator();
        L50:
            if (r113.hasNext() == false) goto L57;
            Pair r22 = (Pair) r113.next();
            RouteInfo r23 = (RouteInfo) r22.first;
            if (updateRouteDescriptorAndNotify(r23, (MediaRouteDescriptor) r22.second) == 0) goto L50;
            if (r23 != this.mSelectedRoute) goto L50;
            r5 = true;
            goto L50
        L10:
            if (r14 != this.mSystemProvider.getDescriptor()) goto L56;
            goto L11
        }

        void addMemberToDynamicGroup(@NonNull RouteInfo r3) {
            if ((this.mSelectedRouteController instanceof MediaRouteProvider.DynamicGroupRouteController) == false) goto L15;
            RouteInfo.DynamicGroupState r4 = getDynamicGroupState(r3);
            if (this.mSelectedRoute.getMemberRoutes().contains(r3) == true) goto L12;
            if (r4 == null) goto L12;
            if (r4.isGroupable() == false) goto L12;
            ((MediaRouteProvider.DynamicGroupRouteController) this.mSelectedRouteController).onAddMemberRoute(r3.getDescriptorId());
            return;
        L12:
            Log.w(MediaRouter.TAG, "Ignoring attempt to add a non-groupable route to dynamic group : " + r3);
            return;
        L15:
            throw new IllegalStateException("There is no currently selected dynamic group route.");
        }

        @Override // androidx.mediarouter.media.RegisteredMediaRouteProviderWatcher.Callback
        public void addProvider(@NonNull MediaRouteProvider r4) {
            if (findProviderInfo(r4) != null) goto L9;
            ProviderInfo r3 = new ProviderInfo(r4);
            this.mProviders.add(r3);
            if (MediaRouter.DEBUG == false) goto L7;
            Log.d(MediaRouter.TAG, "Provider added: " + r3);
        L7:
            this.mCallbackHandler.post(513, r3);
            updateProviderContents(r3, r4.getDescriptor());
            r4.setCallback(this.mProviderCallback);
            r4.setDiscoveryRequest(this.mDiscoveryRequest);
            return;
        }

        public void addRemoteControlClient(Object r3) {
            if (findRemoteControlClientRecord(r3) >= 0) goto L6;
            RemoteControlClientRecord r4 = new RemoteControlClientRecord(this, r3);
            this.mRemoteControlClients.add(r4);
            return;
        }

        String assignRouteUniqueId(ProviderInfo r6, String r7) {
            String r8 = r6.getComponentName().flattenToShortString();
            String r3 = r8 + ":" + r7;
            if (findRouteByUniqueId(r3) >= 0) goto L6;
            this.mUniqueIdMap.put(new Pair(r8, r7), r3);
            return r3;
        L6:
            Log.w(MediaRouter.TAG, "Either " + r7 + " isn't unique in " + r8 + " or we're trying to assign a unique ID for an already added route");
            int r4 = 2;
        L7:
            String r5 = String.format(Locale.US, "%s_%d", new Object[]{r3, Integer.valueOf(r4)});
            if (findRouteByUniqueId(r5) < 0) goto L9;
            r4 = r4 + 1;
            goto L7
        L9:
            this.mUniqueIdMap.put(new Pair(r8, r7), r5);
            return r5;
        }

        RouteInfo chooseFallbackRoute() {
            Iterator<RouteInfo> r3 = this.mRoutes.iterator();
        L4:
            if (r3.hasNext() == false) goto L13;
            RouteInfo r4 = r3.next();
            if (r4 == this.mDefaultRoute) goto L4;
            if (isSystemLiveAudioOnlyRoute(r4) == false) goto L4;
            if (r4.isSelectable() == false) goto L4;
            return r4;
        L13:
            return this.mDefaultRoute;
        }

        @SuppressLint({"NewApi", "SyntheticAccessor"})
        void ensureInitialized() {
            if (this.mIsInitialized == false) goto L5;
            return;
        L5:
            this.mIsInitialized = true;
            if (Build.VERSION.SDK_INT < 30) goto L8;
            this.mTransferReceiverDeclared = MediaTransferReceiver.isDeclared(this.mApplicationContext);
        L10:
            if (this.mTransferReceiverDeclared == false) goto L12;
            this.mMr2Provider = new MediaRoute2Provider(this.mApplicationContext, new Mr2ProviderCallback(this));
        L13:
            this.mSystemProvider = SystemMediaRouteProvider.obtain(this.mApplicationContext, this);
            start();
            return;
        L12:
            this.mMr2Provider = null;
            goto L13
        L8:
            this.mTransferReceiverDeclared = false;
            goto L10
        }

        RouteInfo getBluetoothRoute() {
            return this.mBluetoothRoute;
        }

        int getCallbackCount() {
            return this.mCallbackCount;
        }

        public ContentResolver getContentResolver() {
            return this.mApplicationContext.getContentResolver();
        }

        @NonNull
        RouteInfo getDefaultRoute() {
            RouteInfo r3 = this.mDefaultRoute;
            if (r3 == null) goto L6;
            return r3;
        L6:
            throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
        }

        public Display getDisplay(int r3) {
            if (this.mDisplayManager != null) goto L6;
            this.mDisplayManager = DisplayManagerCompat.getInstance(this.mApplicationContext);
        L6:
            return this.mDisplayManager.getDisplay(r3);
        }

        @Nullable
        RouteInfo.DynamicGroupState getDynamicGroupState(RouteInfo r3) {
            return this.mSelectedRoute.getDynamicGroupState(r3);
        }

        public MediaSessionCompat.Token getMediaSessionToken() {
            MediaSessionRecord r3 = this.mMediaSession;
            if (r3 != null) goto L5;
            MediaSessionCompat r4 = this.mCompatSession;
            if (r4 != null) goto L9;
            return null;
        L9:
            return r4.getSessionToken();
        L5:
            return r3.getToken();
        }

        public Context getProviderContext(String r3) {
            if (r3.equals("android") == true) goto L5;
            return this.mApplicationContext.createPackageContext(r3, 4);
        L8:
            return null;
        L5:
            return this.mApplicationContext;
        }

        @Nullable
        List<ProviderInfo> getProviders() {
            return this.mProviders;
        }

        public RouteInfo getRoute(String r4) {
            Iterator<RouteInfo> r3 = this.mRoutes.iterator();
        L4:
            if (r3.hasNext() == false) goto L8;
            RouteInfo r5 = r3.next();
            if (r5.mUniqueId.equals(r4) == false) goto L4;
            return r5;
        L8:
            return null;
        }

        public MediaRouter getRouter(Context r4) {
            int r3 = this.mRouters.size();
        L3:
            r3 = r3 - 1;
            if (r3 < 0) goto L11;
            MediaRouter r5 = this.mRouters.get(r3).get();
            if (r5 == null) goto L7;
            if (r5.mContext != r4) goto L3;
            return r5;
        L7:
            this.mRouters.remove(r3);
            goto L3
        L11:
            MediaRouter r6 = new MediaRouter(r4);
            this.mRouters.add(new WeakReference(r6));
            return r6;
        }

        @Nullable
        MediaRouterParams getRouterParams() {
            return this.mRouterParams;
        }

        public List<RouteInfo> getRoutes() {
            return this.mRoutes;
        }

        @NonNull
        RouteInfo getSelectedRoute() {
            RouteInfo r3 = this.mSelectedRoute;
            if (r3 == null) goto L6;
            return r3;
        L6:
            throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
        }

        String getUniqueId(ProviderInfo r3, String r4) {
            String r5 = r3.getComponentName().flattenToShortString();
            return this.mUniqueIdMap.get(new Pair(r5, r4));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public boolean isGroupVolumeUxEnabled() {
            MediaRouterParams r3 = this.mRouterParams;
            if (r3 == null) goto L11;
            Bundle r4 = r3.mExtras;
            if (r4 == null) goto L11;
            if (r4.getBoolean(MediaRouterParams.ENABLE_GROUP_VOLUME_UX, true) == true) goto L11;
            return false;
        L11:
            return true;
        }

        boolean isMediaTransferEnabled() {
            if (this.mTransferReceiverDeclared == false) goto L10;
            MediaRouterParams r3 = this.mRouterParams;
            if (r3 != null) goto L7;
            return true;
        L7:
            if (r3.isMediaTransferReceiverEnabled() == false) goto L13;
            return true;
        L13:
            return false;
        L10:
            return false;
        }

        public boolean isRouteAvailable(MediaRouteSelector r9, int r10) {
            if (r9.isEmpty() == false) goto L6;
            return false;
        L6:
            if ((r10 & 2) == 0) goto L8;
        L10:
            MediaRouterParams r3 = this.mRouterParams;
            if (r3 != null) goto L13;
        L17:
            boolean r4 = false;
        L18:
            int r5 = this.mRoutes.size();
            int r6 = 0;
        L19:
            if (r6 >= r5) goto L35;
            RouteInfo r7 = this.mRoutes.get(r6);
            if ((r10 & 1) != 0) goto L23;
        L25:
            if (r4 == false) goto L32;
            if (r7.isDefaultOrBluetooth() == true) goto L32;
            if (r7.getProviderInstance() == this.mMr2Provider) goto L32;
        L34:
            r6 = r6 + 1;
        L32:
            if (r7.matchesSelector(r9) == false) goto L34;
            return true;
        L23:
            if (r7.isDefaultOrBluetooth() == false) goto L25;
        L35:
            return false;
        L13:
            if (r3.isOutputSwitcherEnabled() == false) goto L17;
            if (isMediaTransferEnabled() == false) goto L17;
            r4 = true;
            goto L18
        L8:
            if (this.mLowRam == false) goto L10;
            return true;
        }

        boolean isTransferToLocalEnabled() {
            MediaRouterParams r3 = this.mRouterParams;
            if (r3 != null) goto L7;
            return false;
        L7:
            return r3.isTransferToLocalEnabled();
        }

        void maybeUpdateMemberRouteControllers() {
            if (this.mSelectedRoute.isGroup() == false) goto L21;
            List<RouteInfo> r3 = this.mSelectedRoute.getMemberRoutes();
            HashSet r4 = new HashSet();
            Iterator<RouteInfo> r5 = r3.iterator();
        L7:
            if (r5.hasNext() == false) goto L9;
            r4.add(r5.next().mUniqueId);
            goto L7
        L9:
            Iterator<Map.Entry<String, MediaRouteProvider.RouteController>> r6 = this.mRouteControllerMap.entrySet().iterator();
        L11:
            if (r6.hasNext() == false) goto L15;
            Map.Entry<String, MediaRouteProvider.RouteController> r7 = r6.next();
            if (r4.contains(r7.getKey()) == true) goto L11;
            MediaRouteProvider.RouteController r8 = r7.getValue();
            r8.onUnselect(0);
            r8.onRelease();
            r6.remove();
            goto L11
        L15:
            Iterator<RouteInfo> r9 = r3.iterator();
        L17:
            if (r9.hasNext() == false) goto L33;
            RouteInfo r10 = r9.next();
            if (this.mRouteControllerMap.containsKey(r10.mUniqueId) == true) goto L17;
            MediaRouteProvider.RouteController r11 = r10.getProviderInstance().onCreateRouteController(r10.mDescriptorId, this.mSelectedRoute.mDescriptorId);
            r11.onSelect();
            this.mRouteControllerMap.put(r10.mUniqueId, r11);
            goto L17
        L33:
            return;
        }

        void notifyTransfer(GlobalMediaRouter r9, RouteInfo r10, @Nullable MediaRouteProvider.RouteController r11, int r12, @Nullable RouteInfo r13, @Nullable Collection<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r14) {
            PrepareTransferNotifier r3 = this.mTransferNotifier;
            if (r3 == null) goto L5;
            r3.cancel();
            this.mTransferNotifier = null;
        L5:
            PrepareTransferNotifier r4 = new PrepareTransferNotifier(r9, r10, r11, r12, r13, r14);
            this.mTransferNotifier = r4;
            if (r4.mReason != 3) goto L16;
            OnPrepareTransferListener r15 = this.mOnPrepareTransferListener;
            if (r15 == null) goto L16;
            ListenableFuture<Void> r16 = r15.onPrepareTransfer(this.mSelectedRoute, r4.mToRoute);
            if (r16 != null) goto L14;
            this.mTransferNotifier.finishTransfer();
            return;
        L14:
            this.mTransferNotifier.setFuture(r16);
            return;
        L16:
            r4.finishTransfer();
        }

        @Override // androidx.mediarouter.media.SystemMediaRouteProvider.SyncCallback
        public void onSystemRouteSelectedByDescriptorId(@NonNull String r3) {
            this.mCallbackHandler.removeMessages(CallbackHandler.MSG_ROUTE_SELECTED);
            ProviderInfo r4 = findProviderInfo(this.mSystemProvider);
            if (r4 == null) goto L8;
            RouteInfo r5 = r4.findRouteByDescriptorId(r3);
            if (r5 == null) goto L9;
            r5.select();
            return;
        L9:
            return;
        }

        @Override // androidx.mediarouter.media.RegisteredMediaRouteProviderWatcher.Callback
        public void releaseProviderController(@NonNull RegisteredMediaRouteProvider r3, @NonNull MediaRouteProvider.RouteController r4) {
            if (this.mSelectedRouteController != r4) goto L6;
            selectRoute(chooseFallbackRoute(), 2);
            return;
        }

        void removeMemberFromDynamicGroup(@NonNull RouteInfo r4) {
            if ((this.mSelectedRouteController instanceof MediaRouteProvider.DynamicGroupRouteController) == false) goto L19;
            RouteInfo.DynamicGroupState r3 = getDynamicGroupState(r4);
            if (this.mSelectedRoute.getMemberRoutes().contains(r4) == false) goto L16;
            if (r3 == null) goto L16;
            if (r3.isUnselectable() == false) goto L16;
            if (this.mSelectedRoute.getMemberRoutes().size() > 1) goto L14;
            Log.w(MediaRouter.TAG, "Ignoring attempt to remove the last member route.");
            return;
        L14:
            ((MediaRouteProvider.DynamicGroupRouteController) this.mSelectedRouteController).onRemoveMemberRoute(r4.getDescriptorId());
            return;
        L16:
            Log.w(MediaRouter.TAG, "Ignoring attempt to remove a non-unselectable member route : " + r4);
            return;
        L19:
            throw new IllegalStateException("There is no currently selected dynamic group route.");
        }

        @Override // androidx.mediarouter.media.RegisteredMediaRouteProviderWatcher.Callback
        public void removeProvider(@NonNull MediaRouteProvider r3) {
            ProviderInfo r4 = findProviderInfo(r3);
            if (r4 == null) goto L9;
            r3.setCallback(null);
            r3.setDiscoveryRequest(null);
            updateProviderContents(r4, null);
            if (MediaRouter.DEBUG == false) goto L7;
            Log.d(MediaRouter.TAG, "Provider removed: " + r4);
        L7:
            this.mCallbackHandler.post(CallbackHandler.MSG_PROVIDER_REMOVED, r4);
            this.mProviders.remove(r4);
            return;
        }

        public void removeRemoteControlClient(Object r3) {
            int r4 = findRemoteControlClientRecord(r3);
            if (r4 < 0) goto L6;
            this.mRemoteControlClients.remove(r4).disconnect();
            return;
        }

        public void requestSetVolume(RouteInfo r3, int r4) {
            if (r3 != this.mSelectedRoute) goto L9;
            MediaRouteProvider.RouteController r5 = this.mSelectedRouteController;
            if (r5 == null) goto L9;
            r5.onSetVolume(r4);
            return;
        L9:
            if (this.mRouteControllerMap.isEmpty() == true) goto L14;
            MediaRouteProvider.RouteController r6 = this.mRouteControllerMap.get(r3.mUniqueId);
            if (r6 == null) goto L15;
            r6.onSetVolume(r4);
            return;
        L15:
            return;
        }

        public void requestUpdateVolume(RouteInfo r3, int r4) {
            if (r3 != this.mSelectedRoute) goto L9;
            MediaRouteProvider.RouteController r5 = this.mSelectedRouteController;
            if (r5 == null) goto L9;
            r5.onUpdateVolume(r4);
            return;
        L9:
            if (this.mRouteControllerMap.isEmpty() == true) goto L14;
            MediaRouteProvider.RouteController r6 = this.mRouteControllerMap.get(r3.mUniqueId);
            if (r6 == null) goto L15;
            r6.onUpdateVolume(r4);
            return;
        L15:
            return;
        }

        void reset() {
            if (this.mIsInitialized == true) goto L5;
            return;
        L5:
            this.mRegisteredProviderWatcher.stop();
            this.mActiveScanThrottlingHelper.reset();
            setMediaSessionCompat(null);
            Iterator<RemoteControlClientRecord> r3 = this.mRemoteControlClients.iterator();
        L7:
            if (r3.hasNext() == false) goto L9;
            r3.next().disconnect();
            goto L7
        L9:
            Iterator r4 = new ArrayList(this.mProviders).iterator();
        L11:
            if (r4.hasNext() == false) goto L13;
            removeProvider(((ProviderInfo) r4.next()).mProviderInstance);
            goto L11
        L13:
            this.mCallbackHandler.removeCallbacksAndMessages(null);
        }

        void selectRoute(@NonNull RouteInfo r3, int r4) {
            if (this.mRoutes.contains(r3) == true) goto L7;
            Log.w(MediaRouter.TAG, "Ignoring attempt to select removed route: " + r3);
            return;
        L7:
            if (r3.mEnabled == true) goto L11;
            Log.w(MediaRouter.TAG, "Ignoring attempt to select disabled route: " + r3);
            return;
        L11:
            if (Build.VERSION.SDK_INT < 30) goto L18;
            MediaRouteProvider r5 = r3.getProviderInstance();
            MediaRoute2Provider r6 = this.mMr2Provider;
            if (r5 != r6) goto L18;
            if (this.mSelectedRoute == r3) goto L18;
            r6.transferTo(r3.getDescriptorId());
            return;
        L18:
            selectRouteInternal(r3, r4);
        }

        void selectRouteInternal(@NonNull RouteInfo r12, int r13) {
            if (MediaRouter.sGlobal != null) goto L5;
        L8:
            StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
            StringBuilder r4 = new StringBuilder();
            int r5 = 3;
        L10:
            if (r5 >= r3.length) goto L13;
            StackTraceElement r6 = r3[r5];
            r4.append(r6.getClassName());
            r4.append(".");
            r4.append(r6.getMethodName());
            r4.append(":");
            r4.append(r6.getLineNumber());
            r4.append("  ");
            r5 = r5 + 1;
            goto L10
        L13:
            if (MediaRouter.sGlobal != null) goto L15;
            Log.w(MediaRouter.TAG, "setSelectedRouteInternal is called while sGlobal is null: pkgName=" + this.mApplicationContext.getPackageName() + ", callers=" + r4);
        L17:
            if (this.mSelectedRoute != r12) goto L20;
            return;
        L20:
            if (this.mRequestedRoute == null) goto L25;
            this.mRequestedRoute = null;
            MediaRouteProvider.RouteController r7 = this.mRequestedRouteController;
            if (r7 == null) goto L25;
            r7.onUnselect(3);
            this.mRequestedRouteController.onRelease();
            this.mRequestedRouteController = null;
        L25:
            if (isMediaTransferEnabled() == true) goto L27;
        L33:
            MediaRouteProvider.RouteController r8 = r12.getProviderInstance().onCreateRouteController(r12.mDescriptorId);
            if (r8 == null) goto L37;
            r8.onSelect();
        L37:
            if (MediaRouter.DEBUG == false) goto L40;
            Log.d(MediaRouter.TAG, "Route selected: " + r12);
        L40:
            if (this.mSelectedRoute != null) goto L43;
            this.mSelectedRoute = r12;
            this.mSelectedRouteController = r8;
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTE_SELECTED, new Pair(null, r12), r13);
            return;
        L43:
            notifyTransfer(this, r12, r8, r13, null, null);
            return;
        L27:
            if (r12.getProvider().supportsDynamicGroup() == false) goto L33;
            MediaRouteProvider.DynamicGroupRouteController r9 = r12.getProviderInstance().onCreateDynamicGroupRouteController(r12.mDescriptorId);
            if (r9 == null) goto L32;
            r9.setOnDynamicRoutesChangedListener(ContextCompat.getMainExecutor(this.mApplicationContext), this.mDynamicRoutesListener);
            this.mRequestedRoute = r12;
            this.mRequestedRouteController = r9;
            r9.onSelect();
            return;
        L32:
            Log.w(MediaRouter.TAG, "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + r12);
            goto L33
        L15:
            Log.w(MediaRouter.TAG, "Default route is selected while a BT route is available: pkgName=" + this.mApplicationContext.getPackageName() + ", callers=" + r4);
            goto L17
        L5:
            if (this.mBluetoothRoute == null) goto L17;
            if (r12.isDefault() == false) goto L17;
            goto L8
        }

        public void sendControlRequest(RouteInfo r3, Intent r4, ControlRequestCallback r5) {
            if (r3 != this.mSelectedRoute) goto L9;
            MediaRouteProvider.RouteController r6 = this.mSelectedRouteController;
            if (r6 == null) goto L9;
            if (r6.onControlRequest(r4, r5) == false) goto L9;
            return;
        L9:
            PrepareTransferNotifier r7 = this.mTransferNotifier;
            if (r7 != null) goto L12;
        L18:
            if (r5 == null) goto L21;
            r5.onError(null, null);
            return;
        L21:
            return;
        L12:
            if (r3 != r7.mToRoute) goto L18;
            MediaRouteProvider.RouteController r8 = r7.mToRouteController;
            if (r8 == null) goto L18;
            if (r8.onControlRequest(r4, r5) == false) goto L18;
        }

        public void setMediaSession(Object r3) {
            if (r3 == null) goto L4;
            MediaSessionRecord r4 = new MediaSessionRecord(this, r3);
        L5:
            setMediaSessionRecord(r4);
            return;
        L4:
            r4 = null;
            goto L5
        }

        public void setMediaSessionCompat(MediaSessionCompat r3) {
            this.mCompatSession = r3;
            if (r3 == null) goto L5;
            MediaSessionRecord r4 = new MediaSessionRecord(this, r3);
        L6:
            setMediaSessionRecord(r4);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @SuppressLint({"NewApi"})
        void setRouterParams(@Nullable MediaRouterParams r5) {
            MediaRouterParams r3 = this.mRouterParams;
            this.mRouterParams = r5;
            if (isMediaTransferEnabled() == true) goto L5;
            MediaRouteProvider r4 = this.mMr2Provider;
            if (r4 == null) goto L22;
            removeProvider(r4);
            this.mMr2Provider = null;
            this.mRegisteredProviderWatcher.rescan();
        L22:
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTER_PARAMS_CHANGED, r5);
            return;
        L5:
            if (this.mMr2Provider != null) goto L7;
            MediaRoute2Provider r6 = new MediaRoute2Provider(this.mApplicationContext, new Mr2ProviderCallback(this));
            this.mMr2Provider = r6;
            addProvider(r6);
            updateDiscoveryRequest();
            this.mRegisteredProviderWatcher.rescan();
        L7:
            boolean r7 = false;
            if (r3 != null) goto L10;
        L12:
            boolean r8 = false;
        L13:
            if (r5 != null) goto L15;
        L17:
            if (r8 == r7) goto L22;
            this.mMr2Provider.setDiscoveryRequestInternal(this.mDiscoveryRequestForMr2Provider);
            goto L22
        L15:
            if (r5.isTransferToLocalEnabled() == false) goto L17;
            r7 = true;
            goto L17
        L10:
            if (r3.isTransferToLocalEnabled() == false) goto L12;
            r8 = true;
            goto L13
        }

        void transferToRoute(@NonNull RouteInfo r3) {
            if ((this.mSelectedRouteController instanceof MediaRouteProvider.DynamicGroupRouteController) == false) goto L14;
            RouteInfo.DynamicGroupState r4 = getDynamicGroupState(r3);
            if (r4 != null) goto L7;
        L11:
            Log.w(MediaRouter.TAG, "Ignoring attempt to transfer to a non-transferable route.");
            return;
        L7:
            if (r4.isTransferable() == false) goto L11;
            ((MediaRouteProvider.DynamicGroupRouteController) this.mSelectedRouteController).onUpdateMemberRoutes(Collections.singletonList(r3.getDescriptorId()));
            return;
        L14:
            throw new IllegalStateException("There is no currently selected dynamic group route.");
        }

        public void updateDiscoveryRequest() {
            MediaRouteSelector.Builder r3 = new MediaRouteSelector.Builder();
            this.mActiveScanThrottlingHelper.reset();
            int r4 = this.mRouters.size();
            int r5 = 0;
            int r6 = 0;
            boolean r7 = false;
        L3:
            r4 = r4 - 1;
            if (r4 < 0) goto L26;
            MediaRouter r8 = this.mRouters.get(r4).get();
            if (r8 == null) goto L7;
            int r9 = r8.mCallbackRecords.size();
            r6 = r6 + r9;
            int r10 = 0;
        L9:
            if (r10 >= r9) goto L3;
            CallbackRecord r11 = r8.mCallbackRecords.get(r10);
            r3.addSelector(r11.mSelector);
            if ((r11.mFlags & 1) == 0) goto L13;
            boolean r12 = true;
        L14:
            this.mActiveScanThrottlingHelper.requestActiveScan(r12, r11.mTimestamp);
            if (r12 == false) goto L17;
            r7 = true;
        L17:
            int r13 = r11.mFlags;
            if ((r13 & 4) == 0) goto L23;
            if (this.mLowRam == true) goto L23;
            r7 = true;
        L23:
            if ((r13 & 8) == 0) goto L25;
            r7 = true;
        L25:
            r10 = r10 + 1;
            goto L9
        L13:
            r12 = false;
            goto L14
        L7:
            this.mRouters.remove(r4);
            goto L3
        L26:
            boolean r14 = this.mActiveScanThrottlingHelper.finalizeActiveScanAndScheduleSuppressActiveScanRunnable();
            this.mCallbackCount = r6;
            if (r7 == false) goto L29;
            MediaRouteSelector r15 = r3.build();
        L30:
            updateMr2ProviderDiscoveryRequest(r3.build(), r14);
            MediaRouteDiscoveryRequest r16 = this.mDiscoveryRequest;
            if (r16 == null) goto L38;
            if (r16.getSelector().equals(r15) == false) goto L38;
            if (this.mDiscoveryRequest.isActiveScan() != r14) goto L38;
            return;
        L38:
            if (r15.isEmpty() == false) goto L44;
            if (r14 == true) goto L44;
            if (this.mDiscoveryRequest == null) goto L72;
            this.mDiscoveryRequest = null;
        L46:
            if (MediaRouter.DEBUG == false) goto L48;
            Log.d(MediaRouter.TAG, "Updated discovery request: " + this.mDiscoveryRequest);
        L48:
            if (r7 == false) goto L53;
            if (r14 == true) goto L53;
            if (this.mLowRam == false) goto L53;
            Log.i(MediaRouter.TAG, "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
        L53:
            int r17 = this.mProviders.size();
        L54:
            if (r5 >= r17) goto L73;
            MediaRouteProvider r18 = this.mProviders.get(r5).mProviderInstance;
            if (r18 == this.mMr2Provider) goto L59;
            r18.setDiscoveryRequest(this.mDiscoveryRequest);
        L59:
            r5 = r5 + 1;
            goto L54
        L73:
            return;
        L72:
            return;
        L44:
            this.mDiscoveryRequest = new MediaRouteDiscoveryRequest(r15, r14);
            goto L46
        L29:
            r15 = MediaRouteSelector.EMPTY;
            goto L30
        }

        @SuppressLint({"NewApi"})
        void updatePlaybackInfoFromSelectedRoute() {
            RouteInfo r3 = this.mSelectedRoute;
            if (r3 == null) goto L27;
            this.mPlaybackInfo.volume = r3.getVolume();
            this.mPlaybackInfo.volumeMax = this.mSelectedRoute.getVolumeMax();
            this.mPlaybackInfo.volumeHandling = this.mSelectedRoute.getVolumeHandling();
            this.mPlaybackInfo.playbackStream = this.mSelectedRoute.getPlaybackStream();
            this.mPlaybackInfo.playbackType = this.mSelectedRoute.getPlaybackType();
            if (isMediaTransferEnabled() == true) goto L7;
        L9:
            this.mPlaybackInfo.volumeControlId = null;
        L10:
            int r4 = this.mRemoteControlClients.size();
            int r5 = 0;
            int r6 = 0;
        L11:
            if (r6 >= r4) goto L14;
            this.mRemoteControlClients.get(r6).updatePlaybackInfo();
            r6 = r6 + 1;
            goto L11
        L14:
            if (this.mMediaSession != null) goto L16;
            return;
        L16:
            if (this.mSelectedRoute != getDefaultRoute()) goto L18;
        L25:
            this.mMediaSession.clearVolumeHandling();
            return;
        L18:
            if (this.mSelectedRoute == getBluetoothRoute()) goto L25;
            RemoteControlClientCompat.PlaybackInfo r7 = this.mPlaybackInfo;
            if (r7.volumeHandling != 1) goto L23;
            r5 = 2;
        L23:
            this.mMediaSession.configureVolume(r5, r7.volumeMax, r7.volume, r7.volumeControlId);
            return;
        L7:
            if (this.mSelectedRoute.getProviderInstance() != this.mMr2Provider) goto L9;
            this.mPlaybackInfo.volumeControlId = MediaRoute2Provider.getSessionIdForRouteController(this.mSelectedRouteController);
            goto L10
        L27:
            MediaSessionRecord r8 = this.mMediaSession;
            if (r8 == null) goto L33;
            r8.clearVolumeHandling();
            return;
        }

        void updateProviderDescriptor(MediaRouteProvider r3, MediaRouteProviderDescriptor r4) {
            ProviderInfo r5 = findProviderInfo(r3);
            if (r5 == null) goto L6;
            updateProviderContents(r5, r4);
            return;
        }

        int updateRouteDescriptorAndNotify(RouteInfo r4, MediaRouteDescriptor r5) {
            int r6 = r4.maybeUpdateDescriptor(r5);
            if (r6 != 0) goto L5;
        L22:
            return r6;
        L5:
            if ((r6 & 1) == 0) goto L11;
            if (MediaRouter.DEBUG == false) goto L9;
            Log.d(MediaRouter.TAG, "Route changed: " + r4);
        L9:
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTE_CHANGED, r4);
        L11:
            if ((r6 & 2) == 0) goto L17;
            if (MediaRouter.DEBUG == false) goto L15;
            Log.d(MediaRouter.TAG, "Route volume changed: " + r4);
        L15:
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, r4);
        L17:
            if ((r6 & 4) == 0) goto L22;
            if (MediaRouter.DEBUG == false) goto L21;
            Log.d(MediaRouter.TAG, "Route presentation display changed: " + r4);
        L21:
            this.mCallbackHandler.post(CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, r4);
            goto L22
        }

        void updateSelectedRouteIfNeeded(boolean r6) {
            RouteInfo r3 = this.mDefaultRoute;
            if (r3 == null) goto L8;
            if (r3.isSelectable() == true) goto L8;
            Log.i(MediaRouter.TAG, "Clearing the default route because it is no longer selectable: " + this.mDefaultRoute);
            this.mDefaultRoute = null;
        L8:
            if (this.mDefaultRoute == null) goto L10;
        L19:
            RouteInfo r4 = this.mBluetoothRoute;
            if (r4 == null) goto L25;
            if (r4.isSelectable() == true) goto L25;
            Log.i(MediaRouter.TAG, "Clearing the bluetooth route because it is no longer selectable: " + this.mBluetoothRoute);
            this.mBluetoothRoute = null;
        L25:
            if (this.mBluetoothRoute == null) goto L27;
        L36:
            RouteInfo r5 = this.mSelectedRoute;
            if (r5 != null) goto L39;
        L44:
            Log.i(MediaRouter.TAG, "Unselecting the current route because it is no longer selectable: " + this.mSelectedRoute);
            selectRouteInternal(chooseFallbackRoute(), 0);
            return;
        L39:
            if (r5.isEnabled() == false) goto L44;
            if (r6 == false) goto L58;
            maybeUpdateMemberRouteControllers();
            updatePlaybackInfoFromSelectedRoute();
            return;
        L58:
            return;
        L27:
            if (this.mRoutes.isEmpty() == true) goto L36;
            Iterator<RouteInfo> r7 = this.mRoutes.iterator();
        L30:
            if (r7.hasNext() == false) goto L36;
            RouteInfo r8 = r7.next();
            if (isSystemLiveAudioOnlyRoute(r8) == false) goto L30;
            if (r8.isSelectable() == false) goto L30;
            this.mBluetoothRoute = r8;
            Log.i(MediaRouter.TAG, "Found bluetooth route: " + this.mBluetoothRoute);
            goto L36
        L10:
            if (this.mRoutes.isEmpty() == true) goto L19;
            Iterator<RouteInfo> r9 = this.mRoutes.iterator();
        L13:
            if (r9.hasNext() == false) goto L19;
            RouteInfo r10 = r9.next();
            if (isSystemDefaultRoute(r10) == false) goto L13;
            if (r10.isSelectable() == false) goto L13;
            this.mDefaultRoute = r10;
            Log.i(MediaRouter.TAG, "Found default route: " + this.mDefaultRoute);
            goto L19
        }
    }

    public interface OnPrepareTransferListener {
        @Nullable
        @MainThread
        ListenableFuture<Void> onPrepareTransfer(@NonNull RouteInfo r3, @NonNull RouteInfo r4);
    }

    static final class PrepareTransferNotifier {
        private static final long TRANSFER_TIMEOUT_MS = 15000;
        private boolean mCanceled;
        private boolean mFinished;
        private final RouteInfo mFromRoute;
        private ListenableFuture<Void> mFuture;

        @Nullable
        final List<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> mMemberRoutes;
        final int mReason;
        private final RouteInfo mRequestedRoute;
        private final WeakReference<GlobalMediaRouter> mRouter;
        final RouteInfo mToRoute;
        final MediaRouteProvider.RouteController mToRouteController;

        PrepareTransferNotifier(GlobalMediaRouter r3, RouteInfo r4, @Nullable MediaRouteProvider.RouteController r5, int r6, @Nullable RouteInfo r7, @Nullable Collection<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r8) {
            ArrayList r9 = null;
            this.mFuture = null;
            this.mFinished = false;
            this.mCanceled = false;
            this.mRouter = new WeakReference(r3);
            this.mToRoute = r4;
            this.mToRouteController = r5;
            this.mReason = r6;
            this.mFromRoute = r3.mSelectedRoute;
            this.mRequestedRoute = r7;
            if (r8 == null) goto L6;
            r9 = new ArrayList(r8);
        L6:
            this.mMemberRoutes = r9;
            r3.mCallbackHandler.postDelayed(new w0(this), 15000);
        }

        private void selectToRouteAndNotify() {
            GlobalMediaRouter r3 = this.mRouter.get();
            if (r3 == null) goto L14;
            RouteInfo r4 = this.mToRoute;
            r3.mSelectedRoute = r4;
            r3.mSelectedRouteController = this.mToRouteController;
            RouteInfo r5 = this.mRequestedRoute;
            if (r5 != null) goto L8;
            r3.mCallbackHandler.post(GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, new Pair(this.mFromRoute, r4), this.mReason);
        L9:
            r3.mRouteControllerMap.clear();
            r3.maybeUpdateMemberRouteControllers();
            r3.updatePlaybackInfoFromSelectedRoute();
            List<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r6 = this.mMemberRoutes;
            if (r6 == null) goto L13;
            r3.mSelectedRoute.updateDynamicDescriptors(r6);
            return;
        L13:
            return;
        L8:
            r3.mCallbackHandler.post(GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED, new Pair(r5, r4), this.mReason);
            goto L9
        }

        private void unselectFromRouteAndNotify() {
            GlobalMediaRouter r3 = this.mRouter.get();
            if (r3 == null) goto L20;
            RouteInfo r4 = r3.mSelectedRoute;
            RouteInfo r5 = this.mFromRoute;
            if (r4 != r5) goto L21;
            r3.mCallbackHandler.post(GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED, r5, this.mReason);
            MediaRouteProvider.RouteController r6 = r3.mSelectedRouteController;
            if (r6 == null) goto L11;
            r6.onUnselect(this.mReason);
            r3.mSelectedRouteController.onRelease();
        L11:
            if (r3.mRouteControllerMap.isEmpty() == true) goto L17;
            Iterator<MediaRouteProvider.RouteController> r7 = r3.mRouteControllerMap.values().iterator();
        L14:
            if (r7.hasNext() == false) goto L16;
            MediaRouteProvider.RouteController r8 = r7.next();
            r8.onUnselect(this.mReason);
            r8.onRelease();
            goto L14
        L16:
            r3.mRouteControllerMap.clear();
        L17:
            r3.mSelectedRouteController = null;
            return;
        L21:
            return;
        }

        void cancel() {
            if (this.mFinished == false) goto L5;
            return;
        L5:
            if (this.mCanceled == true) goto L13;
            this.mCanceled = true;
            MediaRouteProvider.RouteController r3 = this.mToRouteController;
            if (r3 == null) goto L12;
            r3.onUnselect(0);
            this.mToRouteController.onRelease();
            return;
        L12:
            return;
        }

        @MainThread
        void finishTransfer() {
            MediaRouter.checkCallingThread();
            if (this.mFinished == false) goto L5;
            return;
        L5:
            if (this.mCanceled == true) goto L21;
            GlobalMediaRouter r3 = this.mRouter.get();
            if (r3 != null) goto L10;
        L18:
            cancel();
            return;
        L10:
            if (r3.mTransferNotifier != this) goto L18;
            ListenableFuture<Void> r4 = this.mFuture;
            if (r4 != null) goto L14;
        L16:
            this.mFinished = true;
            r3.mTransferNotifier = null;
            unselectFromRouteAndNotify();
            selectToRouteAndNotify();
            return;
        L14:
            if (r4.isCancelled() == false) goto L16;
        }

        void setFuture(ListenableFuture<Void> r4) {
            GlobalMediaRouter r3 = this.mRouter.get();
            if (r3 != null) goto L5;
        L13:
            Log.w(MediaRouter.TAG, "Router is released. Cancel transfer");
            cancel();
            return;
        L5:
            if (r3.mTransferNotifier != this) goto L13;
            if (this.mFuture != null) goto L12;
            this.mFuture = r4;
            w0 r5 = new w0(this);
            final GlobalMediaRouter.CallbackHandler r6 = r3.mCallbackHandler;
            Objects.requireNonNull(r6);
            r4.addListener(r5, new x0(r6));
            return;
        L12:
            throw new IllegalStateException("future is already set");
        }
    }

    public static final class ProviderInfo {
        private MediaRouteProviderDescriptor mDescriptor;
        private final MediaRouteProvider.ProviderMetadata mMetadata;
        final MediaRouteProvider mProviderInstance;
        final List<RouteInfo> mRoutes;

        ProviderInfo(MediaRouteProvider r3) {
            this.mRoutes = new ArrayList();
            this.mProviderInstance = r3;
            this.mMetadata = r3.getMetadata();
        }

        RouteInfo findRouteByDescriptorId(String r4) {
            int r3 = this.mRoutes.size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L9;
            if (this.mRoutes.get(r5).mDescriptorId.equals(r4) == true) goto L7;
            r5 = r5 + 1;
            goto L3
        L7:
            return this.mRoutes.get(r5);
        L9:
            return null;
        }

        int findRouteIndexByDescriptorId(String r4) {
            int r3 = this.mRoutes.size();
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L8;
            if (this.mRoutes.get(r5).mDescriptorId.equals(r4) == true) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r5;
        L8:
            return -1;
        }

        @NonNull
        public ComponentName getComponentName() {
            return this.mMetadata.getComponentName();
        }

        @NonNull
        public String getPackageName() {
            return this.mMetadata.getPackageName();
        }

        @NonNull
        @MainThread
        public MediaRouteProvider getProviderInstance() {
            MediaRouter.checkCallingThread();
            return this.mProviderInstance;
        }

        @NonNull
        @MainThread
        public List<RouteInfo> getRoutes() {
            MediaRouter.checkCallingThread();
            return Collections.unmodifiableList(this.mRoutes);
        }

        boolean supportsDynamicGroup() {
            MediaRouteProviderDescriptor r3 = this.mDescriptor;
            if (r3 != null) goto L5;
            return false;
        L5:
            if (r3.supportsDynamicGroupRoute() == false) goto L10;
            return true;
        L10:
            return false;
        }

        @NonNull
        public String toString() {
            return "MediaRouter.RouteProviderInfo{ packageName=" + getPackageName() + " }";
        }

        boolean updateDescriptor(MediaRouteProviderDescriptor r3) {
            if (this.mDescriptor == r3) goto L6;
            this.mDescriptor = r3;
            return true;
        L6:
            return false;
        }
    }

    public static class RouteInfo {
        static final int CHANGE_GENERAL = 1;
        static final int CHANGE_PRESENTATION_DISPLAY = 4;
        static final int CHANGE_VOLUME = 2;
        public static final int CONNECTION_STATE_CONNECTED = 2;
        public static final int CONNECTION_STATE_CONNECTING = 1;
        public static final int CONNECTION_STATE_DISCONNECTED = 0;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final int DEVICE_TYPE_BLUETOOTH = 3;
        public static final int DEVICE_TYPE_SPEAKER = 2;
        public static final int DEVICE_TYPE_TV = 1;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final int DEVICE_TYPE_UNKNOWN = 0;
        public static final int PLAYBACK_TYPE_LOCAL = 0;
        public static final int PLAYBACK_TYPE_REMOTE = 1;
        public static final int PLAYBACK_VOLUME_FIXED = 0;
        public static final int PLAYBACK_VOLUME_VARIABLE = 1;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final int PRESENTATION_DISPLAY_ID_NONE = -1;
        static final String SYSTEM_MEDIA_ROUTE_PROVIDER_PACKAGE_NAME = "android";
        private boolean mCanDisconnect;
        private int mConnectionState;
        private final ArrayList<IntentFilter> mControlFilters;
        private String mDescription;
        MediaRouteDescriptor mDescriptor;
        final String mDescriptorId;
        private int mDeviceType;
        private Map<String, MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> mDynamicGroupDescriptors;
        boolean mEnabled;
        private Bundle mExtras;
        private Uri mIconUri;
        private List<RouteInfo> mMemberRoutes;
        private String mName;
        private int mPlaybackStream;
        private int mPlaybackType;
        private Display mPresentationDisplay;
        private int mPresentationDisplayId;
        private final ProviderInfo mProvider;
        private IntentSender mSettingsIntent;
        final String mUniqueId;
        private int mVolume;
        private int mVolumeHandling;
        private int mVolumeMax;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static final class DynamicGroupState {
            final MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor mDynamicDescriptor;

            DynamicGroupState(MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3) {
                this.mDynamicDescriptor = r3;
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY})
            public int getSelectionState() {
                MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3 = this.mDynamicDescriptor;
                if (r3 != null) goto L5;
                return 1;
            L5:
                return r3.getSelectionState();
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY})
            public boolean isGroupable() {
                MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3 = this.mDynamicDescriptor;
                if (r3 != null) goto L5;
                return false;
            L5:
                if (r3.isGroupable() == false) goto L10;
                return true;
            L10:
                return false;
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY})
            public boolean isTransferable() {
                MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3 = this.mDynamicDescriptor;
                if (r3 != null) goto L5;
                return false;
            L5:
                if (r3.isTransferable() == false) goto L10;
                return true;
            L10:
                return false;
            }

            @RestrictTo({RestrictTo.Scope.LIBRARY})
            public boolean isUnselectable() {
                MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3 = this.mDynamicDescriptor;
                if (r3 != null) goto L5;
                return true;
            L5:
                if (r3.isUnselectable() == true) goto L11;
                return false;
            L11:
                return true;
            }
        }

        RouteInfo(ProviderInfo r3, String r4, String r5) {
            this.mControlFilters = new ArrayList();
            this.mPresentationDisplayId = -1;
            this.mMemberRoutes = new ArrayList();
            this.mProvider = r3;
            this.mDescriptorId = r4;
            this.mUniqueId = r5;
        }

        private boolean isSameControlFilter(IntentFilter r7, IntentFilter r8) {
            if (r7 != r8) goto L6;
            return true;
        L6:
            if (r7 == null) goto L28;
            if (r8 == null) goto L28;
            int r3 = r7.countActions();
            if (r3 == r8.countActions()) goto L12;
            return false;
        L12:
            int r4 = 0;
        L13:
            if (r4 >= r3) goto L18;
            if (r7.getAction(r4).equals(r8.getAction(r4)) == false) goto L16;
            r4 = r4 + 1;
            goto L13
        L16:
            return false;
        L18:
            int r5 = r7.countCategories();
            if (r5 == r8.countCategories()) goto L21;
            return false;
        L21:
            int r6 = 0;
        L22:
            if (r6 >= r5) goto L27;
            if (r7.getCategory(r6).equals(r8.getCategory(r6)) == false) goto L25;
            r6 = r6 + 1;
            goto L22
        L25:
            return false;
        L27:
            return true;
        L28:
            return false;
        }

        private boolean isSameControlFilters(List<IntentFilter> r5, List<IntentFilter> r6) {
            if (r5 != r6) goto L6;
            return true;
        L6:
            if (r5 == null) goto L22;
            if (r6 == null) goto L22;
            ListIterator<IntentFilter> r7 = r5.listIterator();
            ListIterator<IntentFilter> r8 = r6.listIterator();
        L11:
            if (r7.hasNext() == false) goto L18;
            if (r8.hasNext() == false) goto L18;
            if (isSameControlFilter(r7.next(), r8.next()) == true) goto L11;
            return false;
        L18:
            if (r7.hasNext() == true) goto L22;
            if (r8.hasNext() == true) goto L22;
            return true;
        L22:
            return false;
        }

        private static boolean isSystemMediaRouteProvider(RouteInfo r3) {
            return TextUtils.equals(r3.getProviderInstance().getMetadata().getPackageName(), "android");
        }

        public boolean canDisconnect() {
            return this.mCanDisconnect;
        }

        RouteInfo findRouteByDynamicRouteDescriptor(MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3) {
            String r4 = r3.getRouteDescriptor().getId();
            return getProvider().findRouteByDescriptorId(r4);
        }

        public int getConnectionState() {
            return this.mConnectionState;
        }

        @NonNull
        public List<IntentFilter> getControlFilters() {
            return this.mControlFilters;
        }

        @Nullable
        public String getDescription() {
            return this.mDescription;
        }

        String getDescriptorId() {
            return this.mDescriptorId;
        }

        public int getDeviceType() {
            return this.mDeviceType;
        }

        @Nullable
        @MainThread
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public MediaRouteProvider.DynamicGroupRouteController getDynamicGroupController() {
            MediaRouter.checkCallingThread();
            MediaRouteProvider.RouteController r3 = MediaRouter.getGlobalRouter().mSelectedRouteController;
            if ((r3 instanceof MediaRouteProvider.DynamicGroupRouteController) == true) goto L5;
            return null;
        L5:
            return (MediaRouteProvider.DynamicGroupRouteController) r3;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public DynamicGroupState getDynamicGroupState(@NonNull RouteInfo r3) {
            if (r3 == null) goto L12;
            Map<String, MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r4 = this.mDynamicGroupDescriptors;
            if (r4 != null) goto L6;
            return null;
        L6:
            if (r4.containsKey(r3.mUniqueId) == true) goto L8;
            return null;
        L8:
            return new DynamicGroupState(this.mDynamicGroupDescriptors.get(r3.mUniqueId));
        L12:
            throw new NullPointerException("route must not be null");
        }

        @Nullable
        public Bundle getExtras() {
            return this.mExtras;
        }

        @Nullable
        public Uri getIconUri() {
            return this.mIconUri;
        }

        @NonNull
        public String getId() {
            return this.mUniqueId;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public List<RouteInfo> getMemberRoutes() {
            return Collections.unmodifiableList(this.mMemberRoutes);
        }

        @NonNull
        public String getName() {
            return this.mName;
        }

        public int getPlaybackStream() {
            return this.mPlaybackStream;
        }

        public int getPlaybackType() {
            return this.mPlaybackType;
        }

        @Nullable
        @MainThread
        public Display getPresentationDisplay() {
            MediaRouter.checkCallingThread();
            if (this.mPresentationDisplayId < 0) goto L8;
            if (this.mPresentationDisplay != null) goto L8;
            this.mPresentationDisplay = MediaRouter.getGlobalRouter().getDisplay(this.mPresentationDisplayId);
        L8:
            return this.mPresentationDisplay;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public int getPresentationDisplayId() {
            return this.mPresentationDisplayId;
        }

        @NonNull
        public ProviderInfo getProvider() {
            return this.mProvider;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public MediaRouteProvider getProviderInstance() {
            return this.mProvider.getProviderInstance();
        }

        @Nullable
        public IntentSender getSettingsIntent() {
            return this.mSettingsIntent;
        }

        public int getVolume() {
            return this.mVolume;
        }

        public int getVolumeHandling() {
            if (isGroup() == false) goto L9;
            if (MediaRouter.isGroupVolumeUxEnabled() == true) goto L9;
            return 0;
        L9:
            return this.mVolumeHandling;
        }

        public int getVolumeMax() {
            return this.mVolumeMax;
        }

        @MainThread
        public boolean isBluetooth() {
            MediaRouter.checkCallingThread();
            if (MediaRouter.getGlobalRouter().getBluetoothRoute() != this) goto L6;
            return true;
        L6:
            return false;
        }

        @Deprecated
        public boolean isConnecting() {
            if (this.mConnectionState != 1) goto L5;
            return true;
        L5:
            return false;
        }

        @MainThread
        public boolean isDefault() {
            MediaRouter.checkCallingThread();
            if (MediaRouter.getGlobalRouter().getDefaultRoute() != this) goto L6;
            return true;
        L6:
            return false;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public boolean isDefaultOrBluetooth() {
            if (isDefault() == false) goto L5;
        L16:
            return true;
        L5:
            if (this.mDeviceType == 3) goto L16;
            if (isSystemMediaRouteProvider(this) == true) goto L10;
            return false;
        L10:
            if (supportsControlCategory(MediaControlIntent.CATEGORY_LIVE_AUDIO) == true) goto L12;
            return false;
        L12:
            if (supportsControlCategory(MediaControlIntent.CATEGORY_LIVE_VIDEO) == true) goto L18;
            return true;
        L18:
            return false;
        }

        public boolean isDeviceSpeaker() {
            int r3 = Resources.getSystem().getIdentifier("default_audio_route_name", TypedValues.Custom.S_STRING, "android");
            if (isDefault() == true) goto L5;
            return false;
        L5:
            if (TextUtils.equals(Resources.getSystem().getText(r3), this.mName) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public boolean isEnabled() {
            return this.mEnabled;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public boolean isGroup() {
            if (getMemberRoutes().size() < 1) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isSelectable() {
            if (this.mDescriptor != null) goto L5;
            return false;
        L5:
            if (this.mEnabled == false) goto L10;
            return true;
        L10:
            return false;
        }

        @MainThread
        public boolean isSelected() {
            MediaRouter.checkCallingThread();
            if (MediaRouter.getGlobalRouter().getSelectedRoute() != this) goto L6;
            return true;
        L6:
            return false;
        }

        @MainThread
        public boolean matchesSelector(@NonNull MediaRouteSelector r3) {
            if (r3 == null) goto L6;
            MediaRouter.checkCallingThread();
            return r3.matchesControlFilters(this.mControlFilters);
        L6:
            throw new IllegalArgumentException("selector must not be null");
        }

        int maybeUpdateDescriptor(MediaRouteDescriptor r3) {
            if (this.mDescriptor != r3) goto L5;
            return 0;
        L5:
            return updateDescriptor(r3);
        }

        @MainThread
        public void requestSetVolume(int r4) {
            MediaRouter.checkCallingThread();
            MediaRouter.getGlobalRouter().requestSetVolume(this, Math.min(this.mVolumeMax, Math.max(0, r4)));
        }

        @MainThread
        public void requestUpdateVolume(int r3) {
            MediaRouter.checkCallingThread();
            if (r3 == 0) goto L6;
            MediaRouter.getGlobalRouter().requestUpdateVolume(this, r3);
            return;
        }

        @MainThread
        public void select() {
            MediaRouter.checkCallingThread();
            MediaRouter.getGlobalRouter().selectRoute(this, 3);
        }

        @MainThread
        public void sendControlRequest(@NonNull Intent r3, @Nullable ControlRequestCallback r4) {
            if (r3 == null) goto L6;
            MediaRouter.checkCallingThread();
            MediaRouter.getGlobalRouter().sendControlRequest(this, r3, r4);
            return;
        L6:
            throw new IllegalArgumentException("intent must not be null");
        }

        @MainThread
        public boolean supportsControlAction(@NonNull String r6, @NonNull String r7) {
            if (r6 == null) goto L17;
            if (r7 == null) goto L15;
            MediaRouter.checkCallingThread();
            int r3 = this.mControlFilters.size();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L13;
            IntentFilter r5 = this.mControlFilters.get(r4);
            if (r5.hasCategory(r6) == false) goto L12;
            if (r5.hasAction(r7) == false) goto L12;
            return true;
        L12:
            r4 = r4 + 1;
            goto L5
        L13:
            return false;
        L15:
            throw new IllegalArgumentException("action must not be null");
        L17:
            throw new IllegalArgumentException("category must not be null");
        }

        @MainThread
        public boolean supportsControlCategory(@NonNull String r5) {
            if (r5 == null) goto L12;
            MediaRouter.checkCallingThread();
            int r3 = this.mControlFilters.size();
            int r4 = 0;
        L4:
            if (r4 >= r3) goto L10;
            if (this.mControlFilters.get(r4).hasCategory(r5) == true) goto L7;
            r4 = r4 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        L12:
            throw new IllegalArgumentException("category must not be null");
        }

        @MainThread
        public boolean supportsControlRequest(@NonNull Intent r8) {
            if (r8 == null) goto L11;
            MediaRouter.checkCallingThread();
            ContentResolver r3 = MediaRouter.getGlobalRouter().getContentResolver();
            int r4 = this.mControlFilters.size();
            int r5 = 0;
        L4:
            if (r5 >= r4) goto L9;
            if (this.mControlFilters.get(r5).match(r3, r8, true, MediaRouter.TAG) >= 0) goto L7;
            r5 = r5 + 1;
            goto L4
        L7:
            return true;
        L9:
            return false;
        L11:
            throw new IllegalArgumentException("intent must not be null");
        }

        @NonNull
        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append("MediaRouter.RouteInfo{ uniqueId=");
            r3.append(this.mUniqueId);
            r3.append(", name=");
            r3.append(this.mName);
            r3.append(", description=");
            r3.append(this.mDescription);
            r3.append(", iconUri=");
            r3.append(this.mIconUri);
            r3.append(", enabled=");
            r3.append(this.mEnabled);
            r3.append(", connectionState=");
            r3.append(this.mConnectionState);
            r3.append(", canDisconnect=");
            r3.append(this.mCanDisconnect);
            r3.append(", playbackType=");
            r3.append(this.mPlaybackType);
            r3.append(", playbackStream=");
            r3.append(this.mPlaybackStream);
            r3.append(", deviceType=");
            r3.append(this.mDeviceType);
            r3.append(", volumeHandling=");
            r3.append(this.mVolumeHandling);
            r3.append(", volume=");
            r3.append(this.mVolume);
            r3.append(", volumeMax=");
            r3.append(this.mVolumeMax);
            r3.append(", presentationDisplayId=");
            r3.append(this.mPresentationDisplayId);
            r3.append(", extras=");
            r3.append(this.mExtras);
            r3.append(", settingsIntent=");
            r3.append(this.mSettingsIntent);
            r3.append(", providerPackageName=");
            r3.append(this.mProvider.getPackageName());
            if (isGroup() == false) goto L13;
            r3.append(", members=[");
            int r4 = this.mMemberRoutes.size();
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L12;
            if (r5 <= 0) goto L9;
            r3.append(", ");
        L9:
            if (this.mMemberRoutes.get(r5) == this) goto L11;
            r3.append(this.mMemberRoutes.get(r5).getId());
        L11:
            r5 = r5 + 1;
            goto L5
        L12:
            r3.append(']');
        L13:
            r3.append(" }");
            return r3.toString();
        }

        int updateDescriptor(MediaRouteDescriptor r8) {
            this.mDescriptor = r8;
            boolean r3 = false;
            if (r8 != null) goto L5;
            return 0;
        L5:
            if (ObjectsCompat.equals(this.mName, r8.getName()) == true) goto L7;
            this.mName = r8.getName();
            int r4 = 1;
        L9:
            if (ObjectsCompat.equals(this.mDescription, r8.getDescription()) == true) goto L12;
            this.mDescription = r8.getDescription();
            r4 = 1;
        L12:
            if (ObjectsCompat.equals(this.mIconUri, r8.getIconUri()) == true) goto L15;
            this.mIconUri = r8.getIconUri();
            r4 = 1;
        L15:
            if (this.mEnabled == r8.isEnabled()) goto L18;
            this.mEnabled = r8.isEnabled();
            r4 = 1;
        L18:
            if (this.mConnectionState == r8.getConnectionState()) goto L21;
            this.mConnectionState = r8.getConnectionState();
            r4 = 1;
        L21:
            if (isSameControlFilters(this.mControlFilters, r8.getControlFilters()) == true) goto L24;
            this.mControlFilters.clear();
            this.mControlFilters.addAll(r8.getControlFilters());
            r4 = 1;
        L24:
            if (this.mPlaybackType == r8.getPlaybackType()) goto L27;
            this.mPlaybackType = r8.getPlaybackType();
            r4 = 1;
        L27:
            if (this.mPlaybackStream == r8.getPlaybackStream()) goto L30;
            this.mPlaybackStream = r8.getPlaybackStream();
            r4 = 1;
        L30:
            if (this.mDeviceType == r8.getDeviceType()) goto L32;
            this.mDeviceType = r8.getDeviceType();
            r4 = 1;
        L32:
            int r5 = 3;
            if (this.mVolumeHandling == r8.getVolumeHandling()) goto L36;
            this.mVolumeHandling = r8.getVolumeHandling();
            r4 = 3;
        L36:
            if (this.mVolume == r8.getVolume()) goto L39;
            this.mVolume = r8.getVolume();
            r4 = 3;
        L39:
            if (this.mVolumeMax == r8.getVolumeMax()) goto L41;
            this.mVolumeMax = r8.getVolumeMax();
        L43:
            if (this.mPresentationDisplayId == r8.getPresentationDisplayId()) goto L46;
            this.mPresentationDisplayId = r8.getPresentationDisplayId();
            this.mPresentationDisplay = null;
            r5 = r5 | 5;
        L46:
            if (ObjectsCompat.equals(this.mExtras, r8.getExtras()) == true) goto L49;
            this.mExtras = r8.getExtras();
            r5 = r5 | 1;
        L49:
            if (ObjectsCompat.equals(this.mSettingsIntent, r8.getSettingsActivity()) == true) goto L52;
            this.mSettingsIntent = r8.getSettingsActivity();
            r5 = r5 | 1;
        L52:
            if (this.mCanDisconnect == r8.canDisconnectAndKeepPlaying()) goto L54;
            this.mCanDisconnect = r8.canDisconnectAndKeepPlaying();
            r5 = r5 | 5;
        L54:
            List<String> r9 = r8.getGroupMemberIds();
            ArrayList r6 = new ArrayList();
            if (r9.size() == this.mMemberRoutes.size()) goto L58;
            r3 = true;
        L58:
            if (r9.isEmpty() == true) goto L69;
            GlobalMediaRouter r7 = MediaRouter.getGlobalRouter();
            Iterator<String> r10 = r9.iterator();
        L61:
            if (r10.hasNext() == false) goto L69;
            RouteInfo r11 = r7.getRoute(r7.getUniqueId(getProvider(), r10.next()));
            if (r11 == null) goto L61;
            r6.add(r11);
            if (r3 == true) goto L61;
            if (this.mMemberRoutes.contains(r11) == true) goto L61;
            r3 = true;
        L69:
            if (r3 == false) goto L72;
            this.mMemberRoutes = r6;
            return r5 | 1;
        L72:
            return r5;
        L41:
            r5 = r4;
            goto L43
        L7:
            r4 = 0;
            goto L9
        }

        void updateDynamicDescriptors(Collection<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r5) {
            this.mMemberRoutes.clear();
            if (this.mDynamicGroupDescriptors != null) goto L5;
            this.mDynamicGroupDescriptors = new ArrayMap();
        L5:
            this.mDynamicGroupDescriptors.clear();
            Iterator<MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor> r6 = r5.iterator();
        L7:
            if (r6.hasNext() == false) goto L16;
            MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor r3 = r6.next();
            RouteInfo r4 = findRouteByDynamicRouteDescriptor(r3);
            if (r4 == null) goto L7;
            this.mDynamicGroupDescriptors.put(r4.mUniqueId, r3);
            if (r3.getSelectionState() == 2) goto L15;
            if (r3.getSelectionState() != 3) goto L7;
        L15:
            this.mMemberRoutes.add(r4);
            goto L7
        L16:
            MediaRouter.getGlobalRouter().mCallbackHandler.post(GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, this);
        }
    }

    static {
        Log.isLoggable(TAG, 3);
    }

    MediaRouter(Context r3) {
        this.mCallbackRecords = new ArrayList();
        this.mContext = r3;
    }

    static void checkCallingThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
    }

    private int findCallbackRecord(Callback r4) {
        int r3 = this.mCallbackRecords.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (this.mCallbackRecords.get(r5).mCallback == r4) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    static int getGlobalCallbackCount() {
        if (sGlobal != null) goto L7;
        return 0;
    L7:
        return getGlobalRouter().getCallbackCount();
    }

    static GlobalMediaRouter getGlobalRouter() {
        GlobalMediaRouter r3 = sGlobal;
        if (r3 != null) goto L6;
        return null;
    L6:
        r3.ensureInitialized();
        return sGlobal;
    }

    @NonNull
    @MainThread
    public static MediaRouter getInstance(@NonNull Context r3) {
        if (r3 == null) goto L9;
        checkCallingThread();
        if (sGlobal != null) goto L7;
        sGlobal = new GlobalMediaRouter(r3.getApplicationContext());
    L7:
        return sGlobal.getRouter(r3);
    L9:
        throw new IllegalArgumentException("context must not be null");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean isGroupVolumeUxEnabled() {
        if (sGlobal != null) goto L7;
        return false;
    L7:
        return getGlobalRouter().isGroupVolumeUxEnabled();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean isMediaTransferEnabled() {
        if (sGlobal != null) goto L7;
        return false;
    L7:
        return getGlobalRouter().isMediaTransferEnabled();
    }

    static boolean isTransferToLocalEnabled() {
        GlobalMediaRouter r3 = getGlobalRouter();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isTransferToLocalEnabled() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void resetGlobalRouter() {
        GlobalMediaRouter r3 = sGlobal;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.reset();
        sGlobal = null;
    }

    @MainThread
    public void addCallback(@NonNull MediaRouteSelector r3, @NonNull Callback r4) {
        addCallback(r3, r4, 0);
    }

    @MainThread
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void addMemberToDynamicGroup(@NonNull RouteInfo r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().addMemberToDynamicGroup(r3);
        return;
    L6:
        throw new NullPointerException("route must not be null");
    }

    @MainThread
    public void addProvider(@NonNull MediaRouteProvider r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().addProvider(r3);
        return;
    L6:
        throw new IllegalArgumentException("providerInstance must not be null");
    }

    @MainThread
    public void addRemoteControlClient(@NonNull Object r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().addRemoteControlClient(r3);
        return;
    L6:
        throw new IllegalArgumentException("remoteControlClient must not be null");
    }

    @Nullable
    @MainThread
    public RouteInfo getBluetoothRoute() {
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getBluetoothRoute();
    }

    @NonNull
    @MainThread
    public RouteInfo getDefaultRoute() {
        checkCallingThread();
        return getGlobalRouter().getDefaultRoute();
    }

    @Nullable
    public MediaSessionCompat.Token getMediaSessionToken() {
        GlobalMediaRouter r3 = sGlobal;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getMediaSessionToken();
    }

    @NonNull
    @MainThread
    public List<ProviderInfo> getProviders() {
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        if (r3 != null) goto L7;
        return Collections.EMPTY_LIST;
    L7:
        return r3.getProviders();
    }

    @Nullable
    @MainThread
    RouteInfo getRoute(String r3) {
        checkCallingThread();
        GlobalMediaRouter r4 = getGlobalRouter();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getRoute(r3);
    }

    @Nullable
    @MainThread
    public MediaRouterParams getRouterParams() {
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getRouterParams();
    }

    @NonNull
    @MainThread
    public List<RouteInfo> getRoutes() {
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        if (r3 != null) goto L7;
        return Collections.EMPTY_LIST;
    L7:
        return r3.getRoutes();
    }

    @NonNull
    @MainThread
    public RouteInfo getSelectedRoute() {
        checkCallingThread();
        return getGlobalRouter().getSelectedRoute();
    }

    @MainThread
    public boolean isRouteAvailable(@NonNull MediaRouteSelector r3, int r4) {
        if (r3 == null) goto L6;
        checkCallingThread();
        return getGlobalRouter().isRouteAvailable(r3, r4);
    L6:
        throw new IllegalArgumentException("selector must not be null");
    }

    @MainThread
    public void removeCallback(@NonNull Callback r3) {
        if (r3 == null) goto L8;
        checkCallingThread();
        int r4 = findCallbackRecord(r3);
        if (r4 < 0) goto L9;
        this.mCallbackRecords.remove(r4);
        getGlobalRouter().updateDiscoveryRequest();
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("callback must not be null");
    }

    @MainThread
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void removeMemberFromDynamicGroup(@NonNull RouteInfo r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().removeMemberFromDynamicGroup(r3);
        return;
    L6:
        throw new NullPointerException("route must not be null");
    }

    @MainThread
    public void removeProvider(@NonNull MediaRouteProvider r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().removeProvider(r3);
        return;
    L6:
        throw new IllegalArgumentException("providerInstance must not be null");
    }

    @MainThread
    public void removeRemoteControlClient(@NonNull Object r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().removeRemoteControlClient(r3);
        return;
    L6:
        throw new IllegalArgumentException("remoteControlClient must not be null");
    }

    @MainThread
    public void selectRoute(@NonNull RouteInfo r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().selectRoute(r3, 3);
        return;
    L6:
        throw new IllegalArgumentException("route must not be null");
    }

    @MainThread
    public void setMediaSession(@Nullable Object r3) {
        checkCallingThread();
        getGlobalRouter().setMediaSession(r3);
    }

    @MainThread
    public void setMediaSessionCompat(@Nullable MediaSessionCompat r3) {
        checkCallingThread();
        getGlobalRouter().setMediaSessionCompat(r3);
    }

    @MainThread
    public void setOnPrepareTransferListener(@Nullable OnPrepareTransferListener r3) {
        checkCallingThread();
        getGlobalRouter().mOnPrepareTransferListener = r3;
    }

    @MainThread
    public void setRouterParams(@Nullable MediaRouterParams r3) {
        checkCallingThread();
        getGlobalRouter().setRouterParams(r3);
    }

    @MainThread
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void transferToRoute(@NonNull RouteInfo r3) {
        if (r3 == null) goto L6;
        checkCallingThread();
        getGlobalRouter().transferToRoute(r3);
        return;
    L6:
        throw new NullPointerException("route must not be null");
    }

    @MainThread
    public void unselect(int r4) {
        if (r4 < 0) goto L10;
        if (r4 > 3) goto L10;
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        RouteInfo r5 = r3.chooseFallbackRoute();
        if (r3.getSelectedRoute() == r5) goto L11;
        r3.selectRoute(r5, r4);
        return;
    L11:
        return;
    L10:
        throw new IllegalArgumentException("Unsupported reason to unselect route");
    }

    @NonNull
    @MainThread
    public RouteInfo updateSelectedRoute(@NonNull MediaRouteSelector r4) {
        if (r4 == null) goto L11;
        checkCallingThread();
        GlobalMediaRouter r3 = getGlobalRouter();
        RouteInfo r5 = r3.getSelectedRoute();
        if (r5.isDefaultOrBluetooth() == false) goto L6;
    L9:
        return r5;
    L6:
        if (r5.matchesSelector(r4) == true) goto L9;
        RouteInfo r6 = r3.chooseFallbackRoute();
        r3.selectRoute(r6, 3);
        return r6;
    L11:
        throw new IllegalArgumentException("selector must not be null");
    }

    @MainThread
    public void addCallback(@NonNull MediaRouteSelector r5, @NonNull Callback r6, int r7) {
        if (r5 == null) goto L25;
        if (r6 == null) goto L23;
        checkCallingThread();
        int r3 = findCallbackRecord(r6);
        if (r3 >= 0) goto L7;
        CallbackRecord r4 = new CallbackRecord(this, r6);
        this.mCallbackRecords.add(r4);
    L8:
        boolean r8 = true;
        if (r7 == r4.mFlags) goto L11;
        r4.mFlags = r7;
        boolean r9 = true;
    L12:
        long r10 = SystemClock.elapsedRealtime();
        if ((r7 & 1) == 0) goto L15;
        r9 = true;
    L15:
        r4.mTimestamp = r10;
        if (r4.mSelector.contains(r5) == true) goto L18;
        r4.mSelector = new MediaRouteSelector.Builder(r4.mSelector).addSelector(r5).build();
    L19:
        if (r8 == false) goto L26;
        getGlobalRouter().updateDiscoveryRequest();
        return;
    L26:
        return;
    L18:
        r8 = r9;
        goto L19
    L11:
        r9 = false;
        goto L12
    L7:
        r4 = this.mCallbackRecords.get(r3);
        goto L8
    L23:
        throw new IllegalArgumentException("callback must not be null");
    L25:
        throw new IllegalArgumentException("selector must not be null");
    }
}
