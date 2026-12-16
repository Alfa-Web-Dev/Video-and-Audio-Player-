package ads_mobile_sdk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ap0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dp0 f662a;

    public ap0(dp0 r3) {
        this.f662a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f662a.f3097e.hasSystemFeature("com.google.android.feature.services_updater") == true) goto L5;
    L7:
        boolean r3 = false;
    L9:
        return Boolean.valueOf(r3);
    L5:
        if (this.f662a.f3097e.hasSystemFeature("cn.google.services") == false) goto L7;
        r3 = true;
        goto L9
    }
}
