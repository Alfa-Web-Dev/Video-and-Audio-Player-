package ads_mobile_sdk;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class be2 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f1115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f1116b;

    public be2(n03 r3, n03 r4) {
        this.f1115a = r3;
        this.f1116b = r4;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new ae2((Context) this.f1115a.get(), (ExecutorService) this.f1116b.get());
    }
}
