package ads_mobile_sdk;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ow3 implements gt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n03 f11923a;

    public ow3(n03 r3) {
        this.f11923a = r3;
    }

    @Override // ads_mobile_sdk.m03
    public final Object get() {
        return new File(new File((File) this.f11923a.get(), "ocs"), "pmtd");
    }
}
