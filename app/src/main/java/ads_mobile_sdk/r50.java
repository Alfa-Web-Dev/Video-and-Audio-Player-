package ads_mobile_sdk;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class r50 implements gt0 {
    public r50() {
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return (String) ou2.c(Build.FINGERPRINT);
    }
}
