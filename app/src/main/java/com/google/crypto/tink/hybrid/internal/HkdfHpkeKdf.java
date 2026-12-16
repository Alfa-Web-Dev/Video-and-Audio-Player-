package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.subtle.EngineFactory;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class HkdfHpkeKdf implements HpkeKdf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38954a;

    HkdfHpkeKdf(String r3) {
        this.f38954a = r3;
    }

    private byte[] d(byte[] r7, byte[] r8, int r9) {
        Mac r3 = (Mac) EngineFactory.f41518c.a(this.f38954a);
        if (r9 > (r3.getMacLength() * 255)) goto L11;
        byte[] r4 = new byte[r9];
        r3.init(new SecretKeySpec(r7, this.f38954a));
        byte[] r5 = new byte[0];
        int r6 = 1;
        int r10 = 0;
    L5:
        r3.update(r5);
        r3.update(r8);
        r3.update((byte) r6);
        r5 = r3.doFinal();
        if ((r5.length + r10) >= r9) goto L8;
        System.arraycopy(r5, 0, r4, r10, r5.length);
        r10 = r10 + r5.length;
        r6 = r6 + 1;
        goto L5
    L8:
        System.arraycopy(r5, 0, r4, r10, r9 - r10);
        return r4;
    L11:
        throw new GeneralSecurityException("size too large");
    }

    private byte[] e(byte[] r4, byte[] r5) {
        Mac r3 = (Mac) EngineFactory.f41518c.a(this.f38954a);
        if (r5 != null) goto L5;
    L8:
        r3.init(new SecretKeySpec(new byte[r3.getMacLength()], this.f38954a));
    L10:
        return r3.doFinal(r4);
    L5:
        if (r5.length == 0) goto L8;
        r3.init(new SecretKeySpec(r5, this.f38954a));
        goto L10
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKdf
    public byte[] a(byte[] r3, byte[] r4, String r5, byte[] r6) {
        return e(HpkeUtil.g(r5, r4, r6), r3);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKdf
    public byte[] b() {
        String r3 = this.f38954a;
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case 984523022: goto L14;
            case 984524074: goto L10;
            case 984525777: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            default: goto L19;
        };
    L19:
        throw new GeneralSecurityException("Could not determine HPKE KDF ID");
    L21:
        return HpkeUtil.f38994j;
    L23:
        return HpkeUtil.f38993i;
    L25:
        return HpkeUtil.f38992h;
    L6:
        if (r3.equals("HmacSha512") == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r3.equals("HmacSha384") == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r3.equals("HmacSha256") == false) goto L17;
        r4 = 0;
        goto L17
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKdf
    public byte[] c(byte[] r3, byte[] r4, String r5, byte[] r6, int r7) {
        return d(r3, HpkeUtil.h(r5, r4, r6, r7), r7);
    }

    public byte[] f(byte[] r3, byte[] r4, String r5, byte[] r6, String r7, byte[] r8, int r9) {
        return d(e(HpkeUtil.g(r5, r4, r8), r3), HpkeUtil.h(r7, r6, r8, r9), r9);
    }

    int g() {
        return Mac.getInstance(this.f38954a).getMacLength();
    }
}
