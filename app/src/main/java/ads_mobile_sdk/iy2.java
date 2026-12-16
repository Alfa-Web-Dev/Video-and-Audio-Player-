package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class iy2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hy2 f7439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Job f7441c;

    public iy2(hy2 r3, long r4) {
        Intrinsics.h(r3, "preloadedAd");
        this.f7439a = r3;
        this.f7440b = r4;
    }

    public final hy2 a() {
        return this.f7439a;
    }

    public final void a(Job r3) {
        this.f7441c = r3;
    }

    public /* synthetic */ iy2(hy2 r3, long r4, int r5) {
        this(r3, r4);
    }
}
