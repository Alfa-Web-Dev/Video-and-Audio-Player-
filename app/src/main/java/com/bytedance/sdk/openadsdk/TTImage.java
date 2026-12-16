package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes3.dex */
public class TTImage {
    private final String lej;
    private final int nf;
    private final int qam;
    private double sh;

    public TTImage(int r3, int r4, String r5, double r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    public double getDuration() {
        return this.sh;
    }

    public int getHeight() {
        return this.qam;
    }

    public String getImageUrl() {
        return this.lej;
    }

    public int getWidth() {
        return this.nf;
    }

    public boolean isValid() {
        if (this.qam > 0) goto L5;
        return false;
    L5:
        if (this.nf <= 0) goto L14;
        String r3 = this.lej;
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.length() <= 0) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    public TTImage(int r7, int r8, String r9) {
        this(r7, r8, r9, 0.0d);
    }
}
