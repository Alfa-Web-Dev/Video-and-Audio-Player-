package ads_mobile_sdk;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public final class uk extends vk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f16136b;

    public uk(X509Certificate r3, byte[] r4) {
        super(r3);
        this.f16136b = r4;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f16136b;
    }
}
