package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzj extends EngagementPanelDisplayConfig.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f34313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f34314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f34315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LayoutGravity f34316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CornerStyle f34317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f34318f;

    zzj() {
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    final EngagementPanelDisplayConfig autoBuild() {
        if (this.f34318f != 7) goto L11;
        LayoutGravity r6 = this.f34316d;
        if (r6 == null) goto L11;
        CornerStyle r7 = this.f34317e;
        if (r7 == null) goto L11;
        return new zzl(this.f34313a, this.f34314b, this.f34315c, r6, r7, null);
    L11:
        StringBuilder r3 = new StringBuilder();
        if ((this.f34318f & 1) != 0) goto L15;
        r3.append(" callerHeightRatio");
    L15:
        if ((this.f34318f & 2) != 0) goto L18;
        r3.append(" callerWidthRatio");
    L18:
        if ((this.f34318f & 4) != 0) goto L21;
        r3.append(" dismissThreshold");
    L21:
        if (this.f34316d != null) goto L24;
        r3.append(" landscapeAnchoring");
    L24:
        if (this.f34317e != null) goto L27;
        r3.append(" cornerStyle");
    L27:
        throw new IllegalStateException("Missing required properties:".concat(r3.toString()));
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    public final EngagementPanelDisplayConfig.Builder setCallerHeightRatio(float r3) {
        this.f34313a = r3;
        this.f34318f = (byte) (this.f34318f | 1);
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    public final EngagementPanelDisplayConfig.Builder setCallerWidthRatio(float r3) {
        this.f34314b = r3;
        this.f34318f = (byte) (this.f34318f | 2);
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    public final EngagementPanelDisplayConfig.Builder setCornerStyle(CornerStyle r3) {
        if (r3 == null) goto L6;
        this.f34317e = r3;
        return this;
    L6:
        throw new NullPointerException("Null cornerStyle");
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    public final EngagementPanelDisplayConfig.Builder setDismissThreshold(float r3) {
        this.f34315c = r3;
        this.f34318f = (byte) (this.f34318f | 4);
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.EngagementPanelDisplayConfig.Builder
    public final EngagementPanelDisplayConfig.Builder setLandscapeAnchoring(LayoutGravity r3) {
        if (r3 == null) goto L6;
        this.f34316d = r3;
        return this;
    L6:
        throw new NullPointerException("Null landscapeAnchoring");
    }

    zzj(EngagementPanelDisplayConfig r3) {
        this.f34313a = r3.callerHeightRatio();
        this.f34314b = r3.callerWidthRatio();
        this.f34315c = r3.dismissThreshold();
        this.f34316d = r3.landscapeAnchoring();
        this.f34317e = r3.cornerStyle();
        this.f34318f = 7;
    }
}
