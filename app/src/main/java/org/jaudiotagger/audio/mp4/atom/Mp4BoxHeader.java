package org.jaudiotagger.audio.mp4.atom;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.InvalidBoxHeaderException;
import org.jaudiotagger.audio.exceptions.NullBoxIdException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4BoxHeader {
    public static final String CHARSET_UTF_8 = "UTF-8";
    public static final int HEADER_LENGTH = 8;
    public static final int IDENTIFIER_LENGTH = 4;
    public static final int IDENTIFIER_POS = 4;
    public static final int OFFSET_LENGTH = 4;
    public static final int OFFSET_POS = 0;
    public static Logger logger;
    protected ByteBuffer dataBuffer;
    private long filePos;
    private String id;
    protected int length;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.mp4.atom");
    }

    public Mp4BoxHeader() {
    }

    public static Mp4BoxHeader seekWithinLevel(FileChannel r10, String r11) throws IOException {
        logger.finer("Started searching for:" + r11 + " in file at:" + r10.position());
        Mp4BoxHeader r3 = new Mp4BoxHeader();
        ByteBuffer r4 = ByteBuffer.allocate(8);
        if (r10.read(r4) == 8) goto L5;
        return null;
    L5:
        r4.rewind();
        r3.update(r4);
    L7:
        if (r3.getId().equals(r11) == true) goto L18;
        logger.finer("Found:" + r3.getId() + " Still searching for:" + r11 + " in file at:" + r10.position());
        if (r3.getLength() < 8) goto L10;
        r10.position(r10.position() + ((long) r3.getDataLength()));
        if (r10.position() > r10.size()) goto L13;
        r4.rewind();
        int r5 = r10.read(r4);
        logger.finer("Header Bytes Read:" + r5);
        r4.rewind();
        if (r5 != 8) goto L17;
        r3.update(r4);
        goto L7
    L17:
        return null;
    L13:
        return null;
    L10:
        return null;
    L18:
        return r3;
    }

    public int getDataLength() {
        return this.length - 8;
    }

    public Charset getEncoding() {
        return StandardCharsets.UTF_8;
    }

    public long getFileEndPos() {
        return this.filePos + ((long) this.length);
    }

    public long getFilePos() {
        return this.filePos;
    }

    public ByteBuffer getHeaderData() {
        this.dataBuffer.rewind();
        return this.dataBuffer;
    }

    public String getId() {
        return this.id;
    }

    public int getLength() {
        return this.length;
    }

    public void setFilePos(long r3) {
        this.filePos = r3;
    }

    public void setId(int r5) {
        byte[] r3 = Utils.getSizeBEInt32(r5);
        this.dataBuffer.put(5, r3[0]);
        this.dataBuffer.put(6, r3[1]);
        this.dataBuffer.put(7, r3[2]);
        this.dataBuffer.put(8, r3[3]);
        this.length = r5;
    }

    public void setLength(int r5) {
        byte[] r3 = Utils.getSizeBEInt32(r5);
        this.dataBuffer.put(0, r3[0]);
        this.dataBuffer.put(1, r3[1]);
        this.dataBuffer.put(2, r3[2]);
        this.dataBuffer.put(3, r3[3]);
        this.length = r5;
    }

    public String toString() {
        return "Box " + this.id + ":length" + this.length + ":filepos:" + this.filePos;
    }

    public void update(ByteBuffer r4) {
        byte[] r3 = new byte[8];
        r4.get(r3);
        ByteBuffer r5 = ByteBuffer.wrap(r3);
        this.dataBuffer = r5;
        r5.order(ByteOrder.BIG_ENDIAN);
        this.length = this.dataBuffer.getInt();
        this.id = Utils.readFourBytesAsChars(this.dataBuffer);
        logger.finest("Mp4BoxHeader id:" + this.id + ":length:" + this.length);
        if (this.id.equals("\u0000\u0000\u0000\u0000") == true) goto L10;
        if (this.length < 8) goto L8;
        return;
    L8:
        throw new InvalidBoxHeaderException(ErrorMessage.MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID.getMsg(new Object[]{this.id, Integer.valueOf(this.length)}));
    L10:
        throw new NullBoxIdException(ErrorMessage.MP4_UNABLE_TO_FIND_NEXT_ATOM_BECAUSE_IDENTIFIER_IS_INVALID.getMsg(new Object[]{this.id}));
    }

    public Mp4BoxHeader(String r6) {
        if (r6.length() != 4) goto L11;
        ByteBuffer r3 = ByteBuffer.allocate(8);
        this.dataBuffer = r3;
        this.id = r6;     // Catch: UnsupportedEncodingException -> L7
        r3.put(4, r6.getBytes("ISO-8859-1")[0]);     // Catch: UnsupportedEncodingException -> L7
        this.dataBuffer.put(5, r6.getBytes("ISO-8859-1")[1]);     // Catch: UnsupportedEncodingException -> L7
        this.dataBuffer.put(6, r6.getBytes("ISO-8859-1")[2]);     // Catch: UnsupportedEncodingException -> L7
        this.dataBuffer.put(7, r6.getBytes("ISO-8859-1")[3]);     // Catch: UnsupportedEncodingException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L11:
        throw new RuntimeException("Invalid length:atom idenifier should always be 4 characters long");
    }

    public Mp4BoxHeader(ByteBuffer r3) {
        update(r3);
    }

    public static Mp4BoxHeader seekWithinLevel(ByteBuffer r7, String r8) throws IOException {
        logger.finer("Started searching for:" + r8 + " in bytebuffer at" + r7.position());
        Mp4BoxHeader r3 = new Mp4BoxHeader();
        if (r7.remaining() < 8) goto L19;
        r3.update(r7);
    L6:
        if (r3.getId().equals(r8) == true) goto L17;
        logger.finer("Found:" + r3.getId() + " Still searching for:" + r8 + " in bytebuffer at" + r7.position());
        if (r3.getLength() < 8) goto L9;
        if (r7.remaining() < (r3.getLength() - 8)) goto L12;
        r7.position(r7.position() + (r3.getLength() - 8));
        if (r7.remaining() < 8) goto L16;
        r3.update(r7);
        goto L6
    L16:
        return null;
    L12:
        return null;
    L9:
        return null;
    L17:
        logger.finer("Found:" + r8 + " in bytebuffer at" + r7.position());
        return r3;
    L19:
        return null;
    }
}
