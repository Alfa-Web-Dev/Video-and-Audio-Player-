package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes5.dex */
public interface d extends r, WritableByteChannel {
    c a();

    d a(long r3) throws IOException;

    d a(String r3) throws IOException;

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    void flush() throws IOException;

    d write(byte[] r3) throws IOException;

    d write(byte[] r3, int r4, int r5) throws IOException;

    d writeByte(int r3) throws IOException;

    d writeInt(int r3) throws IOException;

    d writeShort(int r3) throws IOException;
}
