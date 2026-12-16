package ads_mobile_sdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class aq0 implements xp3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f678a;

    public aq0(Context r3) {
        Intrinsics.h(r3, "context");
        this.f678a = r3;
    }

    @Override // ads_mobile_sdk.xp3
    public final d41 f() {
        return d41.f2517y;
    }

    @Override // ads_mobile_sdk.xp3
    public final Object u(Continuation r3) {
        DisplayManager r4 = (DisplayManager) this.f678a.getSystemService(DisplayManager.class);
        if (r4 == null) goto L7;
        return new u21(new zp0(r4.getDisplays().length));
    L7:
        return new q21("Unable to get display service", jn1.f7976a);
    }
}
