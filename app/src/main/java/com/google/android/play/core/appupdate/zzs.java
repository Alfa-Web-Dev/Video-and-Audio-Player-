package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.internal.zzaf;

/* JADX INFO: loaded from: classes4.dex */
public final class zzs implements zzaf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzaf f34291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzaf f34292b;

    public zzs(zzaf r3, zzaf r4) {
        this.f34291a = r3;
        this.f34292b = r4;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public final /* bridge */ /* synthetic */ Object zza() {
        return new zzr(((zzk) this.f34291a).a(), (zzt) this.f34292b.zza());
    }
}
