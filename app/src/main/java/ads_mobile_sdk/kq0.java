package ads_mobile_sdk;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class kq0 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f8829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n03 f8830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n03 f8831c;

    public kq0(n03 r3, n03 r4, n03 r5) {
        this.f8829a = r3;
        this.f8830b = r4;
        this.f8831c = r5;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new yz2((File) this.f8829a.get(), (p84) this.f8830b.get(), (b34) this.f8831c.get());
    }
}
