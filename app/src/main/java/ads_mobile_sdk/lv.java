package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes.dex */
public final class lv extends jv {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Deferred f9763c;

    public lv(Deferred r3, zy r4, long r5) {
        Intrinsics.h(r3, "deferred");
        Intrinsics.h(r4, "clock");
        super(r4, r5, 0);
        this.f9763c = r3;
    }
}
