package org.chromium.net;

import internal.org.jni_zero.CalledByNative;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidCertVerifyResult {
    private final List<X509Certificate> mCertificateChain;
    private final boolean mIsIssuedByKnownRoot;
    private final int mStatus;

    public AndroidCertVerifyResult(int r3) {
        this.mStatus = r3;
        this.mIsIssuedByKnownRoot = false;
        this.mCertificateChain = Collections.EMPTY_LIST;
    }

    @CalledByNative
    public byte[][] getCertificateChainEncoded() {
        byte[][] r3 = new byte[this.mCertificateChain.size()][];
        int r4 = 0;
    L10:
        if (r4 >= this.mCertificateChain.size()) goto L7;
        r3[r4] = this.mCertificateChain.get(r4).getEncoded();     // Catch: CertificateEncodingException -> L8
        r4 = r4 + 1;
        goto L10
    L7:
        return r3;
    L9:
        return new byte[0][];
    }

    @CalledByNative
    public int getStatus() {
        return this.mStatus;
    }

    @CalledByNative
    public boolean isIssuedByKnownRoot() {
        return this.mIsIssuedByKnownRoot;
    }

    public AndroidCertVerifyResult(int r3, boolean r4, List<X509Certificate> r5) {
        this.mStatus = r3;
        this.mIsIssuedByKnownRoot = r4;
        this.mCertificateChain = new ArrayList(r5);
    }
}
