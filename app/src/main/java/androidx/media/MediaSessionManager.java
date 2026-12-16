package androidx.media;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaSessionManager {
    static final boolean DEBUG = false;
    static final String TAG = "MediaSessionManager";
    private static final Object sLock = null;
    private static volatile MediaSessionManager sSessionManager;
    MediaSessionManagerImpl mImpl;

    interface MediaSessionManagerImpl {
        Context getContext();

        boolean isTrustedForMediaControl(RemoteUserInfoImpl r3);
    }

    public static final class RemoteUserInfo {
        public static final String LEGACY_CONTROLLER = "android.media.session.MediaController";

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public static final int UNKNOWN_PID = -1;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public static final int UNKNOWN_UID = -1;
        RemoteUserInfoImpl mImpl;

        public RemoteUserInfo(@NonNull String r3, int r4, int r5) {
            if (r3 == null) goto L15;
            if (TextUtils.isEmpty(r3) == true) goto L13;
            if (Build.VERSION.SDK_INT < 28) goto L10;
            this.mImpl = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(r3, r4, r5);
            return;
        L10:
            this.mImpl = new MediaSessionManagerImplBase.RemoteUserInfoImplBase(r3, r4, r5);
            return;
        L13:
            throw new IllegalArgumentException("packageName should be nonempty");
        L15:
            throw new NullPointerException("package shouldn't be null");
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L6;
            return true;
        L6:
            if ((r3 instanceof RemoteUserInfo) == true) goto L10;
            return false;
        L10:
            return this.mImpl.equals(((RemoteUserInfo) r3).mImpl);
        }

        @NonNull
        public String getPackageName() {
            return this.mImpl.getPackageName();
        }

        public int getPid() {
            return this.mImpl.getPid();
        }

        public int getUid() {
            return this.mImpl.getUid();
        }

        public int hashCode() {
            return this.mImpl.hashCode();
        }

        @RequiresApi(28)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public RemoteUserInfo(android.media.session.MediaSessionManager.RemoteUserInfo r3) {
            String r4 = MediaSessionManagerImplApi28.RemoteUserInfoImplApi28.getPackageName(r3);
            if (r4 == null) goto L11;
            if (TextUtils.isEmpty(r4) == true) goto L9;
            this.mImpl = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(r3);
            return;
        L9:
            throw new IllegalArgumentException("packageName should be nonempty");
        L11:
            throw new NullPointerException("package shouldn't be null");
        }
    }

    interface RemoteUserInfoImpl {
        String getPackageName();

        int getPid();

        int getUid();
    }

    static {
        DEBUG = Log.isLoggable(TAG, 3);
        sLock = new Object();
    }

    private MediaSessionManager(Context r3) {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        this.mImpl = new MediaSessionManagerImplApi28(r3);
        return;
    L6:
        this.mImpl = new MediaSessionManagerImplApi21(r3);
    }

    @NonNull
    public static MediaSessionManager getSessionManager(@NonNull Context r3) {
        if (r3 == null) goto L16;
        Object r4 = sLock;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (sSessionManager != null) goto L10;
        sSessionManager = new MediaSessionManager(r3.getApplicationContext());     // Catch: Throwable -> L8
    L10:
        MediaSessionManager r5 = sSessionManager;     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return r5;
    L16:
        throw new IllegalArgumentException("context cannot be null");
    }

    Context getContext() {
        return this.mImpl.getContext();
    }

    public boolean isTrustedForMediaControl(@NonNull RemoteUserInfo r3) {
        if (r3 == null) goto L6;
        return this.mImpl.isTrustedForMediaControl(r3.mImpl);
    L6:
        throw new IllegalArgumentException("userInfo should not be null");
    }
}
