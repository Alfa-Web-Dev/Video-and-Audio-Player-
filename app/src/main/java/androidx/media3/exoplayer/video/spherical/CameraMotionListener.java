package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface CameraMotionListener {
    void onCameraMotion(long r3, float[] r4);

    void onCameraMotionReset();
}
