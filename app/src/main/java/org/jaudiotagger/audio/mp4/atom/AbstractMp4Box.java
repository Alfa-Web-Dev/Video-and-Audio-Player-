package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractMp4Box {
    protected ByteBuffer dataBuffer;
    protected Mp4BoxHeader header;

    public AbstractMp4Box() {
    }

    public ByteBuffer getData() {
        return this.dataBuffer;
    }

    public Mp4BoxHeader getHeader() {
        return this.header;
    }
}
