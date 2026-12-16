package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes.dex */
public final class yj3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c24 f19118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Channel f19119b;

    public yj3(c24 r3, CoroutineScope r4) {
        Intrinsics.h(r4, "backgroundScope");
        Intrinsics.h(r3, "traceLogger");
        this.f19118a = r3;
        this.f19119b = ChannelKt.b(Integer.MAX_VALUE, null, null, 6, null);
        f34.a(r4, null, new xj3(this, null), 3);
    }

    public final void a(Function1 r3) {
        Intrinsics.h(r3, "task");
        this.f19119b.mo3trySendJP2dKIU(r3);
    }
}
