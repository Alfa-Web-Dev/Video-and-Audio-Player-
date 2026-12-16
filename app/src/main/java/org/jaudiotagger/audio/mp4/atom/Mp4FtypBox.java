package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.exceptions.CannotReadException;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4FtypBox extends AbstractMp4Box {
    private static final int COMPATIBLE_BRAND_LENGTH = 4;
    private static final int MAJOR_BRAND_LENGTH = 4;
    private static final int MAJOR_BRAND_POS = 0;
    private static final int MAJOR_BRAND_VERSION_LENGTH = 4;
    private static final int MAJOR_BRAND_VERSION_POS = 4;
    private List<String> compatibleBrands;
    private String majorBrand;
    private int majorBrandVersion;

    public static final enum Brand extends Enum<Brand> {
        private static final /* synthetic */ Brand[] $VALUES = null;
        public static final Brand AES_ENCRYPTED_AUDIO = null;
        public static final Brand APPLE_AAC_AUDIO = null;
        public static final Brand APPLE_AUDIO = null;
        public static final Brand APPLE_AUDIO_ONLY = null;
        public static final Brand ISO14496_12_BASE_MEDIA = null;
        public static final Brand ISO14496_12_MPEG7_METADATA = null;
        public static final Brand ISO14496_1_BASE_MEDIA = null;
        public static final Brand ISO14496_1_VERSION_1 = null;
        public static final Brand ISO14496_1_VERSION_2 = null;
        public static final Brand JVT_AVC = null;
        public static final Brand QUICKTIME_MOVIE = null;
        public static final Brand THREEG_MOBILE_MP4 = null;
        private String description;
        private String id;

        static {
            Brand r3 = new Brand("ISO14496_1_BASE_MEDIA", 0, "isom", "ISO 14496-1");
            ISO14496_1_BASE_MEDIA = r3;
            Brand r4 = new Brand("ISO14496_12_BASE_MEDIA", 1, "iso2", "ISO 14496-12");
            ISO14496_12_BASE_MEDIA = r4;
            Brand r5 = new Brand("ISO14496_1_VERSION_1", 2, "mp41", "ISO 14496-1");
            ISO14496_1_VERSION_1 = r5;
            Brand r6 = new Brand("ISO14496_1_VERSION_2", 3, "mp42", "ISO 14496-2:Multi track with BIFS scenes");
            ISO14496_1_VERSION_2 = r6;
            Brand r7 = new Brand("QUICKTIME_MOVIE", 4, "qt  ", "Original Quicktime");
            QUICKTIME_MOVIE = r7;
            Brand r8 = new Brand("JVT_AVC", 5, "avc1", "JVT");
            JVT_AVC = r8;
            Brand r9 = new Brand("THREEG_MOBILE_MP4", 6, "MPA ", "3G Mobile");
            THREEG_MOBILE_MP4 = r9;
            Brand r10 = new Brand("APPLE_AAC_AUDIO", 7, "M4P ", "Apple Audio");
            APPLE_AAC_AUDIO = r10;
            Brand r11 = new Brand("AES_ENCRYPTED_AUDIO", 8, "M4B ", "Apple encrypted Audio");
            AES_ENCRYPTED_AUDIO = r11;
            Brand r12 = new Brand("APPLE_AUDIO", 9, "mp71", "Apple Audio");
            APPLE_AUDIO = r12;
            Brand r13 = new Brand("ISO14496_12_MPEG7_METADATA", 10, "mp71", "MAIN_SYNTHESIS");
            ISO14496_12_MPEG7_METADATA = r13;
            Brand r14 = new Brand("APPLE_AUDIO_ONLY", 11, "M4A ", "M4A Audio");
            APPLE_AUDIO_ONLY = r14;
            $VALUES = new Brand[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
        }

        private Brand(String r3, int r4, String r5, String r6) {
            super(r3, r4);
            this.id = r5;
            this.description = r6;
        }

        public static Brand valueOf(String r3) {
            return (Brand) Enum.valueOf(Brand.class, r3);
        }

        public static Brand[] values() {
            return (Brand[]) $VALUES.clone();
        }

        public String getDescription() {
            return this.description;
        }

        public String getId() {
            return this.id;
        }
    }

    public Mp4FtypBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.compatibleBrands = new ArrayList();
        this.header = r3;
        this.dataBuffer = r4;
        r4.order(ByteOrder.BIG_ENDIAN);
    }

    public List<String> getCompatibleBrands() {
        return this.compatibleBrands;
    }

    public String getMajorBrand() {
        return this.majorBrand;
    }

    public int getMajorBrandVersion() {
        return this.majorBrandVersion;
    }

    public void processData() throws CannotReadException {
        CharsetDecoder r3 = Charset.forName("ISO-8859-1").newDecoder();
        this.majorBrand = r3.decode((ByteBuffer) this.dataBuffer.slice().limit(4)).toString();     // Catch: CharacterCodingException -> L15
    L4:
        ByteBuffer r4 = this.dataBuffer;
        r4.position(r4.position() + 4);
        this.majorBrandVersion = this.dataBuffer.getInt();
    L6:
        if (this.dataBuffer.position() >= this.dataBuffer.limit()) goto L14;
        if ((this.dataBuffer.limit() - this.dataBuffer.position()) < 4) goto L25;
        CodingErrorAction r5 = CodingErrorAction.REPORT;
        r3.onMalformedInput(r5);
        r3.onMalformedInput(r5);
        String r6 = r3.decode((ByteBuffer) this.dataBuffer.slice().limit(4)).toString();     // Catch: CharacterCodingException -> L16
        if (r6.equals("\u0000\u0000\u0000\u0000") == true) goto L13;
        this.compatibleBrands.add(r6);     // Catch: CharacterCodingException -> L16
    L13:
        ByteBuffer r7 = this.dataBuffer;
        r7.position(r7.position() + 4);
        goto L6
    L25:
        return;
    }

    public String toString() {
        String r3 = "Major Brand:" + this.majorBrand + "Version:" + this.majorBrandVersion;
        if (this.compatibleBrands.size() <= 0) goto L11;
        String r4 = r3 + "Compatible:";
        Iterator<String> r5 = this.compatibleBrands.iterator();
    L6:
        if (r5.hasNext() == false) goto L9;
        r4 = (r4 + r5.next()) + ",";
        goto L6
    L9:
        return r4.substring(0, r4.length() - 1);
    L11:
        return r3;
    }
}
