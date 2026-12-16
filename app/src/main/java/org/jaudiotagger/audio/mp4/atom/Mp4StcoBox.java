package org.jaudiotagger.audio.mp4.atom;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4StcoBox extends AbstractMp4Box {
    public static final int NO_OF_OFFSETS_LENGTH = 4;
    public static final int NO_OF_OFFSETS_POS = 4;
    public static final int OFFSET_LENGTH = 4;
    public static final int OTHER_FLAG_LENGTH = 3;
    public static final int OTHER_FLAG_POS = 1;
    public static final int VERSION_FLAG_LENGTH = 1;
    public static final int VERSION_FLAG_POS = 0;
    private int firstOffSet;
    private int noOfOffSets;

    public Mp4StcoBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.noOfOffSets = 0;
        this.header = r3;
        ByteBuffer r5 = r4.slice();
        this.dataBuffer = r5;
        r5.order(ByteOrder.BIG_ENDIAN);
        ByteBuffer r6 = this.dataBuffer;
        r6.position(r6.position() + 4);
        this.noOfOffSets = this.dataBuffer.getInt();
        this.firstOffSet = this.dataBuffer.getInt();
    }

    public static void debugShowStcoInfo(RandomAccessFile r3) throws IOException, CannotReadException {
        getStco(r3).printAllOffsets();
    }

    public static Mp4StcoBox getStco(RandomAccessFile r3) throws IOException, CannotReadException {
        FileChannel r4 = r3.getChannel();
        Mp4BoxHeader r5 = Mp4BoxHeader.seekWithinLevel(r4, Mp4AtomIdentifier.MOOV.getFieldName());
        if (r5 == null) goto L35;
        ByteBuffer r6 = ByteBuffer.allocate(r5.getLength() - 8);
        r4.read(r6);
        r6.rewind();
        Mp4BoxHeader r7 = Mp4BoxHeader.seekWithinLevel(r6, Mp4AtomIdentifier.MVHD.getFieldName());
        if (r7 == null) goto L33;
        ByteBuffer r8 = r6.slice();
        new Mp4MvhdBox(r7, r8);
        r8.position(r8.position() + r7.getDataLength());
        Mp4BoxHeader r9 = Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.TRAK.getFieldName());
        r8.position();
        r9.getDataLength();
        if (Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.MDIA.getFieldName()) == null) goto L31;
        Mp4BoxHeader r10 = Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.MDHD.getFieldName());
        if (r10 == null) goto L29;
        r8.position(r8.position() + r10.getDataLength());
        if (Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.MINF.getFieldName()) == null) goto L27;
        Mp4BoxHeader r11 = Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.SMHD.getFieldName());
        if (r11 == null) goto L25;
        r8.position(r8.position() + r11.getDataLength());
        if (Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.STBL.getFieldName()) == null) goto L23;
        Mp4BoxHeader r12 = Mp4BoxHeader.seekWithinLevel(r8, Mp4AtomIdentifier.STCO.getFieldName());
        if (r12 == null) goto L21;
        return new Mp4StcoBox(r12, r8);
    L21:
        throw new CannotReadException("This file does not appear to be an audio file");
    L23:
        throw new CannotReadException("This file does not appear to be an audio file");
    L25:
        throw new CannotReadException("This file does not appear to be an audio file");
    L27:
        throw new CannotReadException("This file does not appear to be an audio file");
    L29:
        throw new CannotReadException("This file does not appear to be an audio file");
    L31:
        throw new CannotReadException("This file does not appear to be an audio file");
    L33:
        throw new CannotReadException("This file does not appear to be an audio file");
    L35:
        throw new CannotReadException("This file does not appear to be an audio file");
    }

    public void adjustOffsets(int r5) {
        this.dataBuffer.rewind();
        ByteBuffer r3 = this.dataBuffer;
        r3.position(r3.position() + 8);
        int r4 = 0;
    L4:
        if (r4 >= this.noOfOffSets) goto L6;
        int r6 = this.dataBuffer.getInt() + r5;
        ByteBuffer r7 = this.dataBuffer;
        r7.position(r7.position() - 4);
        this.dataBuffer.putInt(r6);
        r4 = r4 + 1;
        goto L4
    }

    public int getFirstOffSet() {
        return this.firstOffSet;
    }

    public int getNoOfOffSets() {
        return this.noOfOffSets;
    }

    public void printAllOffsets() {
        System.out.println("Print Offsets:start");
        this.dataBuffer.rewind();
        this.dataBuffer.position(8);
        int r3 = 0;
    L4:
        if (r3 >= (this.noOfOffSets - 1)) goto L6;
        int r4 = this.dataBuffer.getInt();
        System.out.println("offset into audio data is:" + r4);
        r3 = r3 + 1;
        goto L4
    L6:
        int r5 = this.dataBuffer.getInt();
        System.out.println("offset into audio data is:" + r5);
        System.out.println("Print Offsets:end");
    }

    public void printTotalOffset() {
        this.dataBuffer.rewind();
        this.dataBuffer.position(8);
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r3 >= (this.noOfOffSets - 1)) goto L6;
        ByteBuffer r5 = this.dataBuffer;
        r4 = r4 + Utils.getIntBE(r5, r5.position(), this.dataBuffer.position() + 3);
        ByteBuffer r6 = this.dataBuffer;
        r6.position(r6.position() + 4);
        r3 = r3 + 1;
        goto L4
    L6:
        ByteBuffer r7 = this.dataBuffer;
        int r8 = r4 + Utils.getIntBE(r7, r7.position(), this.dataBuffer.position() + 3);
        System.out.println("Print Offset Total:" + r8);
    }

    public Mp4StcoBox(Mp4BoxHeader r3, ByteBuffer r4, int r5) {
        int r6 = 0;
        this.noOfOffSets = 0;
        this.header = r3;
        ByteBuffer r7 = r4.slice();
        this.dataBuffer = r7;
        r7.position(r7.position() + 4);
        ByteBuffer r8 = this.dataBuffer;
        this.noOfOffSets = Utils.getIntBE(r8, r8.position(), this.dataBuffer.position() + 3);
        ByteBuffer r9 = this.dataBuffer;
        r9.position(r9.position() + 4);
    L4:
        if (r6 >= this.noOfOffSets) goto L6;
        ByteBuffer r10 = this.dataBuffer;
        int r11 = Utils.getIntBE(r10, r10.position(), this.dataBuffer.position() + 3) + r5;
        this.dataBuffer.put(Utils.getSizeBEInt32(r11));
        r6 = r6 + 1;
        goto L4
    }
}
