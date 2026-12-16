package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzg extends DeepLinkContext.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CallerAppContext f34309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TargetAppContext f34310b;

    zzg() {
    }

    @Override // com.google.android.play.core.hsdp.model.DeepLinkContext.Builder
    public final DeepLinkContext build() {
        return new zzi(this.f34309a, this.f34310b, null);
    }

    @Override // com.google.android.play.core.hsdp.model.DeepLinkContext.Builder
    public final DeepLinkContext.Builder setCallerAppContext(CallerAppContext r3) {
        this.f34309a = r3;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.DeepLinkContext.Builder
    public final DeepLinkContext.Builder setTargetAppContext(TargetAppContext r3) {
        this.f34310b = r3;
        return this;
    }
}
