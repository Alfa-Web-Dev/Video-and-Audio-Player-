package com.bytedance.sdk.component.wc.nf.lej.qam.nf;

import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.wc.qz;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements qz {
    private int lej;
    private int nf;
    private long qam;
    private com.bytedance.sdk.component.wc.nf.lej.qam.lej<String, byte[]> sh;

    public nf(int r3, int r4) {
        this.qam = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.lej = r3;
        this.nf = r4;
        this.sh = new com.bytedance.sdk.component.wc.nf.lej.qam.lej(r4);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean nf(String r3) {
        return nf2(r3);
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ byte[] qam(String r3) {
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
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "WOEjgQK1Z9Q=", 63);
        return false;
    }

    @Override // com.bytedance.sdk.component.wc.qam
    public /* bridge */ /* synthetic */ boolean qam(String r3, byte[] r4) {
        return qam2(r3, r4);
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public boolean qam2(String r6, byte[] r7) {
        if (r6 == null) goto L14;
        if (r7 == null) goto L14;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "WO8unQY=", 39);
        goto L14
    L7:
        if (r7.length <= this.qam) goto L9;
        return false;
    L9:
        this.sh.qam(r6, r7);     // Catch: Throwable -> L12
        return true;
    L14:
        return false;
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public byte[] qam2(String r5) {
        return this.sh.qam(r5);
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImNT9pSngg=", "a+8quRGpSsiVRMNvjQaDKVjmKA==", "XOs5", 49);
        return null;
    }
}
