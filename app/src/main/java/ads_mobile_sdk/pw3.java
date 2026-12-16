package ads_mobile_sdk;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class pw3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f12666a;

    public pw3(n03 r3) {
        this.f12666a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new File(new File((File) this.f12666a.get(), "ocs"), "pcbc");
    }
}
