package com.google.android.play.core.hsdp.model;

/* JADX INFO: loaded from: classes4.dex */
final class zzi extends DeepLinkContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CallerAppContext f34311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TargetAppContext f34312b;

    /* synthetic */ zzi(CallerAppContext r3, TargetAppContext r4, zzh r5) {
        this.f34311a = r3;
        this.f34312b = r4;
    }

    @Override // com.google.android.play.core.hsdp.model.DeepLinkContext
    public final CallerAppContext callerAppContext() {
        return this.f34311a;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeepLinkContext) == false) goto L23;
        DeepLinkContext r6 = (DeepLinkContext) r5;
        CallerAppContext r3 = this.f34311a;
        if (r3 != null) goto L13;
        if (r6.callerAppContext() != null) goto L23;
    L14:
        TargetAppContext r4 = this.f34312b;
        if (r4 != null) goto L20;
        if (r6.targetAppContext() != null) goto L23;
    L22:
        return true;
    L20:
        if (r4.equals(r6.targetAppContext()) == true) goto L22;
    L13:
        if (r3.equals(r6.callerAppContext()) == true) goto L14;
    L23:
        return false;
    }

    public final int hashCode() {
        CallerAppContext r3 = this.f34311a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        TargetAppContext r6 = this.f34312b;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return ((r5 ^ 1000003) * 1000003) ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @Override // com.google.android.play.core.hsdp.model.DeepLinkContext
    public final TargetAppContext targetAppContext() {
        return this.f34312b;
    }

    public final String toString() {
        TargetAppContext r3 = this.f34312b;
        return "DeepLinkContext{callerAppContext=" + String.valueOf(this.f34311a) + ", targetAppContext=" + String.valueOf(r3) + '}';
    }
}
