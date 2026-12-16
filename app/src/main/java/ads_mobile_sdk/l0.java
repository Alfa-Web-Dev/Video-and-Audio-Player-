package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f9003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Job f9004b;

    public l0(k0 r3, Job r4) {
        Intrinsics.h(r3, "delegate");
        Intrinsics.h(r4, "cleanupJob");
        this.f9003a = r3;
        this.f9004b = r4;
    }
}
