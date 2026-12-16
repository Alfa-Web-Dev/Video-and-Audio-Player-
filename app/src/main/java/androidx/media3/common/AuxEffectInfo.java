package androidx.media3.common;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AuxEffectInfo {
    public static final int NO_AUX_EFFECT_ID = 0;
    public final int effectId;
    public final float sendLevel;

    public AuxEffectInfo(int r3, float r4) {
        this.effectId = r3;
        this.sendLevel = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (AuxEffectInfo.class != r5.getClass()) goto L15;
        AuxEffectInfo r6 = (AuxEffectInfo) r5;
        if (this.effectId != r6.effectId) goto L15;
        if (Float.compare(r6.sendLevel, this.sendLevel) != 0) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + this.effectId) * 31) + Float.floatToIntBits(this.sendLevel);
    }
}
