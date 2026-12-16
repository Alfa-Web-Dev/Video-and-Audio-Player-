package org.jacoco.agent.rt.internal_8ff85ea.core.internal.data;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CompactDataOutput extends DataOutputStream {
    public CompactDataOutput(OutputStream r3) {
        super(r3);
    }

    public void a(boolean[] r7) {
        b(r7.length);
        int r3 = r7.length;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r4 >= r3) goto L11;
        if (r7[r4] == false) goto L7;
        r6 = r6 | (1 << r5);
    L7:
        r5 = r5 + 1;
        if (r5 != 8) goto L10;
        writeByte(r6);
        r5 = 0;
        r6 = 0;
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        if (r5 <= 0) goto L17;
        writeByte(r6);
        return;
    }

    public void b(int r3) {
        if ((r3 & (-128)) != 0) goto L6;
        writeByte(r3);
        return;
    L6:
        writeByte((r3 & 127) | 128);
        b(r3 >>> 7);
    }
}
