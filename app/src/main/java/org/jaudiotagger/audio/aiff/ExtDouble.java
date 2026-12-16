package org.jaudiotagger.audio.aiff;

/* JADX INFO: loaded from: classes7.dex */
public class ExtDouble {
    byte[] _rawData;

    public ExtDouble(byte[] r3) {
        this._rawData = r3;
    }

    public double toDouble() {
        byte[] r3 = this._rawData;
        byte r4 = r3[0];
        int r5 = r4 >> 7;
        int r6 = ((r3[1] | (r4 << 8)) & 32767) - 16445;
        long r7 = 0;
        int r8 = 55;
        int r9 = 2;
    L4:
        if (r9 >= 9) goto L6;
        r7 = r7 | ((((long) this._rawData[r9]) & 255) << r8);
        r8 = r8 - 8;
        r9 = r9 + 1;
        goto L4
    L6:
        double r10 = Math.pow(2.0d, r6) * (r7 | ((long) (this._rawData[9] >>> 1)));
        if (r5 != 0) goto L9;
        return r10;
    L9:
        return -r10;
    }
}
