package ads_mobile_sdk;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f12958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f12959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f12960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f12961d;

    public qb2() {
        this.f12958a = new WeakReference(null);
        this.f12959b = new WeakReference(null);
        this.f12960c = new WeakReference(null);
        this.f12961d = new WeakReference(null);
    }

    public final void a(WeakReference r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f12958a = r3;
    }

    public final void b(WeakReference r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f12961d = r3;
    }
}
