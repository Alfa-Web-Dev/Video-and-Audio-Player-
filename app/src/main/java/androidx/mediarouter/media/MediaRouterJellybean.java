package androidx.mediarouter.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.RemoteControlClient;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(16)
final class MediaRouterJellybean {
    public static final int ALL_ROUTE_TYPES = 8388611;
    public static final int DEVICE_OUT_BLUETOOTH = 896;
    public static final int ROUTE_TYPE_LIVE_AUDIO = 1;
    public static final int ROUTE_TYPE_LIVE_VIDEO = 2;
    public static final int ROUTE_TYPE_USER = 8388608;
    private static final String TAG = "MediaRouterJellybean";

    public interface Callback {
        void onRouteAdded(@NonNull Object r3);

        void onRouteChanged(@NonNull Object r3);

        void onRouteGrouped(@NonNull Object r3, @NonNull Object r4, int r5);

        void onRouteRemoved(@NonNull Object r3);

        void onRouteSelected(int r3, @NonNull Object r4);

        void onRouteUngrouped(@NonNull Object r3, @NonNull Object r4);

        void onRouteUnselected(int r3, @NonNull Object r4);

        void onRouteVolumeChanged(@NonNull Object r3);
    }

    static class CallbackProxy<T extends Callback> extends android.media.MediaRouter.Callback {
        protected final T mCallback;

        CallbackProxy(T r3) {
            this.mCallback = r3;
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteAdded(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            this.mCallback.onRouteAdded(r4);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteChanged(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            this.mCallback.onRouteChanged(r4);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteGrouped(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4, android.media.MediaRouter.RouteGroup r5, int r6) {
            this.mCallback.onRouteGrouped(r4, r5, r6);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteRemoved(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            this.mCallback.onRouteRemoved(r4);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteSelected(android.media.MediaRouter r3, int r4, android.media.MediaRouter.RouteInfo r5) {
            this.mCallback.onRouteSelected(r4, r5);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteUngrouped(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4, android.media.MediaRouter.RouteGroup r5) {
            this.mCallback.onRouteUngrouped(r4, r5);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteUnselected(android.media.MediaRouter r3, int r4, android.media.MediaRouter.RouteInfo r5) {
            this.mCallback.onRouteUnselected(r4, r5);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRouteVolumeChanged(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            this.mCallback.onRouteVolumeChanged(r4);
        }
    }

    public static final class GetDefaultRouteWorkaround {
        private Method mGetSystemAudioRouteMethod;

        GetDefaultRouteWorkaround() {
            throw new UnsupportedOperationException();
        }

        @NonNull
        @SuppressLint({"BanUncheckedReflection"})
        public Object getDefaultRoute(@NonNull Object r3) {
            android.media.MediaRouter r4 = (android.media.MediaRouter) r3;
            Method r5 = this.mGetSystemAudioRouteMethod;
            if (r5 == null) goto L8;
            return r5.invoke(r4, null);
        L8:
            return r4.getRouteAt(0);
        }
    }

    public static final class RouteCategory {
        private RouteCategory() {
        }

        @Nullable
        public static CharSequence getName(@NonNull Object r3, @NonNull Context r4) {
            return ((android.media.MediaRouter.RouteCategory) r3).getName(r4);
        }

        @NonNull
        public static List getRoutes(@NonNull Object r3) {
            ArrayList r4 = new ArrayList();
            ((android.media.MediaRouter.RouteCategory) r3).getRoutes(r4);
            return r4;
        }

        public static int getSupportedTypes(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteCategory) r3).getSupportedTypes();
        }

        public static boolean isGroupable(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteCategory) r3).isGroupable();
        }
    }

    public static final class RouteGroup {
        private RouteGroup() {
        }

        @NonNull
        public static List getGroupedRoutes(@NonNull Object r4) {
            android.media.MediaRouter.RouteGroup r5 = (android.media.MediaRouter.RouteGroup) r4;
            int r3 = r5.getRouteCount();
            ArrayList r6 = new ArrayList(r3);
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L5;
            r6.add(r5.getRouteAt(r7));
            r7 = r7 + 1;
            goto L3
        L5:
            return r6;
        }
    }

    public static final class RouteInfo {
        private RouteInfo() {
        }

        @Nullable
        public static Object getCategory(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getCategory();
        }

        @Nullable
        public static Object getGroup(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getGroup();
        }

        @Nullable
        public static Drawable getIconDrawable(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getIconDrawable();
        }

        @NonNull
        public static CharSequence getName(@NonNull Object r3, @NonNull Context r4) {
            return ((android.media.MediaRouter.RouteInfo) r3).getName(r4);
        }

        public static int getPlaybackStream(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getPlaybackStream();
        }

        public static int getPlaybackType(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getPlaybackType();
        }

        @NonNull
        public static CharSequence getStatus(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getStatus();
        }

        public static int getSupportedTypes(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getSupportedTypes();
        }

        @Nullable
        public static Object getTag(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getTag();
        }

        public static int getVolume(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getVolume();
        }

        public static int getVolumeHandling(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getVolumeHandling();
        }

        public static int getVolumeMax(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getVolumeMax();
        }

        public static boolean isGroup(@NonNull Object r3) {
            return r3 instanceof android.media.MediaRouter.RouteGroup;
        }

        public static void requestSetVolume(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.RouteInfo) r3).requestSetVolume(r4);
        }

        public static void requestUpdateVolume(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.RouteInfo) r3).requestUpdateVolume(r4);
        }

        public static void setTag(@NonNull Object r3, @Nullable Object r4) {
            ((android.media.MediaRouter.RouteInfo) r3).setTag(r4);
        }
    }

    public static final class SelectRouteWorkaround {
        private Method mSelectRouteIntMethod;

        SelectRouteWorkaround() {
            throw new UnsupportedOperationException();
        }

        @SuppressLint({"BanUncheckedReflection"})
        public void selectRoute(@NonNull Object r5, int r6, @NonNull Object r7) {
            android.media.MediaRouter r8 = (android.media.MediaRouter) r5;
            android.media.MediaRouter.RouteInfo r9 = (android.media.MediaRouter.RouteInfo) r7;
            if ((r9.getSupportedTypes() & 8388608) != 0) goto L15;
            Method r3 = this.mSelectRouteIntMethod;
            if (r3 != null) goto L17;
            Log.w(MediaRouterJellybean.TAG, "Cannot programmatically select non-user route because the platform is missing the selectRouteInt() method.  Media routing may not work.");
            goto L15
        L17:
            r3.invoke(r8, new Object[]{Integer.valueOf(r6), r9});     // Catch: InvocationTargetException -> L8 IllegalAccessException -> L10
            return;
        L10:
            e = move-exception;
            Log.w(MediaRouterJellybean.TAG, "Cannot programmatically select non-user route.  Media routing may not work.", e);
        L8:
            e = move-exception;
            Log.w(MediaRouterJellybean.TAG, "Cannot programmatically select non-user route.  Media routing may not work.", e);
        L15:
            r8.selectRoute(r6, r9);
        }
    }

    public static final class UserRouteInfo {
        private UserRouteInfo() {
        }

        public static void setIconDrawable(@NonNull Object r3, @Nullable Drawable r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setIconDrawable(r4);
        }

        public static void setName(@NonNull Object r3, @NonNull CharSequence r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setName(r4);
        }

        public static void setPlaybackStream(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setPlaybackStream(r4);
        }

        public static void setPlaybackType(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setPlaybackType(r4);
        }

        public static void setRemoteControlClient(@NonNull Object r3, @Nullable Object r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setRemoteControlClient((RemoteControlClient) r4);
        }

        public static void setStatus(@NonNull Object r3, @NonNull CharSequence r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setStatus(r4);
        }

        public static void setVolume(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setVolume(r4);
        }

        public static void setVolumeCallback(@NonNull Object r3, @NonNull Object r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setVolumeCallback((android.media.MediaRouter.VolumeCallback) r4);
        }

        public static void setVolumeHandling(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setVolumeHandling(r4);
        }

        public static void setVolumeMax(@NonNull Object r3, int r4) {
            ((android.media.MediaRouter.UserRouteInfo) r3).setVolumeMax(r4);
        }
    }

    public interface VolumeCallback {
        void onVolumeSetRequest(@NonNull Object r3, int r4);

        void onVolumeUpdateRequest(@NonNull Object r3, int r4);
    }

    static class VolumeCallbackProxy<T extends VolumeCallback> extends android.media.MediaRouter.VolumeCallback {
        protected final T mCallback;

        VolumeCallbackProxy(T r3) {
            this.mCallback = r3;
        }

        @Override // android.media.MediaRouter.VolumeCallback
        public void onVolumeSetRequest(android.media.MediaRouter.RouteInfo r3, int r4) {
            this.mCallback.onVolumeSetRequest(r3, r4);
        }

        @Override // android.media.MediaRouter.VolumeCallback
        public void onVolumeUpdateRequest(android.media.MediaRouter.RouteInfo r3, int r4) {
            this.mCallback.onVolumeUpdateRequest(r3, r4);
        }
    }

    private MediaRouterJellybean() {
    }

    public static void addCallback(Object r3, int r4, Object r5) {
        ((android.media.MediaRouter) r3).addCallback(r4, (android.media.MediaRouter.Callback) r5);
    }

    public static void addUserRoute(Object r3, Object r4) {
        ((android.media.MediaRouter) r3).addUserRoute((android.media.MediaRouter.UserRouteInfo) r4);
    }

    public static Object createCallback(Callback r3) {
        return new CallbackProxy(r3);
    }

    public static Object createRouteCategory(Object r3, String r4, boolean r5) {
        return ((android.media.MediaRouter) r3).createRouteCategory(r4, r5);
    }

    public static Object createUserRoute(Object r3, Object r4) {
        return ((android.media.MediaRouter) r3).createUserRoute((android.media.MediaRouter.RouteCategory) r4);
    }

    public static Object createVolumeCallback(VolumeCallback r3) {
        return new VolumeCallbackProxy(r3);
    }

    public static List getCategories(Object r4) {
        android.media.MediaRouter r5 = (android.media.MediaRouter) r4;
        int r3 = r5.getCategoryCount();
        ArrayList r6 = new ArrayList(r3);
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        r6.add(r5.getCategoryAt(r7));
        r7 = r7 + 1;
        goto L3
    L5:
        return r6;
    }

    public static Object getMediaRouter(Context r3) {
        return r3.getSystemService("media_router");
    }

    public static List getRoutes(Object r4) {
        android.media.MediaRouter r5 = (android.media.MediaRouter) r4;
        int r3 = r5.getRouteCount();
        ArrayList r6 = new ArrayList(r3);
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        r6.add(r5.getRouteAt(r7));
        r7 = r7 + 1;
        goto L3
    L5:
        return r6;
    }

    public static Object getSelectedRoute(Object r3, int r4) {
        return ((android.media.MediaRouter) r3).getSelectedRoute(r4);
    }

    public static void removeCallback(Object r3, Object r4) {
        ((android.media.MediaRouter) r3).removeCallback((android.media.MediaRouter.Callback) r4);
    }

    public static void removeUserRoute(Object r3, Object r4) {
        ((android.media.MediaRouter) r3).removeUserRoute((android.media.MediaRouter.UserRouteInfo) r4);     // Catch: IllegalArgumentException -> L4
        return;
    L4:
        e = move-exception;
        Log.w(TAG, "Failed to remove user route", e);
    }

    public static void selectRoute(Object r3, int r4, Object r5) {
        ((android.media.MediaRouter) r3).selectRoute(r4, (android.media.MediaRouter.RouteInfo) r5);
    }
}
