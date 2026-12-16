package ads_mobile_sdk;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class up3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f16240a;

    public up3(n03 r3) {
        this.f16240a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return (DisplayMetrics) ou2.c(((Context) this.f16240a.get()).getResources().getDisplayMetrics());
    }
}
