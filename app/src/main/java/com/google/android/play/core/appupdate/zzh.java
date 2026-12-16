package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.internal.zzaf;

/* JADX INFO: loaded from: classes4.dex */
public final class zzh implements zzaf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzaf f34267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzaf f34268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzaf f34269c;

    public zzh(zzaf r3, zzaf r4, zzaf r5) {
        this.f34267a = r3;
        this.f34268b = r4;
        this.f34269c = r5;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public final /* bridge */ /* synthetic */ Object zza() {
        Object r3 = this.f34267a.zza();
        zzr r4 = (zzr) r3;
        return new zzg(r4, (zzc) this.f34268b.zza(), ((zzk) this.f34269c).a());
    }
}
