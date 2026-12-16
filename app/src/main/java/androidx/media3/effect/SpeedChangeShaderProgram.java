package androidx.media3.effect;

import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.audio.SpeedProvider;

/* JADX INFO: loaded from: classes2.dex */
final class SpeedChangeShaderProgram extends PassthroughShaderProgram {
    private long lastSpeedChangeInputTimeUs;
    private long lastSpeedChangeOutputTimeUs;
    private final OffsetSpeedProvider speedProvider;

    private static class OffsetSpeedProvider implements SpeedProvider {
        private long offset;
        private final SpeedProvider speedProvider;

        public OffsetSpeedProvider(SpeedProvider r3) {
            this.speedProvider = r3;
        }

        @Override // androidx.media3.common.audio.SpeedProvider
        public long getNextSpeedChangeTimeUs(long r4) {
            long r5 = this.speedProvider.getNextSpeedChangeTimeUs(r4 - this.offset);
            if (r5 != (-9223372036854775807L)) goto L6;
            return -9223372036854775807L;
        L6:
            return this.offset + r5;
        }

        @Override // androidx.media3.common.audio.SpeedProvider
        public float getSpeed(long r4) {
            return this.speedProvider.getSpeed(r4 - this.offset);
        }

        public void setOffset(long r3) {
            this.offset = r3;
        }
    }

    public SpeedChangeShaderProgram(SpeedProvider r3) {
        this.speedProvider = new OffsetSpeedProvider(r3);
        this.lastSpeedChangeInputTimeUs = -9223372036854775807L;
        this.lastSpeedChangeOutputTimeUs = -9223372036854775807L;
    }

    private long getOutputTimeUs(long r4, float r6) {
        return (long) (this.lastSpeedChangeOutputTimeUs + ((r4 - this.lastSpeedChangeInputTimeUs) / r6));
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider r8, GlTextureInfo r9, long r10) {
        long r3 = this.lastSpeedChangeInputTimeUs;
        if (r3 != (-9223372036854775807L)) goto L5;
        this.lastSpeedChangeInputTimeUs = r10;
        this.lastSpeedChangeOutputTimeUs = r10;
        this.speedProvider.setOffset(r10);
    L12:
        super.queueInputFrame(r8, r9, r10);
        return;
    L5:
        long r4 = this.speedProvider.getNextSpeedChangeTimeUs(r3);
    L7:
        if (r4 == (-9223372036854775807L)) goto L11;
        if (r4 > r10) goto L11;
        this.lastSpeedChangeOutputTimeUs = getOutputTimeUs(r4, this.speedProvider.getSpeed(this.lastSpeedChangeInputTimeUs));
        this.lastSpeedChangeInputTimeUs = r4;
        r4 = this.speedProvider.getNextSpeedChangeTimeUs(r4);
    L11:
        r10 = getOutputTimeUs(r10, this.speedProvider.getSpeed(r10));
        goto L12
    }

    @Override // androidx.media3.effect.PassthroughShaderProgram, androidx.media3.effect.GlShaderProgram
    public void signalEndOfCurrentInputStream() {
        super.signalEndOfCurrentInputStream();
        this.lastSpeedChangeInputTimeUs = -9223372036854775807L;
        this.lastSpeedChangeOutputTimeUs = -9223372036854775807L;
    }
}
