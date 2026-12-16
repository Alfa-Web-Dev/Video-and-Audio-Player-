package com.pgl.ssdk;

import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r {
    public static q a(RandomAccessFile r3, long r4, long r5) {
        return a(r3.getChannel(), r4, r5);
    }

    public static q a(FileChannel r6, long r7, long r9) {
        r6.getClass();
        return new m(r6, r7, r9);
    }
}
