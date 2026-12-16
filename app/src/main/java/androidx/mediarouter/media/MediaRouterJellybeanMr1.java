package androidx.mediarouter.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(17)
final class MediaRouterJellybeanMr1 {
    private static final String TAG = "MediaRouterJellybeanMr1";

    public static final class ActiveScanWorkaround implements Runnable {
        private static final int WIFI_DISPLAY_SCAN_INTERVAL = 15000;
        private boolean mActivelyScanningWifiDisplays;
        private final DisplayManager mDisplayManager;
        private final Handler mHandler;
        private Method mScanWifiDisplaysMethod;

        ActiveScanWorkaround(@NonNull Context r3, @NonNull Handler r4) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Runnable
        @SuppressLint({"BanUncheckedReflection"})
        public void run() {
            if (this.mActivelyScanningWifiDisplays == false) goto L16;
            this.mScanWifiDisplaysMethod.invoke(this.mDisplayManager, null);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
        L12:
            this.mHandler.postDelayed(this, 15000);
            return;
        L8:
            e = move-exception;
            Log.w(MediaRouterJellybeanMr1.TAG, "Cannot scan for wifi displays.", e);
        L6:
            e = move-exception;
            Log.w(MediaRouterJellybeanMr1.TAG, "Cannot scan for wifi displays.", e);
            goto L12
        }

        public void setActiveScanRouteTypes(int r3) {
            if ((r3 & 2) == 0) goto L13;
            if (this.mActivelyScanningWifiDisplays == false) goto L7;
            return;
        L7:
            if (this.mScanWifiDisplaysMethod == null) goto L10;
            this.mActivelyScanningWifiDisplays = true;
            this.mHandler.post(this);
            return;
        L10:
            Log.w(MediaRouterJellybeanMr1.TAG, "Cannot scan for wifi displays because the DisplayManager.scanWifiDisplays() method is not available on this device.");
            return;
        L13:
            if (this.mActivelyScanningWifiDisplays == false) goto L17;
            this.mActivelyScanningWifiDisplays = false;
            this.mHandler.removeCallbacks(this);
            return;
        }
    }

    public interface Callback extends MediaRouterJellybean.Callback {
        void onRoutePresentationDisplayChanged(@NonNull Object r3);
    }

    static class CallbackProxy<T extends Callback> extends MediaRouterJellybean.CallbackProxy<T> {
        CallbackProxy(T r3) {
            super(r3);
        }

        @Override // android.media.MediaRouter.Callback
        public void onRoutePresentationDisplayChanged(android.media.MediaRouter r3, android.media.MediaRouter.RouteInfo r4) {
            ((Callback) this.mCallback).onRoutePresentationDisplayChanged(r4);
        }
    }

    public static final class IsConnectingWorkaround {
        private Method mGetStatusCodeMethod;
        private int mStatusConnecting;

        IsConnectingWorkaround() {
            throw new UnsupportedOperationException();
        }

        @SuppressLint({"BanUncheckedReflection"})
        public boolean isConnecting(@NonNull Object r4) {
            android.media.MediaRouter.RouteInfo r5 = (android.media.MediaRouter.RouteInfo) r4;
            Method r3 = this.mGetStatusCodeMethod;
            if (r3 != null) goto L11;
        L9:
            return false;
        L11:
            if (((Integer) r3.invoke(r5, null)).intValue() != this.mStatusConnecting) goto L9;
            return true;
        }
    }

    public static final class RouteInfo {
        private RouteInfo() {
        }

        @Nullable
        public static Display getPresentationDisplay(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).getPresentationDisplay();
        L4:
            e = move-exception;
            Log.w(MediaRouterJellybeanMr1.TAG, "Cannot get presentation display for the route.", e);
            return null;
        }

        public static boolean isEnabled(@NonNull Object r3) {
            return ((android.media.MediaRouter.RouteInfo) r3).isEnabled();
        }
    }

    private MediaRouterJellybeanMr1() {
    }

    public static Object createCallback(Callback r3) {
        return new CallbackProxy(r3);
    }
}
