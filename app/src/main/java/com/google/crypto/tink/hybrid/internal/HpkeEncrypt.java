package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePublicKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HpkeEncrypt implements HybridEncrypt {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f38969f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HpkeKem f38971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HpkeKdf f38972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HpkeAead f38973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f38974e;

    static {
        f38969f = new byte[0];
    }

    private HpkeEncrypt(Bytes r3, HpkeKem r4, HpkeKdf r5, HpkeAead r6, Bytes r7) {
        this.f38970a = r3.d();
        this.f38971b = r4;
        this.f38972c = r5;
        this.f38973d = r6;
        this.f38974e = r7.d();
    }

    public static HybridEncrypt b(HpkePublicKey r7) {
        HpkeParameters r3 = r7.h();
        if (r3.e() != HpkeParameters.KemId.f38894g) goto L7;
        return XWingHpkeConscryptEncrypt.d(r7);
    L7:
        return new HpkeEncrypt(r7.i(), HpkePrimitiveFactory.c(r3.e()), HpkePrimitiveFactory.b(r3.d()), HpkePrimitiveFactory.a(r3.c()), r7.c());
    }

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] a(byte[] r6, byte[] r7) {
        if (r7 != null) goto L5;
        r7 = new byte[0];
    L5:
        HpkeContext r8 = HpkeContext.d(this.f38970a, this.f38971b, this.f38972c, this.f38973d, r7);
        byte[] r3 = r8.e();
        byte[] r9 = r8.h(r6, this.f38974e.length + r3.length, f38969f);
        byte[] r10 = this.f38974e;
        System.arraycopy(r10, 0, r9, 0, r10.length);
        System.arraycopy(r3, 0, r9, this.f38974e.length, r3.length);
        return r9;
    }
}
