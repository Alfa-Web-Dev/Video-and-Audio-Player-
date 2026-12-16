package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzp extends InlineInstallsDisplayConfig.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BottomSheetDisplayConfig f34335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EngagementPanelDisplayConfig f34336b;

    zzp() {
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallsDisplayConfig.Builder
    final InlineInstallsDisplayConfig autoBuild() {
        return new zzr(this.f34335a, this.f34336b, null);
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallsDisplayConfig.Builder
    public final InlineInstallsDisplayConfig.Builder setBottomSheet(BottomSheetDisplayConfig r3) {
        this.f34335a = r3;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallsDisplayConfig.Builder
    public final InlineInstallsDisplayConfig.Builder setEngagementPanel(EngagementPanelDisplayConfig r3) {
        this.f34336b = r3;
        return this;
    }
}
