package ads_mobile_sdk;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class hq0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f6426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f6427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f6428c;

    public hq0(ok1 r3, ok1 r4, n03 r5) {
        this.f6426a = r3;
        this.f6427b = r4;
        this.f6428c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        Context r3 = (Context) this.f6426a.get();
        ExecutorService r4 = (ExecutorService) this.f6427b.get();
        return new la((cx1) this.f6428c.get());
    }
}
