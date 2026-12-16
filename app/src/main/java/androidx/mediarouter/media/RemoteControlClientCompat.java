package androidx.mediarouter.media;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class RemoteControlClientCompat {
    protected final Context mContext;
    protected final Object mRcc;
    protected VolumeCallback mVolumeCallback;

    @RequiresApi(16)
    static class JellybeanImpl extends RemoteControlClientCompat {
        private boolean mRegistered;
        private final Object mRouterObj;
        private final Object mUserRouteCategoryObj;
        private final Object mUserRouteObj;

        private static final class VolumeCallbackWrapper implements MediaRouterJellybean.VolumeCallback {
            private final WeakReference<JellybeanImpl> mImplWeak;

            public VolumeCallbackWrapper(JellybeanImpl r3) {
                this.mImplWeak = new WeakReference(r3);
            }

            @Override // androidx.mediarouter.media.MediaRouterJellybean.VolumeCallback
            public void onVolumeSetRequest(@NonNull Object r3, int r4) {
                JellybeanImpl r5 = this.mImplWeak.get();
                if (r5 == null) goto L8;
                VolumeCallback r6 = r5.mVolumeCallback;
                if (r6 == null) goto L9;
                r6.onVolumeSetRequest(r4);
                return;
            L9:
                return;
            }

            @Override // androidx.mediarouter.media.MediaRouterJellybean.VolumeCallback
            public void onVolumeUpdateRequest(@NonNull Object r3, int r4) {
                JellybeanImpl r5 = this.mImplWeak.get();
                if (r5 == null) goto L8;
                VolumeCallback r6 = r5.mVolumeCallback;
                if (r6 == null) goto L9;
                r6.onVolumeUpdateRequest(r4);
                return;
            L9:
                return;
            }
        }

        public JellybeanImpl(Context r3, Object r4) {
            super(r3, r4);
            Object r5 = MediaRouterJellybean.getMediaRouter(r3);
            this.mRouterObj = r5;
            Object r6 = MediaRouterJellybean.createRouteCategory(r5, "", false);
            this.mUserRouteCategoryObj = r6;
            this.mUserRouteObj = MediaRouterJellybean.createUserRoute(r5, r6);
        }

        @Override // androidx.mediarouter.media.RemoteControlClientCompat
        public void setPlaybackInfo(PlaybackInfo r3) {
            MediaRouterJellybean.UserRouteInfo.setVolume(this.mUserRouteObj, r3.volume);
            MediaRouterJellybean.UserRouteInfo.setVolumeMax(this.mUserRouteObj, r3.volumeMax);
            MediaRouterJellybean.UserRouteInfo.setVolumeHandling(this.mUserRouteObj, r3.volumeHandling);
            MediaRouterJellybean.UserRouteInfo.setPlaybackStream(this.mUserRouteObj, r3.playbackStream);
            MediaRouterJellybean.UserRouteInfo.setPlaybackType(this.mUserRouteObj, r3.playbackType);
            if (this.mRegistered == true) goto L6;
            this.mRegistered = true;
            MediaRouterJellybean.UserRouteInfo.setVolumeCallback(this.mUserRouteObj, MediaRouterJellybean.createVolumeCallback(new VolumeCallbackWrapper(this)));
            MediaRouterJellybean.UserRouteInfo.setRemoteControlClient(this.mUserRouteObj, this.mRcc);
            return;
        }
    }

    static class LegacyImpl extends RemoteControlClientCompat {
        public LegacyImpl(Context r3, Object r4) {
            super(r3, r4);
        }
    }

    public static final class PlaybackInfo {
        public int playbackStream;
        public int playbackType;
        public int volume;

        @Nullable
        public String volumeControlId;
        public int volumeHandling;
        public int volumeMax;

        public PlaybackInfo() {
            this.volumeHandling = 0;
            this.playbackStream = 3;
            this.playbackType = 1;
        }
    }

    public interface VolumeCallback {
        void onVolumeSetRequest(int r3);

        void onVolumeUpdateRequest(int r3);
    }

    protected RemoteControlClientCompat(Context r3, Object r4) {
        this.mContext = r3;
        this.mRcc = r4;
    }

    public static RemoteControlClientCompat obtain(Context r3, Object r4) {
        return new JellybeanImpl(r3, r4);
    }

    public Object getRemoteControlClient() {
        return this.mRcc;
    }

    public void setPlaybackInfo(PlaybackInfo r3) {
    }

    public void setVolumeCallback(VolumeCallback r3) {
        this.mVolumeCallback = r3;
    }
}
