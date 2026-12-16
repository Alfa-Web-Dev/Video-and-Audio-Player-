package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzr extends InlineInstallsDisplayConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BottomSheetDisplayConfig f34337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EngagementPanelDisplayConfig f34338b;

    /* synthetic */ zzr(BottomSheetDisplayConfig r3, EngagementPanelDisplayConfig r4, zzq r5) {
        this.f34337a = r3;
        this.f34338b = r4;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallsDisplayConfig
    public final BottomSheetDisplayConfig bottomSheet() {
        return this.f34337a;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallsDisplayConfig
    public final EngagementPanelDisplayConfig engagementPanel() {
        return this.f34338b;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InlineInstallsDisplayConfig) == false) goto L23;
        InlineInstallsDisplayConfig r6 = (InlineInstallsDisplayConfig) r5;
        BottomSheetDisplayConfig r3 = this.f34337a;
        if (r3 != null) goto L13;
        if (r6.bottomSheet() != null) goto L23;
    L14:
        EngagementPanelDisplayConfig r4 = this.f34338b;
        if (r4 != null) goto L20;
        if (r6.engagementPanel() != null) goto L23;
    L22:
        return true;
    L20:
        if (r4.equals(r6.engagementPanel()) == true) goto L22;
    L13:
        if (r3.equals(r6.bottomSheet()) == true) goto L14;
    L23:
        return false;
    }

    public final int hashCode() {
        BottomSheetDisplayConfig r3 = this.f34337a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        EngagementPanelDisplayConfig r6 = this.f34338b;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return ((r5 ^ 1000003) * 1000003) ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        EngagementPanelDisplayConfig r3 = this.f34338b;
        return "InlineInstallsDisplayConfig{bottomSheet=" + String.valueOf(this.f34337a) + ", engagementPanel=" + String.valueOf(r3) + '}';
    }
}
