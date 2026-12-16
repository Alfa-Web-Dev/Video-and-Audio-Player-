package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;

/* JADX INFO: loaded from: classes2.dex */
class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {
    private static final boolean DEBUG = false;
    private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
    private static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
    private static final String TAG = "MediaSessionManager";
    ContentResolver mContentResolver;
    Context mContext;

    static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {
        private String mPackageName;
        private int mPid;
        private int mUid;

        RemoteUserInfoImplBase(String r3, int r4, int r5) {
            this.mPackageName = r3;
            this.mPid = r4;
            this.mUid = r5;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof RemoteUserInfoImplBase) == true) goto L8;
            return false;
        L8:
            RemoteUserInfoImplBase r6 = (RemoteUserInfoImplBase) r5;
            if (this.mPid < 0) goto L22;
            if (r6.mPid < 0) goto L22;
            if (TextUtils.equals(this.mPackageName, r6.mPackageName) == true) goto L16;
        L20:
            return false;
        L16:
            if (this.mPid != r6.mPid) goto L20;
            if (this.mUid != r6.mUid) goto L20;
            return true;
        L22:
            if (TextUtils.equals(this.mPackageName, r6.mPackageName) == true) goto L24;
        L26:
            return false;
        L24:
            if (this.mUid != r6.mUid) goto L26;
            return true;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public String getPackageName() {
            return this.mPackageName;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getPid() {
            return this.mPid;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getUid() {
            return this.mUid;
        }

        public int hashCode() {
            return ObjectsCompat.hash(new Object[]{this.mPackageName, Integer.valueOf(this.mUid)});
        }
    }

    static {
        DEBUG = MediaSessionManager.DEBUG;
    }

    MediaSessionManagerImplBase(Context r3) {
        this.mContext = r3;
        this.mContentResolver = r3.getContentResolver();
    }

    private boolean isPermissionGranted(MediaSessionManager.RemoteUserInfoImpl r5, String r6) {
        if (r5.getPid() >= 0) goto L9;
        if (this.mContext.getPackageManager().checkPermission(r6, r5.getPackageName()) != 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (this.mContext.checkPermission(r6, r5.getPid(), r5.getUid()) != 0) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public Context getContext() {
        return this.mContext;
    }

    boolean isEnabledNotificationListener(@NonNull MediaSessionManager.RemoteUserInfoImpl r6) {
        String r3 = Settings.Secure.getString(this.mContentResolver, ENABLED_NOTIFICATION_LISTENERS);
        if (r3 == null) goto L14;
        String[] r4 = r3.split(":");
        int r5 = 0;
    L6:
        if (r5 >= r4.length) goto L14;
        ComponentName r7 = ComponentName.unflattenFromString(r4[r5]);
        if (r7 == null) goto L13;
        if (r7.getPackageName().equals(r6.getPackageName()) == false) goto L13;
        return true;
    L13:
        r5 = r5 + 1;
    L14:
        return false;
    }

    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(@NonNull MediaSessionManager.RemoteUserInfoImpl r4) {
        if (this.mContext.getPackageManager().getApplicationInfo(r4.getPackageName(), 0) != null) goto L7;
        return false;
    L7:
        if (isPermissionGranted(r4, PERMISSION_STATUS_BAR_SERVICE) == false) goto L9;
        return true;
    L9:
        if (isPermissionGranted(r4, PERMISSION_MEDIA_CONTENT_CONTROL) == false) goto L11;
        return true;
    L11:
        if (r4.getUid() != 1000) goto L13;
        return true;
    L13:
        if (isEnabledNotificationListener(r4) == true) goto L26;
        return false;
    L26:
        return true;
    L19:
        if (DEBUG == false) goto L21;
        Log.d(TAG, "Package " + r4.getPackageName() + " doesn't exist");
    L21:
        return false;
    }
}
