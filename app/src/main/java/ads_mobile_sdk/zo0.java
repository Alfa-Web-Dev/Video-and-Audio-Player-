package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class zo0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dp0 f20158a;

    public zo0(dp0 r3) {
        this.f20158a = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Intent r3 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/d"));
        r3.setPackage("com.android.vending");
        if (r3.resolveActivity(this.f20158a.f3097e) == null) goto L5;
        boolean r4 = true;
    L7:
        return Boolean.valueOf(r4);
    L5:
        r4 = false;
        goto L7
    }
}
