package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface LZ {
    public static final ByteBuffer A00 = null;

    LX A5g(LX r3) throws LY;

    ByteBuffer A9G();

    boolean AB3();

    boolean AB7();

    void AIU();

    void AIV(ByteBuffer r3);

    void flush();

    static {
        A00 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    }
}
