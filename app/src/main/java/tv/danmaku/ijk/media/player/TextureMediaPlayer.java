package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(14)
public class TextureMediaPlayer extends MediaPlayerProxy implements IMediaPlayer, ISurfaceTextureHolder {
    private SurfaceTexture mSurfaceTexture;
    private ISurfaceTextureHost mSurfaceTextureHost;

    public TextureMediaPlayer(IMediaPlayer r3) {
        super(r3);
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        super.release();
        releaseSurfaceTexture();
    }

    public void releaseSurfaceTexture() {
        SurfaceTexture r3 = this.mSurfaceTexture;
        if (r3 == null) goto L10;
        ISurfaceTextureHost r4 = this.mSurfaceTextureHost;
        if (r4 == null) goto L7;
        r4.releaseSurfaceTexture(r3);
    L8:
        this.mSurfaceTexture = null;
        return;
    L7:
        r3.release();
        goto L8
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        super.reset();
        releaseSurfaceTexture();
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder r3) {
        if (this.mSurfaceTexture != null) goto L6;
        super.setDisplay(r3);
        return;
    }

    @Override // tv.danmaku.ijk.media.player.MediaPlayerProxy, tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface r3) {
        if (this.mSurfaceTexture != null) goto L6;
        super.setSurface(r3);
        return;
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    public void setSurfaceTexture(SurfaceTexture r3) {
        if (this.mSurfaceTexture != r3) goto L5;
        return;
    L5:
        releaseSurfaceTexture();
        this.mSurfaceTexture = r3;
        if (r3 != null) goto L9;
        super.setSurface(null);
        return;
    L9:
        super.setSurface(new Surface(r3));
    }

    @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHolder
    public void setSurfaceTextureHost(ISurfaceTextureHost r3) {
        this.mSurfaceTextureHost = r3;
    }
}
