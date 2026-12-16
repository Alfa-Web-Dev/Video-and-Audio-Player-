package tv.danmaku.ijk.media.player;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes8.dex */
public interface ISurfaceTextureHolder {
    SurfaceTexture getSurfaceTexture();

    void setSurfaceTexture(SurfaceTexture r3);

    void setSurfaceTextureHost(ISurfaceTextureHost r3);
}
