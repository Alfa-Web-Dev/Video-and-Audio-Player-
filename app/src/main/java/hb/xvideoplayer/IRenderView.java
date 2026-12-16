package hb.xvideoplayer;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public interface IRenderView {
    public static final int AR_16_9_FIT_PARENT = 4;
    public static final int AR_4_3_FIT_PARENT = 5;
    public static final int AR_ASPECT_FILL_PARENT = 1;
    public static final int AR_ASPECT_FIT_PARENT = 0;
    public static final int AR_ASPECT_WRAP_CONTENT = 2;
    public static final int AR_MATCH_PARENT = 3;

    public interface IRenderCallback {
        void onSurfaceChanged(@NonNull ISurfaceHolder r3, int r4, int r5, int r6);

        void onSurfaceCreated(@NonNull ISurfaceHolder r3, int r4, int r5);

        void onSurfaceDestroyed(@NonNull ISurfaceHolder r3);
    }

    public interface ISurfaceHolder {
        void bindToMediaPlayer(IMediaPlayer r3);

        @NonNull
        IRenderView getRenderView();

        @Nullable
        SurfaceHolder getSurfaceHolder();

        @Nullable
        SurfaceTexture getSurfaceTexture();

        @Nullable
        Surface openSurface();
    }

    void addRenderCallback(@NonNull IRenderCallback r3);

    View getView();

    void removeRenderCallback(@NonNull IRenderCallback r3);

    void setAspectRatio(int r3);

    void setVideoRotation(int r3);

    void setVideoSampleAspectRatio(int r3, int r4);

    void setVideoSize(int r3, int r4);

    boolean shouldWaitForResize();
}
