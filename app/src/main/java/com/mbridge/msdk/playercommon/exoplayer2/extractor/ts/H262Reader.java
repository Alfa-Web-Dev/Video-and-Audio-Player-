package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.Pair;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class H262Reader implements ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = null;
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private final CsdBuffer csdBuffer;
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;

    private static final class CsdBuffer {
        private static final byte[] START_CODE = null;
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        static {
            START_CODE = new byte[]{0, 0, 1};
        }

        public CsdBuffer(int r3) {
            this.data = new byte[r3];
        }

        public void onData(byte[] r4, int r5, int r6) {
            if (this.isFilling == true) goto L5;
            return;
        L5:
            int r7 = r6 - r5;
            byte[] r3 = this.data;
            int r8 = r3.length;
            int r9 = this.length + r7;
            if (r8 >= r9) goto L8;
            this.data = Arrays.copyOf(r3, r9 * 2);
        L8:
            System.arraycopy(r4, r5, this.data, this.length, r7);
            this.length += r7;
        }

        public boolean onStartCode(int r4, int r5) {
            if (this.isFilling == false) goto L12;
            int r3 = this.length - r5;
            this.length = r3;
            if (this.sequenceExtensionPosition == 0) goto L7;
        L9:
            this.isFilling = false;
            return true;
        L7:
            if (r4 != 181) goto L9;
            this.sequenceExtensionPosition = r3;
        L14:
            byte[] r6 = START_CODE;
            onData(r6, 0, r6.length);
            return false;
        L12:
            if (r4 != 179) goto L14;
            this.isFilling = true;
            goto L14
        }

        public void reset() {
            this.isFilling = false;
            this.length = 0;
            this.sequenceExtensionPosition = 0;
        }
    }

    static {
        FRAME_RATE_VALUES = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public H262Reader() {
        this.prefixFlags = new boolean[4];
        this.csdBuffer = new CsdBuffer(128);
    }

    private static Pair<Format, Long> parseCsdBuffer(CsdBuffer r20, String r21) {
        byte[] r3 = Arrays.copyOf(r20.data, r20.length);
        int r4 = r3[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte r5 = r3[5];
        int r13 = (r4 << 4) | ((r5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4);
        int r14 = ((r5 & 15) << 8) | (r3[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r6 = (r3[7] & 240) >> 4;
        if (r6 != 2) goto L5;
        float r7 = r14 * 4;
        int r8 = r13 * 3;
    L10:
        float r9 = r7 / r8;
    L13:
        Format r10 = Format.createVideoSampleFormat(r21, "video/mpeg2", null, -1, -1, r13, r14, -1.0f, Collections.singletonList(r3), -1, r9, null);
        int r11 = (r3[7] & 15) - 1;
        if (r11 < 0) goto L21;
        double[] r12 = FRAME_RATE_VALUES;
        if (r11 >= r12.length) goto L21;
        double r15 = r12[r11];
        byte r16 = r3[r20.sequenceExtensionPosition + 9];
        int r17 = (r16 & 96) >> 5;
        int r18 = r16 & 31;
        if (r17 == r18) goto L20;
        r15 = r15 * ((((double) r17) + 1.0d) / ((double) (r18 + 1)));
    L20:
        long r19 = (long) (1000000.0d / r15);
    L23:
        return Pair.create(r10, Long.valueOf(r19));
    L21:
        r19 = 0;
        goto L23
    L5:
        if (r6 == 3) goto L11;
        if (r6 == 4) goto L9;
        r9 = 1.0f;
        goto L13
    L9:
        r7 = r14 * Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        r8 = r13 * 100;
        goto L10
    L11:
        r7 = r14 * 16;
        r8 = r13 * 9;
        goto L10
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray r20) {
        int r3 = r20.getPosition();
        int r4 = r20.limit();
        byte[] r5 = r20.data;
        this.totalBytesWritten += (long) r20.bytesLeft();
        this.output.sampleData(r20, r20.bytesLeft());
    L3:
        int r6 = NalUnitUtil.findNalUnit(r5, r3, r4, this.prefixFlags);
        if (r6 == r4) goto L6;
        int r7 = r6 + 3;
        int r8 = r20.data[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        boolean r9 = false;
        if (this.hasOutputFormat == true) goto L20;
        int r10 = r6 - r3;
        if (r10 <= 0) goto L14;
        this.csdBuffer.onData(r5, r3, r6);
    L14:
        if (r10 >= 0) goto L16;
        int r11 = -r10;
    L18:
        if (this.csdBuffer.onStartCode(r8, r11) == false) goto L20;
        Pair<Format, Long> r12 = parseCsdBuffer(this.csdBuffer, this.formatId);
        this.output.format((Format) r12.first);
        this.frameDurationUs = ((Long) r12.second).longValue();
        this.hasOutputFormat = true;
        goto L20
    L16:
        r11 = 0;
    L20:
        if (r8 != 0) goto L22;
    L27:
        int r16 = r4 - r6;
        if (this.startedFirstSample == true) goto L30;
    L34:
        boolean r13 = this.startedFirstSample;
        if (r13 == true) goto L37;
    L40:
        this.samplePosition = this.totalBytesWritten - ((long) r16);
        long r14 = this.pesTimeUs;
        if (r14 != (-9223372036854775807L)) goto L46;
        if (r13 == false) goto L45;
        r14 = this.sampleTimeUs + this.frameDurationUs;
        goto L46
    L45:
        r14 = 0;
    L46:
        this.sampleTimeUs = r14;
        this.sampleIsKeyframe = false;
        this.pesTimeUs = -9223372036854775807L;
        boolean r15 = true;
        this.startedFirstSample = true;
    L47:
        if (r8 != 0) goto L49;
        r9 = r15;
    L49:
        this.sampleHasPicture = r9;
    L50:
        r3 = r7;
        goto L3
    L37:
        if (this.sampleHasPicture == true) goto L40;
        r15 = true;
        goto L47
    L30:
        if (this.sampleHasPicture == false) goto L34;
        if (this.hasOutputFormat == false) goto L34;
        boolean r17 = this.sampleIsKeyframe;
        this.output.sampleMetadata(this.sampleTimeUs, r17 ? 1 : 0, ((int) (this.totalBytesWritten - this.samplePosition)) - r16, r16, null);
        goto L34
    L22:
        if (r8 == 179) goto L27;
        if (r8 != START_GROUP) goto L50;
        this.sampleIsKeyframe = true;
        goto L50
    L6:
        if (this.hasOutputFormat == true) goto L55;
        this.csdBuffer.onData(r5, r3, r4);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput r3, TsPayloadReader.TrackIdGenerator r4) {
        r4.generateNewId();
        this.formatId = r4.getFormatId();
        this.output = r3.track(r4.getTrackId(), 2);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r3, boolean r4) {
        this.pesTimeUs = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.reset();
        this.totalBytesWritten = 0;
        this.startedFirstSample = false;
    }
}
