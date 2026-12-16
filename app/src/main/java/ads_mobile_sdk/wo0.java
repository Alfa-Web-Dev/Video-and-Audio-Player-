package ads_mobile_sdk;

import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class wo0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dp0 f17801a;

    public wo0(dp0 r3) {
        this.f17801a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Build.VERSION.SDK_INT < 30) goto L7;
        if (this.f17801a.f3095c.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") == false) goto L7;
        boolean r3 = true;
    L9:
        return Boolean.valueOf(r3);
    L7:
        r3 = false;
        goto L9
    }
}
