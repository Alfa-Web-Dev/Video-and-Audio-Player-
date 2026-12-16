package org.jaudiotagger.audio.ogg.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

/* JADX INFO: loaded from: classes7.dex */
public class OggPageHeader {
    public static final byte[] CAPTURE_PATTERN = null;
    public static final int FIELD_ABSOLUTE_GRANULE_LENGTH = 8;
    public static final int FIELD_ABSOLUTE_GRANULE_POS = 6;
    public static final int FIELD_CAPTURE_PATTERN_LENGTH = 4;
    public static final int FIELD_CAPTURE_PATTERN_POS = 0;
    public static final int FIELD_HEADER_TYPE_FLAG_LENGTH = 1;
    public static final int FIELD_HEADER_TYPE_FLAG_POS = 5;
    public static final int FIELD_PAGE_CHECKSUM_LENGTH = 4;
    public static final int FIELD_PAGE_CHECKSUM_POS = 22;
    public static final int FIELD_PAGE_SEGMENTS_LENGTH = 1;
    public static final int FIELD_PAGE_SEGMENTS_POS = 26;
    public static final int FIELD_PAGE_SEQUENCE_NO_LENGTH = 4;
    public static final int FIELD_PAGE_SEQUENCE_NO_POS = 18;
    public static final int FIELD_SEGMENT_TABLE_POS = 27;
    public static final int FIELD_STREAM_SERIAL_NO_LENGTH = 4;
    public static final int FIELD_STREAM_SERIAL_NO_POS = 14;
    public static final int FIELD_STREAM_STRUCTURE_VERSION_LENGTH = 1;
    public static final int FIELD_STREAM_STRUCTURE_VERSION_POS = 4;
    public static final int MAXIMUM_NO_OF_SEGMENT_SIZE = 255;
    public static final int MAXIMUM_PAGE_DATA_SIZE = 65025;
    public static final int MAXIMUM_PAGE_HEADER_SIZE = 282;
    public static final int MAXIMUM_PAGE_SIZE = 65307;
    public static final int MAXIMUM_SEGMENT_SIZE = 255;
    public static final int OGG_PAGE_HEADER_FIXED_LENGTH = 27;
    public static Logger logger;
    private double absoluteGranulePosition;
    private int checksum;
    private byte headerTypeFlag;
    private boolean isValid;
    private boolean lastPacketIncomplete;
    private List<PacketStartAndLength> packetList;
    private int pageLength;
    private int pageSequenceNumber;
    private byte[] rawHeaderData;
    private byte[] segmentTable;
    private long startByte;
    private int streamSerialNumber;

    public static final enum HeaderTypeFlag extends Enum<HeaderTypeFlag> {
        private static final /* synthetic */ HeaderTypeFlag[] $VALUES = null;
        public static final HeaderTypeFlag CONTINUED_PACKET = null;
        public static final HeaderTypeFlag END_OF_BITSTREAM = null;
        public static final HeaderTypeFlag FRESH_PACKET = null;
        public static final HeaderTypeFlag START_OF_BITSTREAM = null;
        byte fileValue;

        static {
            HeaderTypeFlag r3 = new HeaderTypeFlag("FRESH_PACKET", 0, (byte) 0);
            FRESH_PACKET = r3;
            HeaderTypeFlag r4 = new HeaderTypeFlag("CONTINUED_PACKET", 1, (byte) 1);
            CONTINUED_PACKET = r4;
            HeaderTypeFlag r5 = new HeaderTypeFlag("START_OF_BITSTREAM", 2, (byte) 2);
            START_OF_BITSTREAM = r5;
            HeaderTypeFlag r6 = new HeaderTypeFlag("END_OF_BITSTREAM", 3, (byte) 4);
            END_OF_BITSTREAM = r6;
            $VALUES = new HeaderTypeFlag[]{r3, r4, r5, r6};
        }

        private HeaderTypeFlag(String r3, int r4, byte r5) {
            super(r3, r4);
            this.fileValue = r5;
        }

        public static HeaderTypeFlag valueOf(String r3) {
            return (HeaderTypeFlag) Enum.valueOf(HeaderTypeFlag.class, r3);
        }

        public static HeaderTypeFlag[] values() {
            return (HeaderTypeFlag[]) $VALUES.clone();
        }

        public byte getFileValue() {
            return this.fileValue;
        }
    }

    public static class PacketStartAndLength {
        private Integer length;
        private Integer startPosition;

        public PacketStartAndLength(int r3, int r4) {
            this.startPosition = 0;
            this.length = 0;
            this.startPosition = Integer.valueOf(r3);
            this.length = Integer.valueOf(r4);
        }

        public int getLength() {
            return this.length.intValue();
        }

        public int getStartPosition() {
            return this.startPosition.intValue();
        }

        public void setLength(int r3) {
            this.length = Integer.valueOf(r3);
        }

        public void setStartPosition(int r3) {
            this.startPosition = Integer.valueOf(r3);
        }

        public String toString() {
            return "NextPkt(start:" + this.startPosition + ":length:" + this.length + "),";
        }
    }

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
        CAPTURE_PATTERN = new byte[]{79, 103, 103, 83};
    }

    public OggPageHeader(byte[] r11) {
        this.isValid = false;
        this.pageLength = 0;
        this.packetList = new ArrayList();
        this.lastPacketIncomplete = false;
        this.startByte = 0;
        this.rawHeaderData = r11;
        byte r3 = r11[4];
        this.headerTypeFlag = r11[5];
        if (r3 != 0) goto L22;
        this.absoluteGranulePosition = 0.0d;
        int r4 = 0;
    L6:
        if (r4 >= 8) goto L8;
        this.absoluteGranulePosition += ((double) u(r11[r4 + 6])) * Math.pow(2.0d, r4 * 8);
        r4 = r4 + 1;
        goto L6
    L8:
        this.streamSerialNumber = Utils.getIntLE(r11, 14, 17);
        this.pageSequenceNumber = Utils.getIntLE(r11, 18, 21);
        this.checksum = Utils.getIntLE(r11, 22, 25);
        u(r11[26]);
        this.segmentTable = new byte[r11.length - 27];
        Integer r5 = null;
        int r6 = 0;
        int r7 = 0;
    L9:
        byte[] r8 = this.segmentTable;
        if (r6 >= r8.length) goto L16;
        byte r9 = r11[r6 + 27];
        r8[r6] = r9;
        int r10 = u(r9);
        Integer r12 = Integer.valueOf(r10);
        int r13 = this.pageLength + r10;
        this.pageLength = r13;
        r7 = r7 + r10;
        if (r10 >= 255) goto L14;
        this.packetList.add(new PacketStartAndLength(r13 - r7, r7));
        r7 = 0;
    L14:
        r6 = r6 + 1;
        r5 = r12;
        goto L9
    L16:
        if (r5 != null) goto L18;
    L20:
        this.isValid = true;
        goto L22
    L18:
        if (r5.intValue() != 255) goto L20;
        this.packetList.add(new PacketStartAndLength(this.pageLength - r7, r7));
        this.lastPacketIncomplete = true;
    L22:
        if (logger.isLoggable(Level.CONFIG) == false) goto L29;
        logger.config("Constructed OggPage:" + toString());
        return;
    }

    public static OggPageHeader read(ByteBuffer r4) throws IOException, CannotReadException {
        int r3 = r4.position();
        logger.fine("Trying to read OggPage at:" + r3);
        byte[] r5 = CAPTURE_PATTERN;
        byte[] r6 = new byte[r5.length];
        r4.get(r6);
        if (Arrays.equals(r6, r5) == false) goto L7;
        r4.position(r3 + 26);
        int r7 = r4.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r4.position(r3);
        byte[] r8 = new byte[r7 + 27];
        r4.get(r8);
        return new OggPageHeader(r8);
    L7:
        throw new CannotReadException(ErrorMessage.OGG_HEADER_CANNOT_BE_FOUND.getMsg(new Object[]{new String(r6)}));
    }

    private int u(int r3) {
        return r3 & 255;
    }

    public double getAbsoluteGranulePosition() {
        logger.fine("Number Of Samples: " + this.absoluteGranulePosition);
        return this.absoluteGranulePosition;
    }

    public int getCheckSum() {
        return this.checksum;
    }

    public byte getHeaderType() {
        return this.headerTypeFlag;
    }

    public List<PacketStartAndLength> getPacketList() {
        return this.packetList;
    }

    public int getPageLength() {
        logger.fine("This page length: " + this.pageLength);
        return this.pageLength;
    }

    public int getPageSequence() {
        return this.pageSequenceNumber;
    }

    public byte[] getRawHeaderData() {
        return this.rawHeaderData;
    }

    public byte[] getSegmentTable() {
        return this.segmentTable;
    }

    public int getSerialNumber() {
        return this.streamSerialNumber;
    }

    public long getStartByte() {
        return this.startByte;
    }

    public boolean isLastPacketIncomplete() {
        return this.lastPacketIncomplete;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setStartByte(long r3) {
        this.startByte = r3;
    }

    public String toString() {
        String r3 = "Ogg Page Header:isValid:" + this.isValid + ":type:" + this.headerTypeFlag + ":oggPageHeaderLength:" + this.rawHeaderData.length + ":length:" + this.pageLength + ":seqNo:" + getPageSequence() + ":packetIncomplete:" + isLastPacketIncomplete() + ":serNum:" + getSerialNumber();
        Iterator<PacketStartAndLength> r4 = getPacketList().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3 = r3 + r4.next().toString();
        goto L4
    L6:
        return r3;
    }

    public static OggPageHeader read(RandomAccessFile r8) throws IOException, CannotReadException {
        long r3 = r8.getFilePointer();
        logger.fine("Trying to read OggPage at:" + r3);
        byte[] r4 = CAPTURE_PATTERN;
        byte[] r5 = new byte[r4.length];
        r8.read(r5);
        if (Arrays.equals(r5, r4) == true) goto L11;
        r8.seek(r3);
        if (AbstractID3v2Tag.isId3Tag(r8) == false) goto L10;
        logger.warning(ErrorMessage.OGG_CONTAINS_ID3TAG.getMsg(new Object[]{Long.valueOf(r8.getFilePointer() - r3)}));
        r8.read(r5);
        if (Arrays.equals(r5, r4) == false) goto L11;
        r3 = r8.getFilePointer() - ((long) r4.length);
        goto L11
    L10:
        throw new CannotReadException(ErrorMessage.OGG_HEADER_CANNOT_BE_FOUND.getMsg(new Object[]{new String(r5)}));
    L11:
        r8.seek(26 + r3);
        int r6 = r8.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r8.seek(r3);
        byte[] r7 = new byte[r6 + 27];
        r8.read(r7);
        OggPageHeader r9 = new OggPageHeader(r7);
        r9.setStartByte(r3);
        return r9;
    }
}
