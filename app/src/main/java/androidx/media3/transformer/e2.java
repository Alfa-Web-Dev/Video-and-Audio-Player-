package androidx.media3.transformer;

import androidx.media3.common.audio.SpeedChangingAudioProcessor;
import androidx.media3.common.util.TimestampConsumer;
import androidx.media3.effect.TimestampAdjustment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e2 implements TimestampAdjustment.TimestampMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpeedChangingAudioProcessor f21787a;

    public /* synthetic */ e2(SpeedChangingAudioProcessor r3) {
        this.f21787a = r3;
    }

    @Override // androidx.media3.effect.TimestampAdjustment.TimestampMap
    public final void calculateOutputTimeUs(long r3, TimestampConsumer r4) {
        this.f21787a.getSpeedAdjustedTimeAsync(r3, r4);
    }
}
