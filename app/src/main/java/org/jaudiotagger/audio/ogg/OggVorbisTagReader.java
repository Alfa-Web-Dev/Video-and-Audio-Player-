package org.jaudiotagger.audio.ogg;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;
import org.jaudiotagger.audio.ogg.util.VorbisPacketType;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentReader;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

/* JADX INFO: loaded from: classes7.dex */
public class OggVorbisTagReader {
    public static Logger logger;
    private VorbisCommentReader vorbisCommentReader;

    public static class OggVorbisHeaderSizes {
        private int commentHeaderSize;
        private long commentHeaderStartPosition;
        private List<OggPageHeader.PacketStartAndLength> packetList;
        private int setupHeaderSize;
        private long setupHeaderStartPosition;

        OggVorbisHeaderSizes(long r3, long r4, int r5, int r6, List<OggPageHeader.PacketStartAndLength> r7) {
            this.packetList = r7;
            this.commentHeaderStartPosition = r3;
            this.setupHeaderStartPosition = r4;
            this.commentHeaderSize = r5;
            this.setupHeaderSize = r6;
        }

        public int getCommentHeaderSize() {
            return this.commentHeaderSize;
        }

        public long getCommentHeaderStartPosition() {
            return this.commentHeaderStartPosition;
        }

        public int getExtraPacketDataSize() {
            Iterator<OggPageHeader.PacketStartAndLength> r3 = this.packetList.iterator();
            int r4 = 0;
        L4:
            if (r3.hasNext() == false) goto L6;
            r4 = r4 + r3.next().getLength();
            goto L4
        L6:
            return r4;
        }

        public List<OggPageHeader.PacketStartAndLength> getExtraPacketList() {
            return this.packetList;
        }

        public int getSetupHeaderSize() {
            return this.setupHeaderSize;
        }

        public long getSetupHeaderStartPosition() {
            return this.setupHeaderStartPosition;
        }
    }

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
    }

    public OggVorbisTagReader() {
        this.vorbisCommentReader = new VorbisCommentReader();
    }

    private byte[] convertToVorbisCommentPacket(OggPageHeader r5, RandomAccessFile r6) throws IOException, CannotReadException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        byte[] r4 = new byte[r5.getPacketList().get(0).getLength() - 7];
        r6.read(r4);
        r3.write(r4);
        if (r5.getPacketList().size() <= 1) goto L7;
        logger.config("Comments finish on 2nd Page because there is another packet on this page");
        return r3.toByteArray();
    L7:
        if (r5.isLastPacketIncomplete() == true) goto L10;
        logger.config("Comments finish on 2nd Page because this packet is complete");
        return r3.toByteArray();
    L10:
        logger.config("Reading next page");
        OggPageHeader r7 = OggPageHeader.read(r6);
        byte[] r8 = new byte[r7.getPacketList().get(0).getLength()];
        r6.read(r8);
        r3.write(r8);
        if (r7.getPacketList().size() > 1) goto L12;
        if (r7.isLastPacketIncomplete() == true) goto L10;
        logger.config("Comments finish on Page because this packet is complete");
        return r3.toByteArray();
    L12:
        logger.config("Comments finish on Page because there is another packet on this page");
        return r3.toByteArray();
    }

    public byte[] convertToVorbisSetupHeaderPacket(long r8, RandomAccessFile r10) throws IOException, CannotReadException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        r10.seek(r8);
        OggPageHeader r9 = OggPageHeader.read(r10);
        if (r9.getPacketList().size() <= 1) goto L5;
        r10.skipBytes(r9.getPacketList().get(0).getLength());
    L5:
        byte[] r11 = new byte[7];
        r10.read(r11);
        if (isVorbisSetupHeader(r11) == false) goto L27;
        r10.seek(r10.getFilePointer() - 7);
        if (r9.getPacketList().size() <= 1) goto L10;
        byte[] r12 = new byte[r9.getPacketList().get(1).getLength()];
        r10.read(r12);
        r3.write(r12);
    L12:
        if (r9.isLastPacketIncomplete() == true) goto L14;
    L24:
        logger.config("Setupheader finishes on this page");
        return r3.toByteArray();
    L14:
        if (r9.getPacketList().size() > 2) goto L24;
    L16:
        logger.config("Reading another page");
        OggPageHeader r13 = OggPageHeader.read(r10);
        byte[] r14 = new byte[r13.getPacketList().get(0).getLength()];
        r10.read(r14);
        r3.write(r14);
        if (r13.getPacketList().size() > 1) goto L18;
        if (r13.isLastPacketIncomplete() == true) goto L16;
        logger.config("Setupheader finish on Page because this packet is complete");
        return r3.toByteArray();
    L18:
        logger.config("Setupheader finishes on this page");
        return r3.toByteArray();
    L10:
        byte[] r15 = new byte[r9.getPacketList().get(0).getLength()];
        r10.read(r15);
        r3.write(r15);
        goto L12
    L27:
        throw new CannotReadException("Unable to find setup header(2), unable to write ogg file");
    }

    public byte[] convertToVorbisSetupHeaderPacketAndAdditionalPackets(long r8, RandomAccessFile r10) throws IOException, CannotReadException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        r10.seek(r8);
        OggPageHeader r9 = OggPageHeader.read(r10);
        if (r9.getPacketList().size() <= 1) goto L5;
        r10.skipBytes(r9.getPacketList().get(0).getLength());
    L5:
        byte[] r11 = new byte[7];
        r10.read(r11);
        if (isVorbisSetupHeader(r11) == false) goto L32;
        r10.seek(r10.getFilePointer() - 7);
        if (r9.getPacketList().size() <= 1) goto L10;
        byte[] r12 = new byte[r9.getPacketList().get(1).getLength()];
        r10.read(r12);
        r3.write(r12);
    L11:
        int r4 = 2;
        if (r9.isLastPacketIncomplete() == true) goto L14;
    L24:
        logger.config("Setupheader finishes on this page");
        if (r9.getPacketList().size() <= 2) goto L30;
    L27:
        if (r4 >= r9.getPacketList().size()) goto L30;
        byte[] r13 = new byte[r9.getPacketList().get(r4).getLength()];
        r10.read(r13);
        r3.write(r13);
        r4 = r4 + 1;
    L30:
        return r3.toByteArray();
    L14:
        if (r9.getPacketList().size() > 2) goto L24;
    L16:
        logger.config("Reading another page");
        OggPageHeader r14 = OggPageHeader.read(r10);
        byte[] r15 = new byte[r14.getPacketList().get(0).getLength()];
        r10.read(r15);
        r3.write(r15);
        if (r14.getPacketList().size() > 1) goto L18;
        if (r14.isLastPacketIncomplete() == true) goto L16;
        logger.config("Setupheader finish on Page because this packet is complete");
        return r3.toByteArray();
    L18:
        logger.config("Setupheader finishes on this page");
        return r3.toByteArray();
    L10:
        byte[] r16 = new byte[r9.getPacketList().get(0).getLength()];
        r10.read(r16);
        r3.write(r16);
        goto L11
    L32:
        throw new CannotReadException("Unable to find setup header(2), unable to write ogg file");
    }

    public boolean isVorbisCommentHeader(byte[] r5) {
        String r3 = new String(r5, 1, 6, StandardCharsets.ISO_8859_1);
        if (r5[0] == VorbisPacketType.COMMENT_HEADER.getType()) goto L5;
    L7:
        return false;
    L5:
        if (r3.equals(VorbisHeader.CAPTURE_PATTERN) == false) goto L7;
        return true;
    }

    public boolean isVorbisSetupHeader(byte[] r5) {
        String r3 = new String(r5, 1, 6, StandardCharsets.ISO_8859_1);
        if (r5[0] == VorbisPacketType.SETUP_HEADER.getType()) goto L5;
    L7:
        return false;
    L5:
        if (r3.equals(VorbisHeader.CAPTURE_PATTERN) == false) goto L7;
        return true;
    }

    public Tag read(RandomAccessFile r3) throws CannotReadException, IOException {
        logger.config("Starting to read ogg vorbis tag from file:");
        byte[] r4 = readRawPacketData(r3);
        VorbisCommentTag r5 = this.vorbisCommentReader.read(r4, true);
        logger.fine("CompletedReadCommentTag");
        return r5;
    }

    public OggVorbisHeaderSizes readOggVorbisHeaderSizes(RandomAccessFile r23) throws CannotReadException, IOException {
        logger.fine("Started to read comment and setup header sizes:");
        long r3 = r23.getFilePointer();
        ArrayList r4 = new ArrayList();
        r23.seek(r23.getFilePointer() + ((long) OggPageHeader.read(r23).getPageLength()));
        OggPageHeader r5 = OggPageHeader.read(r23);
        long r11 = r23.getFilePointer() - ((long) (r5.getSegmentTable().length + 27));
        byte[] r7 = new byte[7];
        r23.read(r7);
        if (isVorbisCommentHeader(r7) == false) goto L65;
        r23.seek(r23.getFilePointer() - 7);
        logger.config("Found start of comment header at:" + r23.getFilePointer());
        int r8 = 0;
    L5:
        List<OggPageHeader.PacketStartAndLength> r13 = r5.getPacketList();
        int r15 = r8 + r13.get(0).getLength();
        r23.skipBytes(r13.get(0).getLength());
        if (r13.size() > 1) goto L11;
        if (r5.isLastPacketIncomplete() == false) goto L11;
        r5 = OggPageHeader.read(r23);
        r8 = r15;
    L11:
        logger.config("Found end of comment:size:" + r15 + "finishes at file position:" + r23.getFilePointer());
        if (r5.getPacketList().size() != 1) goto L37;
        OggPageHeader r6 = OggPageHeader.read(r23);
        List<OggPageHeader.PacketStartAndLength> r9 = r6.getPacketList();
        OggPageHeader.PacketStartAndLength r14 = r6.getPacketList().get(0);
        byte[] r10 = new byte[7];
        r23.read(r10);
        if (isVorbisSetupHeader(r10) == false) goto L36;
        r23.seek(r23.getFilePointer() - 7);
        logger.config("Found start of vorbis setup header at file position:" + r23.getFilePointer());
        long r12 = r23.getFilePointer() - ((long) (r6.getSegmentTable().length + 27));
        int r16 = r14.getLength();
        logger.fine("Adding:" + r14.getLength() + " to setup header size");
        r23.skipBytes(r14.getLength());
        if (r9.size() <= 1) goto L18;
    L31:
        logger.config("Found end of setupheader:size:" + r16 + "finishes at:" + r23.getFilePointer());
        if (r9.size() > 1) goto L33;
    L30:
        List<OggPageHeader.PacketStartAndLength> r17 = r4;
    L34:
        long r18 = r12;
        List<OggPageHeader.PacketStartAndLength> r19 = r17;
        int r110 = r16;
    L60:
        r23.seek(r3);
        return new OggVorbisHeaderSizes(r11, r18, r15, r110, r19);
    L33:
        r17 = r9.subList(1, r9.size());
        goto L34
    L18:
        if (r6.isLastPacketIncomplete() == false) goto L31;
        OggPageHeader r20 = OggPageHeader.read(r23);
        List<OggPageHeader.PacketStartAndLength> r21 = r20.getPacketList();
    L21:
        r16 = r16 + r21.get(0).getLength();
        logger.fine("Adding:" + r21.get(0).getLength() + " to setup header size");
        r23.skipBytes(r21.get(0).getLength());
        if (r21.size() > 1) goto L27;
        if (r20.isLastPacketIncomplete() == false) goto L27;
        r20 = OggPageHeader.read(r23);
    L27:
        logger.fine("Found end of setupheader:size:" + r16 + "finishes at:" + r23.getFilePointer());
        if (r21.size() <= 1) goto L30;
        r17 = r21.subList(1, r21.size());
        goto L34
    L36:
        throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_VORBIS_HEADER_FOUND.getMsg());
    L37:
        OggPageHeader.PacketStartAndLength r22 = r5.getPacketList().get(1);
        List<OggPageHeader.PacketStartAndLength> r24 = r5.getPacketList();
        byte[] r111 = new byte[7];
        r23.read(r111);
        if (isVorbisSetupHeader(r111) == false) goto L62;
        r23.seek(r23.getFilePointer() - 7);
        Logger r112 = logger;
        StringBuilder r113 = new StringBuilder();
        r113.append("Found start of vorbis setup header at file position:");
        OggPageHeader r25 = r5;
        r113.append(r23.getFilePointer());
        r112.config(r113.toString());
        long r26 = (r23.getFilePointer() - ((long) (r25.getSegmentTable().length + 27))) - ((long) r25.getPacketList().get(0).getLength());
        int r114 = r22.getLength();
        Logger r115 = logger;
        StringBuilder r27 = new StringBuilder();
        r27.append("Adding:");
        r18 = r26;
        r27.append(r22.getLength());
        r27.append(" to setup header size");
        r115.fine(r27.toString());
        r23.skipBytes(r22.getLength());
        if (r24.size() <= 2) goto L42;
    L57:
        logger.fine("Found end of setupheader:size:" + r114 + "finishes at:" + r23.getFilePointer());
        if (r24.size() > 2) goto L59;
    L56:
        r19 = r4;
    L55:
        r110 = r114;
        goto L60
    L59:
        List<OggPageHeader.PacketStartAndLength> r28 = r24.subList(2, r24.size());
    L54:
        r19 = r28;
        goto L55
    L42:
        if (r25.isLastPacketIncomplete() == false) goto L57;
        OggPageHeader r29 = OggPageHeader.read(r23);
        List<OggPageHeader.PacketStartAndLength> r30 = r29.getPacketList();
    L45:
        r114 = r114 + r30.get(0).getLength();
        logger.fine("Adding:" + r30.get(0).getLength() + " to setup header size");
        r23.skipBytes(r30.get(0).getLength());
        if (r30.size() > 1) goto L51;
        if (r29.isLastPacketIncomplete() == false) goto L51;
        r29 = OggPageHeader.read(r23);
    L51:
        logger.fine("Found end of setupheader:size:" + r114 + "finishes at:" + r23.getFilePointer());
        if (r30.size() <= 1) goto L56;
        r28 = r30.subList(1, r30.size());
        goto L54
    L62:
        logger.warning("Expecting but got:" + new String(r111) + "at " + (r23.getFilePointer() - ((long) 7)));
        throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_VORBIS_HEADER_FOUND.getMsg());
    L65:
        throw new CannotReadException("Cannot find comment block (no vorbiscomment header)");
    }

    public int readOggVorbisRawSize(RandomAccessFile r3) throws CannotReadException, IOException {
        return readRawPacketData(r3).length + 7;
    }

    public byte[] readRawPacketData(RandomAccessFile r6) throws CannotReadException, IOException {
        logger.fine("Read 1st page");
        OggPageHeader r3 = OggPageHeader.read(r6);
        r6.seek(r6.getFilePointer() + ((long) r3.getPageLength()));
        logger.fine("Read 2nd page");
        OggPageHeader r4 = OggPageHeader.read(r6);
        byte[] r5 = new byte[7];
        r6.read(r5);
        if (isVorbisCommentHeader(r5) == false) goto L7;
        return convertToVorbisCommentPacket(r4, r6);
    L7:
        throw new CannotReadException("Cannot find comment block (no vorbiscomment header)");
    }
}
