package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzo extends InlineInstallRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InlineInstallsDisplayConfig f34333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DeepLinkContext f34334e;

    /* synthetic */ zzo(String r3, String r4, boolean r5, InlineInstallsDisplayConfig r6, DeepLinkContext r7, zzn r8) {
        this.f34330a = r3;
        this.f34331b = r4;
        this.f34332c = r5;
        this.f34333d = r6;
        this.f34334e = r7;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final boolean autoTrigger() {
        return this.f34332c;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final DeepLinkContext deepLinkContext() {
        return this.f34334e;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final InlineInstallsDisplayConfig displayConfig() {
        return this.f34333d;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InlineInstallRequest) == false) goto L34;
        InlineInstallRequest r6 = (InlineInstallRequest) r5;
        if (this.f34330a.equals(r6.targetPackage()) == false) goto L34;
        String r3 = this.f34331b;
        if (r3 != null) goto L15;
        if (r6.referrer() != null) goto L34;
    L17:
        if (this.f34332c != r6.autoTrigger()) goto L34;
        InlineInstallsDisplayConfig r4 = this.f34333d;
        if (r4 != null) goto L24;
        if (r6.displayConfig() != null) goto L34;
    L25:
        DeepLinkContext r7 = this.f34334e;
        if (r7 != null) goto L31;
        if (r6.deepLinkContext() != null) goto L34;
    L33:
        return true;
    L31:
        if (r7.equals(r6.deepLinkContext()) == true) goto L33;
    L24:
        if (r4.equals(r6.displayConfig()) == false) goto L34;
    L15:
        if (r3.equals(r6.referrer()) == true) goto L17;
    L34:
        return false;
    }

    public final int hashCode() {
        int r3 = this.f34330a.hashCode() ^ 1000003;
        String r4 = this.f34331b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = ((r3 * 1000003) ^ r6) * 1000003;
        if (true == this.f34332c) goto L9;
        int r8 = 1237;
    L10:
        int r9 = (r7 ^ r8) * 1000003;
        InlineInstallsDisplayConfig r10 = this.f34333d;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 ^ r11) * 1000003;
        DeepLinkContext r13 = this.f34334e;
        if (r13 == null) goto L19;
        r5 = r13.hashCode();
    L19:
        return r12 ^ r5;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = 1231;
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final String referrer() {
        return this.f34331b;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final String targetPackage() {
        return this.f34330a;
    }

    @Override // com.google.android.play.core.hsdp.model.InlineInstallRequest
    public final InlineInstallRequest.Builder toBuilder() {
        return new zzm(this);
    }

    public final String toString() {
        DeepLinkContext r3 = this.f34334e;
        return "InlineInstallRequest{targetPackage=" + this.f34330a + ", referrer=" + this.f34331b + ", autoTrigger=" + this.f34332c + ", displayConfig=" + String.valueOf(this.f34333d) + ", deepLinkContext=" + String.valueOf(r3) + '}';
    }
}
