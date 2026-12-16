package androidx.media;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
class MediaSessionManagerImplApi21 extends MediaSessionManagerImplBase {
    MediaSessionManagerImplApi21(Context r3) {
        super(r3);
        this.mContext = r3;
    }

    private boolean hasMediaControlPermission(@NonNull MediaSessionManager.RemoteUserInfoImpl r4) {
        if (getContext().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", r4.getPid(), r4.getUid()) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(@NonNull MediaSessionManager.RemoteUserInfoImpl r3) {
        if (hasMediaControlPermission(r3) == false) goto L5;
        return true;
    L5:
        if (super.isTrustedForMediaControl(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
