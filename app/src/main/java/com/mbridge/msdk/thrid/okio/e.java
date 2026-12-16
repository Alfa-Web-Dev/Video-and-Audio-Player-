package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public interface e extends s, ReadableByteChannel {
    long a(byte r3) throws IOException;

    c a();

    String a(Charset r3) throws IOException;

    boolean a(long r3, f r4) throws IOException;

    f b(long r3) throws IOException;

    String c() throws IOException;

    byte[] c(long r3) throws IOException;

    String d(long r3) throws IOException;

    int e() throws IOException;

    void e(long r3) throws IOException;

    boolean f() throws IOException;

    short g() throws IOException;

    long i() throws IOException;

    InputStream j();

    byte readByte() throws IOException;

    void readFully(byte[] r3) throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;

    void skip(long r3) throws IOException;
}
