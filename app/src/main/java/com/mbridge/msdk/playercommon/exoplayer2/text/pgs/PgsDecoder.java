package com.mbridge.msdk.playercommon.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes5.dex */
public final class PgsDecoder extends SimpleSubtitleDecoder {
    private static final byte INFLATE_HEADER = 120;
    private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
    private static final int SECTION_TYPE_END = 128;
    private static final int SECTION_TYPE_IDENTIFIER = 22;
    private static final int SECTION_TYPE_PALETTE = 20;
    private final ParsableByteArray buffer;
    private final CueBuilder cueBuilder;
    private byte[] inflatedData;
    private int inflatedDataSize;
    private Inflater inflater;

    private static final class CueBuilder {
        private final ParsableByteArray bitmapData;
        private int bitmapHeight;
        private int bitmapWidth;
        private int bitmapX;
        private int bitmapY;
        private final int[] colors;
        private boolean colorsSet;
        private int planeHeight;
        private int planeWidth;

        public CueBuilder() {
            this.bitmapData = new ParsableByteArray();
            this.colors = new int[256];
        }

        static /* synthetic */ void access$000(CueBuilder r3, ParsableByteArray r4, int r5) {
            r3.parsePaletteSection(r4, r5);
        }

        static /* synthetic */ void access$100(CueBuilder r3, ParsableByteArray r4, int r5) {
            r3.parseBitmapSection(r4, r5);
        }

        static /* synthetic */ void access$200(CueBuilder r3, ParsableByteArray r4, int r5) {
            r3.parseIdentifierSection(r4, r5);
        }

        private void parseBitmapSection(ParsableByteArray r4, int r5) {
            if (r5 < 4) goto L25;
            r4.skipBytes(3);
            if ((r4.readUnsignedByte() & 128) == 0) goto L8;
            boolean r3 = true;
        L9:
            int r6 = r5 - 4;
            if (r3 == true) goto L12;
        L18:
            int r7 = this.bitmapData.getPosition();
            int r8 = this.bitmapData.limit();
            if (r7 >= r8) goto L23;
            if (r6 <= 0) goto L24;
            int r9 = Math.min(r6, r8 - r7);
            r4.readBytes(this.bitmapData.data, r7, r9);
            this.bitmapData.setPosition(r7 + r9);
            return;
        L24:
            return;
        L23:
            return;
        L12:
            if (r6 < 7) goto L26;
            int r10 = r4.readUnsignedInt24();
            if (r10 < 4) goto L27;
            this.bitmapWidth = r4.readUnsignedShort();
            this.bitmapHeight = r4.readUnsignedShort();
            this.bitmapData.reset(r10 - 4);
            r6 = r5 - 11;
            goto L18
        L27:
            return;
        L26:
            return;
        L8:
            r3 = false;
            goto L9
        }

        private void parseIdentifierSection(ParsableByteArray r3, int r4) {
            if (r4 >= 19) goto L5;
            return;
        L5:
            this.planeWidth = r3.readUnsignedShort();
            this.planeHeight = r3.readUnsignedShort();
            r3.skipBytes(11);
            this.bitmapX = r3.readUnsignedShort();
            this.bitmapY = r3.readUnsignedShort();
        }

        private void parsePaletteSection(ParsableByteArray r20, int r21) {
            if ((r21 % 5) == 2) goto L5;
            return;
        L5:
            r20.skipBytes(2);
            Arrays.fill(this.colors, 0);
            int r3 = r21 / 5;
            int r4 = 0;
        L6:
            if (r4 >= r3) goto L8;
            int r5 = r20.readUnsignedByte();
            int r6 = r20.readUnsignedByte();
            int r7 = r20.readUnsignedByte();
            int r8 = r20.readUnsignedByte();
            int r9 = r20.readUnsignedByte();
            double r10 = r6;
            double r11 = r7 - 128;
            int r12 = (int) ((1.402d * r11) + r10);
            double r13 = r8 - 128;
            int[] r14 = this.colors;
            int r15 = (r9 << 24) | (Util.constrainValue(r12, 0, 255) << 16);
            r14[r5] = ((Util.constrainValue((int) ((r10 - (0.34414d * r13)) - (r11 * 0.71414d)), 0, 255) << 8) | r15) | Util.constrainValue((int) (r10 + (r13 * 1.772d)), 0, 255);
            r4 = r4 + 1;
            goto L6
        L8:
            this.colorsSet = true;
        }

        public Cue build() {
            if (this.planeWidth != 0) goto L5;
            return null;
        L5:
            if (this.planeHeight != 0) goto L7;
            return null;
        L7:
            if (this.bitmapWidth != 0) goto L9;
            return null;
        L9:
            if (this.bitmapHeight != 0) goto L11;
            return null;
        L11:
            if (this.bitmapData.limit() != 0) goto L13;
            return null;
        L13:
            if (this.bitmapData.getPosition() == this.bitmapData.limit()) goto L15;
            return null;
        L15:
            if (this.colorsSet == false) goto L49;
            this.bitmapData.setPosition(0);
            int r3 = this.bitmapWidth * this.bitmapHeight;
            int[] r4 = new int[r3];
            int r5 = 0;
        L18:
            if (r5 >= r3) goto L34;
            int r6 = this.bitmapData.readUnsignedByte();
            if (r6 != 0) goto L21;
            int r7 = this.bitmapData.readUnsignedByte();
            if (r7 == 0) goto L18;
            if ((r7 & 64) != 0) goto L28;
            int r8 = r7 & 63;
        L30:
            if ((r7 & 128) != 0) goto L32;
            int r9 = 0;
        L33:
            int r10 = r8 + r5;
            Arrays.fill(r4, r5, r10, r9);
        L22:
            r5 = r10;
            goto L18
        L32:
            r9 = this.colors[this.bitmapData.readUnsignedByte()];
            goto L33
        L28:
            r8 = ((r7 & 63) << 8) | this.bitmapData.readUnsignedByte();
            goto L30
        L21:
            r10 = r5 + 1;
            r4[r5] = this.colors[r6];
            goto L22
        L34:
            Bitmap r11 = Bitmap.createBitmap(r4, this.bitmapWidth, this.bitmapHeight, Bitmap.Config.ARGB_8888);
            float r12 = this.bitmapX;
            float r13 = this.planeWidth;
            float r14 = r12 / r13;
            float r15 = this.bitmapY;
            float r16 = this.planeHeight;
            return new Cue(r11, r14, 0, r15 / r16, 0, this.bitmapWidth / r13, this.bitmapHeight / r16);
        L49:
            return null;
        }

        public void reset() {
            this.planeWidth = 0;
            this.planeHeight = 0;
            this.bitmapX = 0;
            this.bitmapY = 0;
            this.bitmapWidth = 0;
            this.bitmapHeight = 0;
            this.bitmapData.reset(0);
            this.colorsSet = false;
        }
    }

    public PgsDecoder() {
        super("PgsDecoder");
        this.buffer = new ParsableByteArray();
        this.cueBuilder = new CueBuilder();
    }

    private boolean maybeInflateData(byte[] r4, int r5) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            r0 = 0
            if (r5 == 0) goto L72
            r1 = r4[r0]
            r2 = 120(0x78, float:1.68E-43)
            if (r1 == r2) goto La
            goto L72
        La:
            java.util.zip.Inflater r1 = r3.inflater
            if (r1 != 0) goto L19
            java.util.zip.Inflater r1 = new java.util.zip.Inflater
            r1.<init>()
            r3.inflater = r1
            byte[] r1 = new byte[r5]
            r3.inflatedData = r1
        L19:
            r3.inflatedDataSize = r0
            java.util.zip.Inflater r1 = r3.inflater
            r1.setInput(r4, r0, r5)
        L20:
            java.util.zip.Inflater r4 = r3.inflater     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            boolean r4 = r4.finished()     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            if (r4 != 0) goto L5b
            java.util.zip.Inflater r4 = r3.inflater     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            boolean r4 = r4.needsDictionary()     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            if (r4 != 0) goto L5b
            java.util.zip.Inflater r4 = r3.inflater     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            boolean r4 = r4.needsInput()     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            if (r4 != 0) goto L5b
            int r4 = r3.inflatedDataSize     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            byte[] r5 = r3.inflatedData     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            int r1 = r5.length     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            if (r4 != r1) goto L4b
            int r4 = r5.length     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            int r4 = r4 * 2
            byte[] r4 = java.util.Arrays.copyOf(r5, r4)     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            r3.inflatedData = r4     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            goto L4b
        L49:
            r4 = move-exception
            goto L67
        L4b:
            int r4 = r3.inflatedDataSize     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            java.util.zip.Inflater r5 = r3.inflater     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            byte[] r1 = r3.inflatedData     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            int r2 = r1.length     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            int r2 = r2 - r4
            int r5 = r5.inflate(r1, r4, r2)     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            int r4 = r4 + r5
            r3.inflatedDataSize = r4     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            goto L20
        L5b:
            java.util.zip.Inflater r4 = r3.inflater     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            boolean r4 = r4.finished()     // Catch: java.lang.Throwable -> L49 java.util.zip.DataFormatException -> L6d
            java.util.zip.Inflater r5 = r3.inflater
            r5.reset()
            return r4
        L67:
            java.util.zip.Inflater r5 = r3.inflater
            r5.reset()
            throw r4
        L6d:
            java.util.zip.Inflater r4 = r3.inflater
            r4.reset()
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.text.pgs.PgsDecoder.maybeInflateData(byte[], int):boolean");
    }

    private static Cue readNextSection(ParsableByteArray r5, CueBuilder r6) {
        int r3 = r5.limit();
        int r4 = r5.readUnsignedByte();
        int r7 = r5.readUnsignedShort();
        int r8 = r5.getPosition() + r7;
        Cue r9 = null;
        if (r8 <= r3) goto L7;
        r5.setPosition(r3);
        return null;
    L7:
        if (r4 == 128) goto L13;
        switch(r4) {
            case 20: goto L12;
            case 21: goto L11;
            case 22: goto L10;
            default: goto L14;
        };
    L10:
        CueBuilder.access$200(r6, r5, r7);
        goto L14
    L11:
        CueBuilder.access$100(r6, r5, r7);
        goto L14
    L12:
        CueBuilder.access$000(r6, r5, r7);
    L14:
        r5.setPosition(r8);
        return r9;
    L13:
        r9 = r6.build();
        r6.reset();
        goto L14
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected Subtitle decode(byte[] r3, int r4, boolean r5) throws SubtitleDecoderException {
        if (maybeInflateData(r3, r4) == false) goto L5;
        this.buffer.reset(this.inflatedData, this.inflatedDataSize);
    L6:
        this.cueBuilder.reset();
        ArrayList r6 = new ArrayList();
    L8:
        if (this.buffer.bytesLeft() < 3) goto L13;
        Cue r7 = readNextSection(this.buffer, this.cueBuilder);
        if (r7 == null) goto L8;
        r6.add(r7);
        goto L8
    L13:
        return new PgsSubtitle(Collections.unmodifiableList(r6));
    L5:
        this.buffer.reset(r3, r4);
        goto L6
    }
}
