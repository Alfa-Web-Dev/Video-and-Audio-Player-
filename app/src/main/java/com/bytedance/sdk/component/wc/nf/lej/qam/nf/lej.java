package com.bytedance.sdk.component.wc.nf.lej.qam.nf;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.wc.xp;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements xp {
    private final com.bytedance.sdk.component.wc.nf.lej.qam.qam nf;
    private final xp qam;

    public lej(xp r3) {
        this(r3, null);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean nf(String r3) {
        return nf2(r3);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ Bitmap qam(String r3) {
        return qam2(r3);
    }

    public lej(xp r3, com.bytedance.sdk.component.wc.nf.lej.qam.qam r4) {
        this.qam = r3;
        this.nf = r4;
    }

    /* JADX INFO: renamed from: nf, reason: avoid collision after fix types in other method */
    public boolean nf2(String r3) {
        return this.qam.nf(r3);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean qam(String r3, Bitmap r4) {
        return qam2(r3, r4);
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public boolean qam2(String r3, Bitmap r4) {
        return this.qam.qam(r3, r4);
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public Bitmap qam2(String r3) {
        return this.qam.qam(r3);
    }
}
