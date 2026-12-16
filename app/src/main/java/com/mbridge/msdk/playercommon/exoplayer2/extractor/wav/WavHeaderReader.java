package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import org.jaudiotagger.audio.wav.WavRIFFHeader;

/* JADX INFO: loaded from: classes5.dex */
final class WavHeaderReader {
    private static final String TAG = "WavHeaderReader";
    private static final int TYPE_FLOAT = 3;
    private static final int TYPE_PCM = 1;
    private static final int TYPE_WAVE_FORMAT_EXTENSIBLE = 65534;

    private static final class ChunkHeader {
        public static final int SIZE_IN_BYTES = 8;
        public final int id;
        public final long size;

        private ChunkHeader(int r3, long r4) {
            this.id = r3;
            this.size = r4;
        }

        public static ChunkHeader peek(ExtractorInput r3, ParsableByteArray r4) throws IOException, InterruptedException {
            r3.peekFully(r4.data, 0, 8);
            r4.setPosition(0);
            return new ChunkHeader(r4.readInt(), r4.readLittleEndianUnsignedInt());
        }
    }

    private WavHeaderReader() {
    }

    public static WavHeader peek(ExtractorInput r17) throws IOException, InterruptedException {
        Assertions.checkNotNull(r17);
        ParsableByteArray r3 = new ParsableByteArray(16);
        if (ChunkHeader.peek(r17, r3).id == Util.getIntegerCodeForString(WavRIFFHeader.RIFF_SIGNATURE)) goto L5;
        return null;
    L5:
        int r4 = 0;
        r17.peekFully(r3.data, 0, 4);
        r3.setPosition(0);
        int r5 = r3.readInt();
        if (r5 == Util.getIntegerCodeForString(WavRIFFHeader.WAVE_SIGNATURE)) goto L9;
        Log.e(TAG, "Unsupported RIFF format: " + r5);
        return null;
    L9:
        ChunkHeader r6 = ChunkHeader.peek(r17, r3);
    L11:
        if (r6.id == Util.getIntegerCodeForString("fmt ")) goto L14;
        r17.advancePeekPosition((int) r6.size);
        r6 = ChunkHeader.peek(r17, r3);
        goto L11
    L14:
        if (r6.size < 16) goto L16;
        boolean r7 = true;
    L17:
        Assertions.checkState(r7);
        r17.peekFully(r3.data, 0, 16);
        r3.setPosition(0);
        int r8 = r3.readLittleEndianUnsignedShort();
        int r11 = r3.readLittleEndianUnsignedShort();
        int r12 = r3.readLittleEndianUnsignedIntToInt();
        int r13 = r3.readLittleEndianUnsignedIntToInt();
        int r14 = r3.readLittleEndianUnsignedShort();
        int r15 = r3.readLittleEndianUnsignedShort();
        int r9 = (r11 * r15) / 8;
        if (r14 != r9) goto L37;
        if (r8 != 1) goto L21;
    L30:
        r4 = Util.getPcmEncoding(r15);
    L29:
        int r16 = r4;
    L31:
        if (r16 != 0) goto L34;
        Log.e(TAG, "Unsupported WAV bit depth " + r15 + " for type " + r8);
        return null;
    L34:
        r17.advancePeekPosition(((int) r6.size) - 16);
        return new WavHeader(r11, r12, r13, r14, r15, r16);
    L21:
        if (r8 == 3) goto L27;
        if (r8 == 65534) goto L30;
        Log.e(TAG, "Unsupported WAV format type: " + r8);
        return null;
    L27:
        if (r15 != 32) goto L29;
        r16 = 4;
        goto L31
    L37:
        throw new ParserException("Expected block alignment: " + r9 + "; got: " + r14);
    L16:
        r7 = false;
        goto L17
    }

    public static void skipToData(ExtractorInput r7, WavHeader r8) throws IOException, InterruptedException {
        Assertions.checkNotNull(r7);
        Assertions.checkNotNull(r8);
        r7.resetPeekPosition();
        ParsableByteArray r3 = new ParsableByteArray(8);
        ChunkHeader r4 = ChunkHeader.peek(r7, r3);
    L4:
        if (r4.id == Util.getIntegerCodeForString("data")) goto L13;
        Log.w(TAG, "Ignoring unknown WAV chunk: " + r4.id);
        long r5 = r4.size + 8;
        if (r4.id != Util.getIntegerCodeForString(WavRIFFHeader.RIFF_SIGNATURE)) goto L9;
        r5 = 12;
    L9:
        if (r5 > 2147483647L) goto L12;
        r7.skipFully((int) r5);
        r4 = ChunkHeader.peek(r7, r3);
        goto L4
    L12:
        throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + r4.id);
    L13:
        r7.skipFully(8);
        r8.setDataBounds(r7.getPosition(), r4.size);
    }
}
