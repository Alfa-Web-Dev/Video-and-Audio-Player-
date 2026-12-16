package com.bytedance.sdk.component.wc.nf.lej.qam.nf;

import android.graphics.Bitmap;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.wc.xp;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements xp {
    private int lej;
    private int nf;
    private long qam;
    private com.bytedance.sdk.component.wc.nf.lej.qam.lej<String, Bitmap> sh;

    public qam(int r3, int r4) {
        this.qam = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        this.nf = r4;
        this.lej = r3;
        this.sh = new com.bytedance.sdk.component.wc.nf.lej.qam.lej(r4);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean nf(String r3) {
        return nf2(r3);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ Bitmap qam(String r3) {
        return qam2(r3);
    }

    /* JADX INFO: renamed from: nf, reason: avoid collision after fix types in other method */
    public boolean nf2(String r6) {
        if (this.sh.qam(r6) == null) goto L7;
        return true;
    L7:
        return false;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "WOEjgQK1Z9Q=", 65);
        return false;
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean qam(String r3, Bitmap r4) {
        return qam2(r3, r4);
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public boolean qam2(String r7, Bitmap r8) {
        if (r7 == null) goto L17;
        if (r8 == null) goto L17;
        int r3 = qam(r8);     // Catch: Throwable -> L13
        if (r3 > this.qam) goto L15;
        if (r3 == 0) goto L15;
        this.sh.qam(r7, r8);     // Catch: Throwable -> L13
        return true;
    L15:
        return false;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "WO8unQY=", 41);
    L17:
        return false;
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public Bitmap qam2(String r5) {
        return this.sh.qam(r5);
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMN/hQWtKUvNLJYLuQ==", "XOs5", 51);
        return null;
    }

    public static int qam(Bitmap r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.getAllocationByteCount();
    }
}
