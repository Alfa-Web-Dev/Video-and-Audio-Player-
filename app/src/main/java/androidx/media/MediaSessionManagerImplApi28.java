package androidx.media;

import android.content.Context;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(28)
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {
    android.media.session.MediaSessionManager mObject;

    @RequiresApi(28)
    static final class RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase.RemoteUserInfoImplBase {
        final android.media.session.MediaSessionManager.RemoteUserInfo mObject;

        RemoteUserInfoImplApi28(String r3, int r4, int r5) {
            super(r3, r4, r5);
            this.mObject = g.a(r3, r4, r5);
        }

        static String getPackageName(android.media.session.MediaSessionManager.RemoteUserInfo r3) {
            return d.a(r3);
        }

        RemoteUserInfoImplApi28(android.media.session.MediaSessionManager.RemoteUserInfo r4) {
            super(d.a(r4), e.a(r4), f.a(r4));
            this.mObject = r4;
        }
    }

    MediaSessionManagerImplApi28(Context r3) {
        super(r3);
        this.mObject = (android.media.session.MediaSessionManager) r3.getSystemService("media_session");
    }

    @Override // androidx.media.MediaSessionManagerImplApi21, androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl r3) {
        return super.isTrustedForMediaControl(r3);
    }
}
