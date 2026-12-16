package androidx.media3.effect;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p0 implements GlShaderProgram.ErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoFrameProcessor.Listener f20916a;

    public /* synthetic */ p0(VideoFrameProcessor.Listener r3) {
        this.f20916a = r3;
    }

    @Override // androidx.media3.effect.GlShaderProgram.ErrorListener
    public final void onError(VideoFrameProcessingException r3) {
        this.f20916a.onError(r3);
    }
}
