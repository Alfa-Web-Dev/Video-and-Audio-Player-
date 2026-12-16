package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzm extends InlineInstallRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f34324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f34325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InlineInstallsDisplayConfig f34327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeepLinkContext f34328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f34329f;

    zzm() {
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest build() {
        if (this.f34329f != 1) goto L9;
        String r3 = this.f34324a;
        if (r3 == null) goto L9;
        return new zzo(r3, this.f34325b, this.f34326c, this.f34327d, this.f34328e, null);
    L9:
        StringBuilder r4 = new StringBuilder();
        if (this.f34324a != null) goto L13;
        r4.append(" targetPackage");
    L13:
        if (this.f34329f != 0) goto L16;
        r4.append(" autoTrigger");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r4.toString()));
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest.Builder setAutoTrigger(boolean r3) {
        this.f34326c = r3;
        this.f34329f = 1;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest.Builder setDeepLinkContext(DeepLinkContext r3) {
        this.f34328e = r3;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest.Builder setDisplayConfig(InlineInstallsDisplayConfig r3) {
        this.f34327d = r3;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest.Builder setReferrer(String r3) {
        this.f34325b = r3;
        return this;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest.Builder
    public final InlineInstallRequest.Builder setTargetPackage(String r3) {
        if (r3 == null) goto L6;
        this.f34324a = r3;
        return this;
    L6:
        throw new NullPointerException("Null targetPackage");
    }

    zzm(InlineInstallRequest r3) {
        this.f34324a = r3.targetPackage();
        this.f34325b = r3.referrer();
        this.f34326c = r3.autoTrigger();
        this.f34327d = r3.displayConfig();
        this.f34328e = r3.deepLinkContext();
        this.f34329f = 1;
    }
}
