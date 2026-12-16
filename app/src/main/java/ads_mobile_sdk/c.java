package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1601a;

    public c(byte[] r7) {
        this.f1601a = new byte[256];
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= 256) goto L5;
        this.f1601a[r4] = (byte) r4;
        r4 = r4 + 1;
        goto L3
    L5:
        int r5 = 0;
    L6:
        if (r3 >= 256) goto L8;
        byte[] r6 = this.f1601a;
        byte r8 = r6[r3];
        r5 = ((r5 + r8) + r7[r3 % r7.length]) & 255;
        r6[r3] = r6[r5];
        r6[r5] = r8;
        r3 = r3 + 1;
        goto L6
    }
}
