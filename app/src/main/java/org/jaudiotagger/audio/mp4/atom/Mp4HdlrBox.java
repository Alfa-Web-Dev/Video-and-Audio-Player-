package org.jaudiotagger.audio.mp4.atom;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4HdlrBox extends AbstractMp4Box {
    public static final int HANDLER_LENGTH = 4;
    public static final int HANDLER_POS = 8;
    public static final int ITUNES_META_HDLR_DAT_LENGTH = 26;
    public static final int NAME_LENGTH = 2;
    public static final int OTHER_FLAG_LENGTH = 3;
    public static final int RESERVED1_LENGTH = 4;
    public static final int RESERVED1_POS = 12;
    public static final int RESERVED2_LENGTH = 4;
    public static final int RESERVED3_LENGTH = 4;
    public static final int RESERVED_FLAG_LENGTH = 4;
    public static final int VERSION_FLAG_LENGTH = 1;
    private static Map<String, MediaDataType> mediaDataTypeMap;
    private String handlerType;
    private MediaDataType mediaDataType;
    private String name;
    private int reserved;

    public static final enum MediaDataType extends Enum<MediaDataType> {
        private static final /* synthetic */ MediaDataType[] $VALUES = null;
        public static final MediaDataType APPL = null;
        public static final MediaDataType CRSM = null;
        public static final MediaDataType HINT = null;
        public static final MediaDataType IPSM = null;
        public static final MediaDataType M7SM = null;
        public static final MediaDataType MDIR = null;
        public static final MediaDataType META = null;
        public static final MediaDataType MJSM = null;
        public static final MediaDataType MP7B = null;
        public static final MediaDataType MP7T = null;
        public static final MediaDataType OCSM = null;
        public static final MediaDataType ODSM = null;
        public static final MediaDataType SDSM = null;
        public static final MediaDataType SOUN = null;
        public static final MediaDataType VIDE = null;
        private String description;
        private String id;

        static {
            MediaDataType r3 = new MediaDataType("ODSM", 0, "odsm", "ObjectDescriptorStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            ODSM = r3;
            MediaDataType r4 = new MediaDataType("CRSM", 1, "crsm", "ClockReferenceStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            CRSM = r4;
            MediaDataType r5 = new MediaDataType("SDSM", 2, "sdsm", "SceneDescriptionStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            SDSM = r5;
            MediaDataType r6 = new MediaDataType("M7SM", 3, "m7sm", "MPEG7Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            M7SM = r6;
            MediaDataType r7 = new MediaDataType("OCSM", 4, "ocsm", "ObjectContentInfoStream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            OCSM = r7;
            MediaDataType r8 = new MediaDataType("IPSM", 5, "ipsm", "IPMP Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            IPSM = r8;
            MediaDataType r9 = new MediaDataType("MJSM", 6, "mjsm", "MPEG-J Stream - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            MJSM = r9;
            MediaDataType r10 = new MediaDataType("MDIR", 7, "mdir", "Apple Meta Data iTunes Reader");
            MDIR = r10;
            MediaDataType r11 = new MediaDataType("MP7B", 8, "mp7b", "MPEG-7 binary XML");
            MP7B = r11;
            MediaDataType r12 = new MediaDataType("MP7T", 9, "mp7t", "MPEG-7 XML");
            MP7T = r12;
            MediaDataType r13 = new MediaDataType("VIDE", 10, "vide", "Video Track");
            VIDE = r13;
            MediaDataType r14 = new MediaDataType("SOUN", 11, "soun", "Sound Track");
            SOUN = r14;
            MediaDataType r15 = new MediaDataType("HINT", 12, ViewHierarchyConstants.HINT_KEY, "Hint Track");
            HINT = r15;
            MediaDataType r16 = new MediaDataType("APPL", 13, "appl", "Apple specific");
            APPL = r16;
            MediaDataType r17 = new MediaDataType("META", 14, "meta", "Timed Metadata track - defined in ISO/IEC JTC1/SC29/WG11 - CODING OF MOVING PICTURES AND AUDIO");
            META = r17;
            $VALUES = new MediaDataType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17};
        }

        private MediaDataType(String r3, int r4, String r5, String r6) {
            super(r3, r4);
            this.id = r5;
            this.description = r6;
        }

        public static MediaDataType valueOf(String r3) {
            return (MediaDataType) Enum.valueOf(MediaDataType.class, r3);
        }

        public static MediaDataType[] values() {
            return (MediaDataType[]) $VALUES.clone();
        }

        public String getDescription() {
            return this.description;
        }

        public String getId() {
            return this.id;
        }
    }

    static {
        mediaDataTypeMap = new HashMap();
        MediaDataType[] r3 = MediaDataType.values();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        MediaDataType r6 = r3[r5];
        mediaDataTypeMap.put(r6.getId(), r6);
        r5 = r5 + 1;
        goto L3
    }

    public Mp4HdlrBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        this.dataBuffer = r4;
    }

    public static Mp4HdlrBox createiTunesStyleHdlrBox() {
        Mp4BoxHeader r3 = new Mp4BoxHeader(Mp4AtomIdentifier.HDLR.getFieldName());
        r3.setLength(34);
        ByteBuffer r4 = ByteBuffer.allocate(26);
        r4.put(8, (byte) 109);
        r4.put(9, (byte) 100);
        r4.put(10, (byte) 105);
        r4.put(11, (byte) 114);
        r4.put(12, (byte) 97);
        r4.put(13, (byte) 112);
        r4.put(14, (byte) 112);
        r4.put(15, (byte) 108);
        r4.rewind();
        return new Mp4HdlrBox(r3, r4);
    }

    public String getHandlerType() {
        return this.handlerType;
    }

    public MediaDataType getMediaDataType() {
        return this.mediaDataType;
    }

    public void processData() throws CannotReadException {
        ByteBuffer r3 = this.dataBuffer;
        r3.position(r3.position() + 8);
        CharsetDecoder r4 = Charset.forName("ISO-8859-1").newDecoder();
        this.handlerType = r4.decode((ByteBuffer) this.dataBuffer.slice().limit(4)).toString();     // Catch: CharacterCodingException -> L6
    L4:
        this.mediaDataType = mediaDataTypeMap.get(this.handlerType);
    }

    public String toString() {
        return "handlerType:" + this.handlerType + ":human readable:" + this.mediaDataType.getDescription();
    }
}
