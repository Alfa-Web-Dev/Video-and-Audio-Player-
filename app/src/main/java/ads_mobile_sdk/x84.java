package ads_mobile_sdk;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class x84 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f18174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f18175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f18176c;

    public x84(n03 r3, n03 r4, ok1 r5) {
        this.f18174a = r3;
        this.f18175b = r4;
        this.f18176c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new w84((Context) this.f18174a.get(), (zy) this.f18175b.get(), (ExecutorService) this.f18176c.get(), w84.f17468h);
    }
}
