package androidx.media3.effect;

import androidx.media3.common.GlTextureInfo;

/* JADX INFO: loaded from: classes2.dex */
final class TimedGlTextureInfo {
    public final GlTextureInfo glTextureInfo;
    public final long presentationTimeUs;

    public TimedGlTextureInfo(GlTextureInfo r3, long r4) {
        this.glTextureInfo = r3;
        this.presentationTimeUs = r4;
    }
}
