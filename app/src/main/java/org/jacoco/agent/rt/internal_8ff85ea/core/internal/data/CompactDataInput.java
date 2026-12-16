package org.jacoco.agent.rt.internal_8ff85ea.core.internal.data;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.DataInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CompactDataInput extends DataInputStream {
    public CompactDataInput(InputStream r3) {
        super(r3);
    }

    public boolean[] d() {
        int r3 = h();
        boolean[] r4 = new boolean[r3];
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r3) goto L12;
        if ((r5 % 8) != 0) goto L8;
        r6 = readByte();
    L8:
        if ((r6 & 1) == 0) goto L10;
        boolean r7 = true;
    L11:
        r4[r5] = r7;
        r6 = r6 >>> 1;
        r5 = r5 + 1;
        goto L3
    L10:
        r7 = false;
        goto L11
    L12:
        return r4;
    }

    public int h() {
        byte r3 = readByte();
        int r4 = r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((r3 & 128) != 0) goto L6;
        return r4;
    L6:
        return (r3 & 127) | (h() << 7);
    }
}
