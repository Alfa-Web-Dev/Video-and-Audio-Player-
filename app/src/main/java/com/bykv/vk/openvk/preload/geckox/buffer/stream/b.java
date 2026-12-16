package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends OutputStream {
    public b() {
    }

    public abstract void write(long r3, int r4) throws IOException;

    public abstract void write(long r3, byte[] r4) throws IOException;

    public abstract void write(long r3, byte[] r4, int r5, int r6) throws IOException;
}
