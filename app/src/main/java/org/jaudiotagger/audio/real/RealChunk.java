package org.jaudiotagger.audio.real;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class RealChunk {
    protected static final String CONT = "CONT";
    protected static final String DATA = "DATA";
    protected static final String INDX = "INDX";
    protected static final String MDPR = "MDPR";
    protected static final String PROP = "PROP";
    protected static final String RMF = ".RMF";
    private final byte[] bytes;
    private final String id;
    private final int size;

    public RealChunk(String r3, int r4, byte[] r5) {
        this.id = r3;
        this.size = r4;
        this.bytes = r5;
    }

    public static RealChunk readChunk(RandomAccessFile r11) throws CannotReadException, IOException {
        String r3 = Utils.readString(r11, 4);
        int r4 = (int) Utils.readUint32(r11);
        if (r4 < 8) goto L11;
        if (r4 > ((r11.length() - r11.getFilePointer()) + 8)) goto L9;
        byte[] r5 = new byte[r4 - 8];
        r11.readFully(r5);
        return new RealChunk(r3, r4, r5);
    L9:
        throw new CannotReadException("Corrupt file: RealAudio chunk length of " + r4 + " at position " + (r11.getFilePointer() - 4) + " extends beyond the end of the file");
    L11:
        throw new CannotReadException("Corrupt file: RealAudio chunk length at position " + (r11.getFilePointer() - 4) + " cannot be less than 8");
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    public DataInputStream getDataInputStream() {
        return new DataInputStream(new ByteArrayInputStream(getBytes()));
    }

    public String getId() {
        return this.id;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isCONT() {
        return CONT.equals(this.id);
    }

    public boolean isPROP() {
        return PROP.equals(this.id);
    }

    public String toString() {
        return this.id + "\t" + this.size;
    }
}
