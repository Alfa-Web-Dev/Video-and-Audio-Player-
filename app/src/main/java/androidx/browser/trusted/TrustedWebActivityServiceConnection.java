package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class TrustedWebActivityServiceConnection {
    private static final String KEY_ACTIVE_NOTIFICATIONS = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";
    private static final String KEY_CHANNEL_NAME = "android.support.customtabs.trusted.CHANNEL_NAME";
    private static final String KEY_NOTIFICATION = "android.support.customtabs.trusted.NOTIFICATION";
    private static final String KEY_NOTIFICATION_SUCCESS = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";
    private static final String KEY_PLATFORM_ID = "android.support.customtabs.trusted.PLATFORM_ID";
    private static final String KEY_PLATFORM_TAG = "android.support.customtabs.trusted.PLATFORM_TAG";
    private final ComponentName mComponentName;
    private final ITrustedWebActivityService mService;

    static class ActiveNotificationsArgs {
        public final Parcelable[] notifications;

        ActiveNotificationsArgs(Parcelable[] r3) {
            this.notifications = r3;
        }

        public static ActiveNotificationsArgs fromBundle(Bundle r3) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS);
            return new ActiveNotificationsArgs(r3.getParcelableArray(TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS));
        }

        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putParcelableArray(TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS, this.notifications);
            return r3;
        }
    }

    static class CancelNotificationArgs {
        public final int platformId;
        public final String platformTag;

        CancelNotificationArgs(String r3, int r4) {
            this.platformTag = r3;
            this.platformId = r4;
        }

        public static CancelNotificationArgs fromBundle(Bundle r3) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG);
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_PLATFORM_ID);
            return new CancelNotificationArgs(r3.getString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG), r3.getInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID));
        }

        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG, this.platformTag);
            r3.putInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID, this.platformId);
            return r3;
        }
    }

    static class NotificationsEnabledArgs {
        public final String channelName;

        NotificationsEnabledArgs(String r3) {
            this.channelName = r3;
        }

        public static NotificationsEnabledArgs fromBundle(Bundle r3) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME);
            return new NotificationsEnabledArgs(r3.getString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME));
        }

        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME, this.channelName);
            return r3;
        }
    }

    static class NotifyNotificationArgs {
        public final String channelName;
        public final Notification notification;
        public final int platformId;
        public final String platformTag;

        NotifyNotificationArgs(String r3, int r4, Notification r5, String r6) {
            this.platformTag = r3;
            this.platformId = r4;
            this.notification = r5;
            this.channelName = r6;
        }

        public static NotifyNotificationArgs fromBundle(Bundle r5) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_PLATFORM_ID);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_NOTIFICATION);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME);
            return new NotifyNotificationArgs(r5.getString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG), r5.getInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID), (Notification) r5.getParcelable(TrustedWebActivityServiceConnection.KEY_NOTIFICATION), r5.getString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME));
        }

        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG, this.platformTag);
            r3.putInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID, this.platformId);
            r3.putParcelable(TrustedWebActivityServiceConnection.KEY_NOTIFICATION, this.notification);
            r3.putString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME, this.channelName);
            return r3;
        }
    }

    static class ResultArgs {
        public final boolean success;

        ResultArgs(boolean r3) {
            this.success = r3;
        }

        public static ResultArgs fromBundle(Bundle r3) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS);
            return new ResultArgs(r3.getBoolean(TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS));
        }

        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            r3.putBoolean(TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS, this.success);
            return r3;
        }
    }

    TrustedWebActivityServiceConnection(ITrustedWebActivityService r3, ComponentName r4) {
        this.mService = r3;
        this.mComponentName = r4;
    }

    static void ensureBundleContains(Bundle r3, String r4) {
        if (r3.containsKey(r4) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Bundle must contain " + r4);
    }

    private static ITrustedWebActivityCallback wrapCallback(final TrustedWebActivityCallback r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new AnonymousClass1(r3);
    }

    public boolean areNotificationsEnabled(String r3) throws RemoteException {
        Bundle r4 = new NotificationsEnabledArgs(r3).toBundle();
        return ResultArgs.fromBundle(this.mService.areNotificationsEnabled(r4)).success;
    }

    public void cancel(String r3, int r4) throws RemoteException {
        Bundle r5 = new CancelNotificationArgs(r3, r4).toBundle();
        this.mService.cancelNotification(r5);
    }

    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Parcelable[] getActiveNotifications() throws RemoteException {
        return ActiveNotificationsArgs.fromBundle(this.mService.getActiveNotifications()).notifications;
    }

    public ComponentName getComponentName() {
        return this.mComponentName;
    }

    public Bitmap getSmallIconBitmap() throws RemoteException {
        return (Bitmap) this.mService.getSmallIconBitmap().getParcelable(TrustedWebActivityService.KEY_SMALL_ICON_BITMAP);
    }

    public int getSmallIconId() throws RemoteException {
        return this.mService.getSmallIconId();
    }

    public boolean notify(String r3, int r4, Notification r5, String r6) throws RemoteException {
        Bundle r7 = new NotifyNotificationArgs(r3, r4, r5, r6).toBundle();
        return ResultArgs.fromBundle(this.mService.notifyNotificationWithChannel(r7)).success;
    }

    public Bundle sendExtraCommand(String r3, Bundle r4, TrustedWebActivityCallback r5) throws RemoteException {
        ITrustedWebActivityCallback r6 = wrapCallback(r5);
        if (r6 != null) goto L5;
        IBinder r7 = null;
    L7:
        return this.mService.extraCommand(r3, r4, r7);
    L5:
        r7 = r6.asBinder();
        goto L7
    }
}
