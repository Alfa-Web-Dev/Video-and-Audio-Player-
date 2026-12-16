package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.util.Log;
import androidx.media3.muxer.MuxerUtil;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes5.dex */
public final class Id3Decoder implements MetadataDecoder {
    private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
    private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
    private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
    private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
    private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
    private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
    private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
    private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
    public static final int ID3_HEADER_LENGTH = 10;
    public static final int ID3_TAG = 0;
    private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
    private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
    private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
    private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
    public static final FramePredicate NO_FRAMES_PREDICATE = null;
    private static final String TAG = "Id3Decoder";
    private final FramePredicate framePredicate;

    public interface FramePredicate {
        boolean evaluate(int r3, int r4, int r5, int r6, int r7);
    }

    private static final class Id3Header {
        private final int framesSize;
        private final boolean isUnsynchronized;
        private final int majorVersion;

        public Id3Header(int r3, boolean r4, int r5) {
            this.majorVersion = r3;
            this.isUnsynchronized = r4;
            this.framesSize = r5;
        }

        static /* synthetic */ int access$000(Id3Header r3) {
            return r3.majorVersion;
        }

        static /* synthetic */ int access$100(Id3Header r3) {
            return r3.framesSize;
        }

        static /* synthetic */ boolean access$200(Id3Header r3) {
            return r3.isUnsynchronized;
        }
    }

    static {
        NO_FRAMES_PREDICATE = new AnonymousClass1();
        ID3_TAG = Util.getIntegerCodeForString(AbstractID3v2Tag.TAGID);
    }

    public Id3Decoder() {
        this(null);
    }

    private static byte[] copyOfRangeIfValid(byte[] r3, int r4, int r5) {
        if (r5 > r4) goto L6;
        return new byte[0];
    L6:
        return Arrays.copyOfRange(r3, r4, r5);
    }

    private static ApicFrame decodeApicFrame(ParsableByteArray r7, int r8, int r9) throws UnsupportedEncodingException {
        int r3 = r7.readUnsignedByte();
        String r4 = getCharsetName(r3);
        int r10 = r8 - 1;
        byte[] r5 = new byte[r10];
        r7.readBytes(r5, 0, r10);
        if (r9 != 2) goto L8;
        String r11 = "image/" + Util.toLowerInvariant(new String(r5, 0, 3, "ISO-8859-1"));
        if (ImageFormats.MIME_TYPE_JPG.equals(r11) == false) goto L7;
        r11 = "image/jpeg";
    L7:
        int r12 = 2;
    L11:
        int r6 = r5[r12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r13 = r12 + 2;
        int r14 = indexOfEos(r5, r13, r3);
        return new ApicFrame(r11, new String(r5, r13, r14 - r13, r4), r6, copyOfRangeIfValid(r5, r14 + delimiterLength(r3), r10));
    L8:
        r12 = indexOfZeroByte(r5, 0);
        r11 = Util.toLowerInvariant(new String(r5, 0, r12, "ISO-8859-1"));
        if (r11.indexOf(47) != (-1)) goto L11;
        r11 = "image/" + r11;
        goto L11
    }

    private static BinaryFrame decodeBinaryFrame(ParsableByteArray r3, int r4, String r5) {
        byte[] r6 = new byte[r4];
        r3.readBytes(r6, 0, r4);
        return new BinaryFrame(r5, r6);
    }

    private static ChapterFrame decodeChapterFrame(ParsableByteArray r14, int r15, int r16, boolean r17, int r18, FramePredicate r19) throws UnsupportedEncodingException {
        int r3 = r14.getPosition();
        int r4 = indexOfZeroByte(r14.data, r3);
        String r5 = new String(r14.data, r3, r4 - r3, "ISO-8859-1");
        r14.setPosition(r4 + 1);
        int r6 = r14.readInt();
        int r7 = r14.readInt();
        long r8 = r14.readUnsignedInt();
        if (r8 != MuxerUtil.UNSIGNED_INT_MAX_VALUE) goto L5;
        r8 = -1;
    L5:
        long r11 = r14.readUnsignedInt();
        if (r11 != MuxerUtil.UNSIGNED_INT_MAX_VALUE) goto L8;
        long r9 = -1;
    L9:
        ArrayList r10 = new ArrayList();
        int r12 = r3 + r15;
    L11:
        if (r14.getPosition() >= r12) goto L15;
        Id3Frame r13 = decodeFrame(r16, r14, r17, r18, r19);
        if (r13 == null) goto L11;
        r10.add(r13);
        goto L11
    L15:
        Id3Frame[] r110 = new Id3Frame[r10.size()];
        r10.toArray(r110);
        return new ChapterFrame(r5, r6, r7, r8, r9, r110);
    L8:
        r9 = r11;
        goto L9
    }

    private static ChapterTocFrame decodeChapterTOCFrame(ParsableByteArray r14, int r15, int r16, boolean r17, int r18, FramePredicate r19) throws UnsupportedEncodingException {
        int r3 = r14.getPosition();
        int r4 = indexOfZeroByte(r14.data, r3);
        String r5 = new String(r14.data, r3, r4 - r3, "ISO-8859-1");
        r14.setPosition(r4 + 1);
        int r6 = r14.readUnsignedByte();
        int r7 = 0;
        if ((r6 & 2) == 0) goto L5;
        boolean r8 = true;
    L7:
        if ((r6 & 1) == 0) goto L9;
        boolean r9 = true;
    L10:
        int r10 = r14.readUnsignedByte();
        String[] r11 = new String[r10];
    L11:
        if (r7 >= r10) goto L13;
        int r12 = r14.getPosition();
        int r13 = indexOfZeroByte(r14.data, r12);
        r11[r7] = new String(r14.data, r12, r13 - r12, "ISO-8859-1");
        r14.setPosition(r13 + 1);
        r7 = r7 + 1;
        goto L11
    L13:
        ArrayList r20 = new ArrayList();
        int r21 = r3 + r15;
    L15:
        if (r14.getPosition() >= r21) goto L19;
        Id3Frame r110 = decodeFrame(r16, r14, r17, r18, r19);
        if (r110 == null) goto L15;
        r20.add(r110);
        goto L15
    L19:
        Id3Frame[] r111 = new Id3Frame[r20.size()];
        r20.toArray(r111);
        return new ChapterTocFrame(r5, r8, r9, r11, r111);
    L9:
        r9 = false;
        goto L10
    L5:
        r8 = false;
        goto L7
    }

    private static CommentFrame decodeCommentFrame(ParsableByteArray r7, int r8) throws UnsupportedEncodingException {
        if (r8 >= 4) goto L6;
        return null;
    L6:
        int r3 = r7.readUnsignedByte();
        String r4 = getCharsetName(r3);
        byte[] r5 = new byte[3];
        r7.readBytes(r5, 0, 3);
        String r6 = new String(r5, 0, 3);
        int r9 = r8 - 4;
        byte[] r10 = new byte[r9];
        r7.readBytes(r10, 0, r9);
        int r11 = indexOfEos(r10, 0, r3);
        String r12 = new String(r10, 0, r11, r4);
        int r13 = r11 + delimiterLength(r3);
        return new CommentFrame(r6, r12, decodeStringIfValid(r10, r13, indexOfEos(r10, r13, r3), r4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9, types: [com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [int] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static Id3Frame decodeFrame(int r18, ParsableByteArray r19, boolean r20, int r21, FramePredicate r22) {
        int r3 = r18;
        ParsableByteArray r6 = r19;
        int r4 = r6.readUnsignedByte();
        int r5 = r6.readUnsignedByte();
        int r7 = r6.readUnsignedByte();
        boolean r8 = false;
        if (r3 < 3) goto L5;
        int r9 = r6.readUnsignedByte();
    L7:
        if (r3 != 4) goto L12;
        int r10 = r6.readUnsignedIntToInt();
        if (r20 == true) goto L11;
        r10 = (((r10 >> 24) & 255) << 21) | (((r10 & 255) | (((r10 >> 8) & 255) << 7)) | (((r10 >> 16) & 255) << 14));
    L11:
        int r11 = r10;
        if (r3 < 3) goto L17;
        int r12 = r6.readUnsignedShort();
    L19:
        if (r4 != 0) goto L27;
        if (r5 != 0) goto L27;
        if (r7 != 0) goto L27;
        if (r9 != 0) goto L27;
        if (r11 != 0) goto L27;
        if (r12 != 0) goto L27;
        r6.setPosition(r6.limit());
        return null;
    L27:
        int r13 = r6.getPosition() + r11;
        if (r13 <= r6.limit()) goto L31;
        Log.w(TAG, "Frame size exceeds remaining tag data");
        r6.setPosition(r6.limit());
        return null;
    L31:
        if (r22 == null) goto L36;
        boolean r15 = r22.evaluate(r3, r4, r5, r7, r9);
        r3 = r3;
        ?? r14 = r5;
        if (r15 == true) goto L38;
        r6.setPosition(r13);
        return null;
    L38:
        if (r3 == 3) goto L40;
        if (r3 == 4) goto L54;
        boolean r16 = false;
        boolean r17 = false;
        ?? r110 = 0;
        boolean r111 = false;
    L75:
        if (r8 == true) goto L176;
        if (r110 != 0) goto L176;
        if (r16 == false) goto L80;
        r11 = r11 - 1;
        r6.skipBytes(1);
    L80:
        if (r17 == false) goto L82;
        r11 = r11 - 4;
        r6.skipBytes(4);
    L82:
        if (r111 == false) goto L181;
        r11 = removeUnsynchronization(r6, r11);
    L181:
        if (r4 != 84) goto L94;
        if (r14 != 88) goto L94;
        if (r7 != 88) goto L94;
        if (r3 == 2) goto L90;
        if (r9 != 88) goto L94;
    L90:
        Id3Frame r23 = decodeTxxxFrame(r6, r11);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
    L96:
        ?? r112 = 0;
    L97:
        int r113 = r9;
        r14 = r6;
        ?? r24 = r14;
        r110 = r112;
    L167:
        if (r23 != null) goto L169;
        Log.w(TAG, "Failed to decode frame: id=" + getFrameId(r3, r4, r24, r7, r113) + ", frameSize=" + r11);     // Catch: Throwable -> L164 UnsupportedEncodingException -> L178
    L169:
        r14.setPosition(r13);
        return r23;
    L94:
        if (r4 != 84) goto L99;
        r23 = decodeTextInformationFrame(r6, r11, getFrameId(r3, r4, r14, r7, r9));     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
        goto L96
    L99:
        if (r4 != 87) goto L105;
        if (r14 != 88) goto L105;
        if (r7 != 88) goto L105;
        if (r3 == 2) goto L104;
        if (r9 != 88) goto L105;
    L104:
        r23 = decodeWxxxFrame(r6, r11);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
    L105:
        if (r4 != 87) goto L108;
        r23 = decodeUrlLinkFrame(r6, r11, getFrameId(r3, r4, r14, r7, r9));     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
        goto L96
    L108:
        if (r4 != 80) goto L116;
        if (r14 != 82) goto L116;
        if (r7 != 73) goto L116;
        if (r9 != 86) goto L116;
        r23 = decodePrivFrame(r6, r11);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
    L116:
        if (r4 == 71) goto L118;
    L125:
        r110 = 0;
        if (r3 != 2) goto L131;
        if (r4 != 80) goto L138;
        if (r14 != 73) goto L138;
        if (r7 != 67) goto L138;
    L135:
        r23 = decodeApicFrame(r6, r11, r3);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L137
    L136:
        r112 = r110;
    L138:
        if (r4 != 67) goto L146;
        if (r14 != 79) goto L146;
        if (r7 != 77) goto L146;
        if (r9 == 77) goto L144;
        if (r3 != 2) goto L146;
    L144:
        r23 = decodeCommentFrame(r6, r11);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L137
    L146:
        if (r4 == 67) goto L148;
    L157:
        ?? r25 = r14;
        r7 = r7;
        r11 = r11;
        r113 = r9;
        if (r4 != 67) goto L166;
        if (r25 != 84) goto L166;
        if (r7 != 79) goto L166;
        if (r113 != 67) goto L166;
        r3 = r18;
        ParsableByteArray r26 = r19;
        r23 = decodeChapterTOCFrame(r26, r11, r3, r20, r21, r22);     // Catch: Throwable -> L164 UnsupportedEncodingException -> L178
        r14 = r26;
        r24 = r25;
        r110 = r110;
    L166:
        r3 = r18;
        ParsableByteArray r27 = r19;
        r23 = decodeBinaryFrame(r27, r11, getFrameId(r3, r4, r25, r7, r113));     // Catch: Throwable -> L164 UnsupportedEncodingException -> L178
        r14 = r27;
        r24 = r25;
        r110 = r110;
        goto L167
    L148:
        if (r14 != 72) goto L157;
        if (r7 != 65) goto L157;
        if (r9 != 80) goto L157;
        r24 = r14;
        r7 = r7;
        r11 = r11;
        r113 = r9;
        r23 = decodeChapterFrame(r6, r11, r3, r20, r21, r22);     // Catch: Throwable -> L154 UnsupportedEncodingException -> L156
        r3 = r18;
        r14 = r19;
        r110 = r110;
        goto L167
    L156:
        r14 = r19;
    L154:
        th = th;
        ?? r28 = r19;
    L174:
        r28.setPosition(r13);
        throw th;
    L131:
        if (r4 != 65) goto L138;
        if (r14 != 80) goto L138;
        if (r7 != 73) goto L138;
        if (r9 != 67) goto L138;
    L137:
        r14 = r6;
        goto L171
    L118:
        if (r14 != 69) goto L125;
        if (r7 != 79) goto L125;
        if (r9 == 66) goto L123;
        if (r3 != 2) goto L125;
    L123:
        r23 = decodeGeobFrame(r6, r11);     // Catch: Throwable -> L91 UnsupportedEncodingException -> L93
    L93:
        r14 = r6;
        r110 = 0;
    L164:
        th = th;
        r28 = r14;
    L91:
        th = th;
        r28 = r6;
    L171:
        Log.w(TAG, "Unsupported character encoding");     // Catch: Throwable -> L164
        r14.setPosition(r13);
        return r110;
    L176:
        Log.w(TAG, "Skipping unsupported compressed or encrypted frame");
        r6.setPosition(r13);
        return null;
    L54:
        if ((r12 & 64) == 0) goto L56;
        r16 = true;
    L58:
        if ((r12 & 8) == 0) goto L60;
        boolean r114 = true;
    L62:
        if ((r12 & 4) == 0) goto L64;
        boolean r115 = true;
    L66:
        if ((r12 & 2) == 0) goto L68;
        r111 = true;
    L70:
        if ((r12 & 1) == 0) goto L73;
        r17 = true;
    L72:
        r8 = r114;
        r110 = r115;
        goto L75
    L73:
        r17 = false;
        goto L72
    L68:
        r111 = false;
        goto L70
    L64:
        r115 = false;
        goto L66
    L60:
        r114 = false;
        goto L62
    L56:
        r16 = false;
        goto L58
    L40:
        if ((r12 & 128) == 0) goto L42;
        boolean r29 = true;
    L44:
        if ((r12 & 64) == 0) goto L46;
        boolean r116 = true;
    L48:
        if ((r12 & 32) == 0) goto L50;
        boolean r117 = true;
    L51:
        r111 = false;
        r8 = r29;
        r110 = r116;
        r16 = r117;
        r17 = r8;
        goto L75
    L50:
        r117 = false;
        goto L51
    L46:
        r116 = false;
        goto L48
    L42:
        r29 = false;
        goto L44
    L36:
        r14 = r5;
        goto L38
    L17:
        r12 = 0;
        goto L19
    L12:
        if (r3 != 3) goto L14;
        r10 = r6.readUnsignedIntToInt();
        goto L11
    L14:
        r10 = r6.readUnsignedInt24();
        goto L11
    L5:
        r9 = 0;
        goto L7
    }

    private static GeobFrame decodeGeobFrame(ParsableByteArray r6, int r7) throws UnsupportedEncodingException {
        int r3 = r6.readUnsignedByte();
        String r4 = getCharsetName(r3);
        int r8 = r7 - 1;
        byte[] r5 = new byte[r8];
        r6.readBytes(r5, 0, r8);
        int r9 = indexOfZeroByte(r5, 0);
        String r10 = new String(r5, 0, r9, "ISO-8859-1");
        int r11 = r9 + 1;
        int r12 = indexOfEos(r5, r11, r3);
        String r13 = decodeStringIfValid(r5, r11, r12, r4);
        int r14 = r12 + delimiterLength(r3);
        int r15 = indexOfEos(r5, r14, r3);
        return new GeobFrame(r10, r13, decodeStringIfValid(r5, r14, r15, r4), copyOfRangeIfValid(r5, r15 + delimiterLength(r3), r8));
    }

    private static Id3Header decodeHeader(ParsableByteArray r8) {
        if (r8.bytesLeft() >= 10) goto L6;
        Log.w(TAG, "Data too short to be an ID3 tag");
        return null;
    L6:
        int r3 = r8.readUnsignedInt24();
        if (r3 == ID3_TAG) goto L10;
        Log.w(TAG, "Unexpected first three bytes of ID3 tag header: " + r3);
        return null;
    L10:
        int r4 = r8.readUnsignedByte();
        boolean r5 = true;
        r8.skipBytes(1);
        int r6 = r8.readUnsignedByte();
        int r7 = r8.readSynchSafeInt();
        if (r4 != 2) goto L17;
        if ((r6 & 64) == 0) goto L28;
        Log.w(TAG, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
        return null;
    L28:
        if (r4 < 4) goto L30;
    L32:
        r5 = false;
    L34:
        return new Id3Header(r4, r5, r7);
    L30:
        if ((r6 & 128) == 0) goto L32;
    L17:
        if (r4 == 3) goto L19;
        if (r4 == 4) goto L23;
        Log.w(TAG, "Skipped ID3 tag with unsupported majorVersion=" + r4);
        return null;
    L23:
        if ((r6 & 64) == 0) goto L26;
        int r9 = r8.readSynchSafeInt();
        r8.skipBytes(r9 - 4);
        r7 = r7 - r9;
    L26:
        if ((r6 & 16) == 0) goto L28;
        r7 = r7 - 10;
        goto L28
    L19:
        if ((r6 & 64) == 0) goto L28;
        int r10 = r8.readInt();
        r8.skipBytes(r10);
        r7 = r7 - (r10 + 4);
        goto L28
    }

    private static PrivFrame decodePrivFrame(ParsableByteArray r4, int r5) throws UnsupportedEncodingException {
        byte[] r3 = new byte[r5];
        r4.readBytes(r3, 0, r5);
        int r6 = indexOfZeroByte(r3, 0);
        return new PrivFrame(new String(r3, 0, r6, "ISO-8859-1"), copyOfRangeIfValid(r3, r6 + 1, r5));
    }

    private static String decodeStringIfValid(byte[] r3, int r4, int r5, String r6) throws UnsupportedEncodingException {
        if (r5 > r4) goto L4;
        return "";
    L4:
        if (r5 <= r3.length) goto L7;
        return "";
    L7:
        return new String(r3, r4, r5 - r4, r6);
    }

    private static TextInformationFrame decodeTextInformationFrame(ParsableByteArray r5, int r6, String r7) throws UnsupportedEncodingException {
        if (r6 >= 1) goto L5;
        return null;
    L5:
        int r3 = r5.readUnsignedByte();
        String r4 = getCharsetName(r3);
        int r8 = r6 - 1;
        byte[] r9 = new byte[r8];
        r5.readBytes(r9, 0, r8);
        return new TextInformationFrame(r7, null, new String(r9, 0, indexOfEos(r9, 0, r3), r4));
    }

    private static TextInformationFrame decodeTxxxFrame(ParsableByteArray r4, int r5) throws UnsupportedEncodingException {
        if (r5 >= 1) goto L6;
        return null;
    L6:
        int r3 = r4.readUnsignedByte();
        String r6 = getCharsetName(r3);
        int r7 = r5 - 1;
        byte[] r8 = new byte[r7];
        r4.readBytes(r8, 0, r7);
        int r9 = indexOfEos(r8, 0, r3);
        String r10 = new String(r8, 0, r9, r6);
        int r11 = r9 + delimiterLength(r3);
        return new TextInformationFrame("TXXX", r10, decodeStringIfValid(r8, r11, indexOfEos(r8, r11, r3), r6));
    }

    private static UrlLinkFrame decodeUrlLinkFrame(ParsableByteArray r3, int r4, String r5) throws UnsupportedEncodingException {
        byte[] r6 = new byte[r4];
        r3.readBytes(r6, 0, r4);
        return new UrlLinkFrame(r5, null, new String(r6, 0, indexOfZeroByte(r6, 0), "ISO-8859-1"));
    }

    private static UrlLinkFrame decodeWxxxFrame(ParsableByteArray r4, int r5) throws UnsupportedEncodingException {
        if (r5 >= 1) goto L6;
        return null;
    L6:
        int r3 = r4.readUnsignedByte();
        String r6 = getCharsetName(r3);
        int r7 = r5 - 1;
        byte[] r8 = new byte[r7];
        r4.readBytes(r8, 0, r7);
        int r9 = indexOfEos(r8, 0, r3);
        String r10 = new String(r8, 0, r9, r6);
        int r11 = r9 + delimiterLength(r3);
        return new UrlLinkFrame("WXXX", r10, decodeStringIfValid(r8, r11, indexOfZeroByte(r8, r11), "ISO-8859-1"));
    }

    private static int delimiterLength(int r3) {
        if (r3 != 0) goto L4;
        return 1;
    L4:
        if (r3 == 3) goto L10;
        return 2;
    L10:
        return 1;
    }

    private static String getCharsetName(int r3) {
        if (r3 != 1) goto L5;
        return "UTF-16";
    L5:
        if (r3 != 2) goto L7;
        return "UTF-16BE";
    L7:
        if (r3 == 3) goto L10;
        return "ISO-8859-1";
    L10:
        return "UTF-8";
    }

    private static String getFrameId(int r3, int r4, int r5, int r6, int r7) {
        if (r3 != 2) goto L7;
        return String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)});
    L7:
        return String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7)});
    }

    private static int indexOfEos(byte[] r3, int r4, int r5) {
        int r6 = indexOfZeroByte(r3, r4);
        if (r5 != 0) goto L5;
    L17:
        return r6;
    L5:
        if (r5 == 3) goto L17;
    L8:
        if (r6 >= (r3.length - 1)) goto L16;
        if ((r6 % 2) != 0) goto L14;
        if (r3[r6 + 1] != 0) goto L14;
        return r6;
    L14:
        r6 = indexOfZeroByte(r3, r6 + 1);
        goto L8
    L16:
        return r3.length;
    }

    private static int indexOfZeroByte(byte[] r3, int r4) {
    L3:
        if (r4 >= r3.length) goto L9;
        if (r3[r4] == 0) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L9:
        return r3.length;
    }

    private static int removeUnsynchronization(ParsableByteArray r4, int r5) {
        byte[] r3 = r4.data;
        int r6 = r4.getPosition();
    L3:
        int r7 = r6 + 1;
        if (r7 >= r5) goto L11;
        if ((r3[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L10;
        if (r3[r7] != 0) goto L10;
        System.arraycopy(r3, r6 + 2, r3, r7, (r5 - r6) - 2);
        r5 = r5 - 1;
    L10:
        r6 = r7;
        goto L3
    L11:
        return r5;
    }

    private static boolean validateFrames(ParsableByteArray r18, int r19, int r20, boolean r21) {
        int r3 = r18.getPosition();
    L63:
        boolean r4 = true;
        if (r18.bytesLeft() < r20) goto L59;
        if (r19 < 3) goto L10;
        int r7 = r18.readInt();     // Catch: Throwable -> L8
        long r8 = r18.readUnsignedInt();     // Catch: Throwable -> L8
        int r10 = r18.readUnsignedShort();     // Catch: Throwable -> L8
    L13:
        if (r7 != 0) goto L20;
        if (r8 != 0) goto L20;
        if (r10 != 0) goto L20;
        r18.setPosition(r3);
        return true;
    L20:
        if (r19 != 4) goto L27;
        if (r21 == true) goto L27;
        if ((8421504 & r8) != 0) goto L24;
        r8 = (((r8 >> 24) & 255) << 21) | (((r8 & 255) | (((r8 >> 8) & 255) << 7)) | (((r8 >> 16) & 255) << 14));
        goto L27
    L24:
        r18.setPosition(r3);
        return false;
    L27:
        if (r19 == 4) goto L29;
        if (r19 == 3) goto L37;
        int r5 = 0;
        r4 = false;
    L45:
        if (r4 == false) goto L48;
        r5 = r5 + 4;
    L48:
        if (r8 < r5) goto L49;
        if (r18.bytesLeft() < r8) goto L54;
        r18.skipBytes((int) r8);     // Catch: Throwable -> L8
        goto L63
    L54:
        r18.setPosition(r3);
        return false;
    L49:
        r18.setPosition(r3);
        return false;
    L37:
        if ((r10 & 32) == 0) goto L39;
        r5 = 1;
    L41:
        if ((r10 & 128) != 0) goto L45;
    L43:
        r4 = false;
        goto L45
    L39:
        r5 = 0;
        goto L41
    L29:
        if ((r10 & 64) == 0) goto L31;
        r5 = 1;
    L33:
        if ((r10 & 1) == 0) goto L43;
    L31:
        r5 = 0;
        goto L33
    L10:
        r7 = r18.readUnsignedInt24();     // Catch: Throwable -> L8
        r8 = r18.readUnsignedInt24();     // Catch: Throwable -> L8
        r10 = 0;
        goto L13
    L59:
        r18.setPosition(r3);
        return true;
    L8:
        th = move-exception;
        r18.setPosition(r3);
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.MetadataDecoder
    public Metadata decode(MetadataInputBuffer r3) {
        ByteBuffer r4 = r3.data;
        return decode(r4.array(), r4.limit());
    }

    public Id3Decoder(FramePredicate r3) {
        this.framePredicate = r3;
    }

    public Metadata decode(byte[] r7, int r8) {
        ArrayList r3 = new ArrayList();
        ParsableByteArray r4 = new ParsableByteArray(r7, r8);
        Id3Header r9 = decodeHeader(r4);
        if (r9 != null) goto L5;
        return null;
    L5:
        int r5 = r4.getPosition();
        if (Id3Header.access$000(r9) != 2) goto L8;
        int r6 = 6;
    L9:
        int r10 = Id3Header.access$100(r9);
        if (Id3Header.access$200(r9) == false) goto L12;
        r10 = removeUnsynchronization(r4, Id3Header.access$100(r9));
    L12:
        r4.setLimit(r5 + r10);
        boolean r11 = false;
        if (validateFrames(r4, Id3Header.access$000(r9), r6, false) == true) goto L22;
        if (Id3Header.access$000(r9) == 4) goto L17;
    L19:
        Log.w(TAG, "Failed to validate ID3 tag with majorVersion=" + Id3Header.access$000(r9));
        return null;
    L17:
        if (validateFrames(r4, 4, r6, true) == false) goto L19;
        r11 = true;
    L22:
        if (r4.bytesLeft() < r6) goto L27;
        Id3Frame r12 = decodeFrame(Id3Header.access$000(r9), r4, r11, r6, this.framePredicate);
        if (r12 == null) goto L22;
        r3.add(r12);
        goto L22
    L27:
        return new Metadata(r3);
    L8:
        r6 = 10;
        goto L9
    }
}
