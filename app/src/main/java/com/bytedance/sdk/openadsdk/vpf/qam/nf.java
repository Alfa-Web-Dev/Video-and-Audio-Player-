package com.bytedance.sdk.openadsdk.vpf.qam;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.sh;
import com.bytedance.sdk.component.utils.vpf;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private Bitmap jdl;
    private byte[] lej;
    private Drawable nf;
    int qam;
    private Bitmap sh;

    public nf(Drawable r3, int r4) {
        this.lej = null;
        this.sh = null;
        this.jdl = null;
        this.nf = r3;
        this.qam = r4;
    }

    public boolean jdl() {
        if (this.sh == null) goto L6;
        return true;
    L6:
        if (this.nf == null) goto L8;
        return true;
    L8:
        byte[] r3 = this.lej;
        if (r3 != null) goto L11;
        return false;
    L11:
        if (r3.length <= 0) goto L15;
        return true;
    L15:
        return false;
    }

    public byte[] lej() {
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4IUtGZc5ys=", "fOcrpwatfMKTXuVYnwSsPA==", "XOs5txqobPWFWcJRmA==", 70);
        vpf.lej("GifRequestResult", e.getMessage());
    L9:
        return this.lej;
    L3:
        if (this.lej != null) goto L9;
        this.lej = sh.qam(this.sh);     // Catch: OutOfMemoryError -> L6
        goto L9
    }

    public Bitmap nf() {
        return this.jdl;
    }

    public Bitmap qam() {
        return this.sh;
    }

    public Drawable sh() {
        return this.nf;
    }

    public nf(byte[] r3, int r4) {
        this.nf = null;
        this.sh = null;
        this.jdl = null;
        this.lej = r3;
        this.qam = r4;
    }

    public nf(Bitmap r3, Bitmap r4, int r5) {
        this.nf = null;
        this.lej = null;
        this.jdl = r4;
        this.sh = r3;
        this.qam = r5;
    }
}
