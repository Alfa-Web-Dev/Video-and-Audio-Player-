package com.google.android.play.core.splitinstall;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.internal.zzby;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzl implements SplitInstallManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzby f34912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzby f34913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzby f34914c;

    zzl(zzby r3, zzby r4, zzby r5) {
        this.f34912a = r3;
        this.f34913b = r4;
        this.f34914c = r5;
    }

    private final SplitInstallManager e() {
        if (this.f34914c.zza() == null) goto L7;
        return (SplitInstallManager) this.f34913b.zza();
    L7:
        return (SplitInstallManager) this.f34912a.zza();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task a(SplitInstallRequest r3) {
        return e().a(r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void b(SplitInstallStateUpdatedListener r3) {
        e().b(r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void c(SplitInstallStateUpdatedListener r3) {
        e().c(r3);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set d() {
        return e().d();
    }
}
