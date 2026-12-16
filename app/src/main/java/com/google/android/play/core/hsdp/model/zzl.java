package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzl extends EngagementPanelDisplayConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f34319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f34320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f34321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LayoutGravity f34322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CornerStyle f34323e;

    /* synthetic */ zzl(float r3, float r4, float r5, LayoutGravity r6, CornerStyle r7, zzk r8) {
        this.f34319a = r3;
        this.f34320b = r4;
        this.f34321c = r5;
        this.f34322d = r6;
        this.f34323e = r7;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final float callerHeightRatio() {
        return this.f34319a;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final float callerWidthRatio() {
        return this.f34320b;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final CornerStyle cornerStyle() {
        return this.f34323e;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final float dismissThreshold() {
        return this.f34321c;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EngagementPanelDisplayConfig) == false) goto L18;
        EngagementPanelDisplayConfig r6 = (EngagementPanelDisplayConfig) r5;
        if (Float.floatToIntBits(this.f34319a) != Float.floatToIntBits(r6.callerHeightRatio())) goto L18;
        if (Float.floatToIntBits(this.f34320b) != Float.floatToIntBits(r6.callerWidthRatio())) goto L18;
        if (Float.floatToIntBits(this.f34321c) != Float.floatToIntBits(r6.dismissThreshold())) goto L18;
        if (this.f34322d.equals(r6.landscapeAnchoring()) == false) goto L18;
        if (this.f34323e.equals(r6.cornerStyle()) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r3 = Float.floatToIntBits(this.f34319a) ^ 1000003;
        int r4 = (r3 * 1000003) ^ Float.floatToIntBits(this.f34320b);
        int r5 = (r4 * 1000003) ^ Float.floatToIntBits(this.f34321c);
        int r6 = (r5 * 1000003) ^ this.f34322d.hashCode();
        return (r6 * 1000003) ^ this.f34323e.hashCode();
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final LayoutGravity landscapeAnchoring() {
        return this.f34322d;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig
    public final EngagementPanelDisplayConfig.Builder toBuilder() {
        return new zzj(this);
    }

    public final String toString() {
        CornerStyle r3 = this.f34323e;
        return "EngagementPanelDisplayConfig{callerHeightRatio=" + this.f34319a + ", callerWidthRatio=" + this.f34320b + ", dismissThreshold=" + this.f34321c + ", landscapeAnchoring=" + this.f34322d.toString() + ", cornerStyle=" + r3.toString() + '}';
    }
}
