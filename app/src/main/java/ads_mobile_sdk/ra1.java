package ads_mobile_sdk;

import android.os.Build;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ra1 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f13601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f13602b;

    public ra1(n03 r3, n03 r4) {
        this.f13601a = r3;
        this.f13602b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new na1((ExecutorService) this.f13601a.get(), "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + ")", ((ab) this.f13602b.get()).N());
    }
}
