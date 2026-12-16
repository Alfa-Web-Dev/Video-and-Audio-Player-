package com.mbridge.msdk.playercommon.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = null;
    public static final int NO_VALUE = -1;
    public static final long OFFSET_SAMPLE_RELATIVE = Long.MAX_VALUE;
    public final int accessibilityChannel;
    public final int bitrate;
    public final int channelCount;

    @Nullable
    public final String codecs;

    @Nullable
    public final ColorInfo colorInfo;

    @Nullable
    public final String containerMimeType;

    @Nullable
    public final DrmInitData drmInitData;
    public final int encoderDelay;
    public final int encoderPadding;
    public final float frameRate;
    private int hashCode;
    public final int height;

    @Nullable
    public final String id;
    public final List<byte[]> initializationData;

    @Nullable
    public final String language;
    public final int maxInputSize;

    @Nullable
    public final Metadata metadata;
    public final int pcmEncoding;
    public final float pixelWidthHeightRatio;

    @Nullable
    public final byte[] projectionData;
    public final int rotationDegrees;

    @Nullable
    public final String sampleMimeType;
    public final int sampleRate;
    public final int selectionFlags;
    public final int stereoMode;
    public final long subsampleOffsetUs;
    public final int width;

    static {
        CREATOR = new AnonymousClass1();
    }

    Format(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, int r7, int r8, int r9, int r10, float r11, int r12, float r13, @Nullable byte[] r14, int r15, @Nullable ColorInfo r16, int r17, int r18, int r19, int r110, int r111, int r20, @Nullable String r21, int r22, long r23, @Nullable List<byte[]> r25, @Nullable DrmInitData r26, @Nullable Metadata r27) {
        this.id = r3;
        this.containerMimeType = r4;
        this.sampleMimeType = r5;
        this.codecs = r6;
        this.bitrate = r7;
        this.maxInputSize = r8;
        this.width = r9;
        this.height = r10;
        this.frameRate = r11;
        int r24 = 0;
        if (r12 != (-1)) goto L5;
        r12 = 0;
    L5:
        this.rotationDegrees = r12;
        if (r13 != (-1.0f)) goto L8;
        r13 = 1.0f;
    L8:
        this.pixelWidthHeightRatio = r13;
        this.projectionData = r14;
        this.stereoMode = r15;
        this.colorInfo = r16;
        this.channelCount = r17;
        this.sampleRate = r18;
        this.pcmEncoding = r19;
        int r28 = r110;
        if (r28 != (-1)) goto L11;
        r28 = 0;
    L11:
        this.encoderDelay = r28;
        if (r111 == (-1)) goto L15;
        r24 = r111;
    L15:
        this.encoderPadding = r24;
        this.selectionFlags = r20;
        this.language = r21;
        this.accessibilityChannel = r22;
        this.subsampleOffsetUs = r23;
        if (r25 != null) goto L18;
        List<byte[]> r29 = Collections.EMPTY_LIST;
    L19:
        this.initializationData = r29;
        this.drmInitData = r26;
        this.metadata = r27;
        return;
    L18:
        r29 = r25;
        goto L19
    }

    public static Format createAudioContainerFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable String r31, int r32, int r33, int r34, List<byte[]> r35, int r36, @Nullable String r37) {
        return new Format(r28, r29, r30, r31, r32, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, r33, r34, -1, -1, -1, r36, r37, -1, Long.MAX_VALUE, r35, null, null);
    }

    public static Format createAudioSampleFormat(@Nullable String r12, @Nullable String r13, @Nullable String r14, int r15, int r16, int r17, int r18, List<byte[]> r19, @Nullable DrmInitData r20, int r21, @Nullable String r22) {
        return createAudioSampleFormat(r12, r13, r14, r15, r16, r17, r18, -1, r19, r20, r21, r22);
    }

    public static Format createContainerFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable String r31, int r32, int r33, @Nullable String r34) {
        return new Format(r28, r29, r30, r31, r32, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r33, r34, -1, Long.MAX_VALUE, null, null, null);
    }

    public static Format createImageSampleFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, int r31, int r32, List<byte[]> r33, @Nullable String r34, @Nullable DrmInitData r35) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, r34, -1, Long.MAX_VALUE, r33, r35, null);
    }

    public static Format createSampleFormat(@Nullable String r28, @Nullable String r29, long r30) {
        return new Format(r28, null, r29, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, r30, null, null, null);
    }

    public static Format createTextContainerFormat(@Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, int r12, int r13, @Nullable String r14) {
        return createTextContainerFormat(r8, r9, r10, r11, r12, r13, r14, -1);
    }

    public static Format createTextSampleFormat(@Nullable String r3, String r4, int r5, @Nullable String r6) {
        return createTextSampleFormat(r3, r4, r5, r6, null);
    }

    public static Format createVideoContainerFormat(@Nullable String r28, @Nullable String r29, String r30, String r31, int r32, int r33, int r34, float r35, List<byte[]> r36, int r37) {
        return new Format(r28, r29, r30, r31, r32, -1, r33, r34, r35, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r37, null, -1, Long.MAX_VALUE, r36, null, null);
    }

    public static Format createVideoSampleFormat(@Nullable String r12, @Nullable String r13, @Nullable String r14, int r15, int r16, int r17, int r18, float r19, List<byte[]> r20, @Nullable DrmInitData r21) {
        return createVideoSampleFormat(r12, r13, r14, r15, r16, r17, r18, r19, r20, -1, -1.0f, r21);
    }

    public static String toLogString(Format r4) {
        if (r4 != null) goto L5;
        return "null";
    L5:
        StringBuilder r3 = new StringBuilder();
        r3.append("id=");
        r3.append(r4.id);
        r3.append(", mimeType=");
        r3.append(r4.sampleMimeType);
        if (r4.bitrate == (-1)) goto L9;
        r3.append(", bitrate=");
        r3.append(r4.bitrate);
    L9:
        if (r4.width == (-1)) goto L14;
        if (r4.height == (-1)) goto L14;
        r3.append(", res=");
        r3.append(r4.width);
        r3.append("x");
        r3.append(r4.height);
    L14:
        if (r4.frameRate == (-1.0f)) goto L17;
        r3.append(", fps=");
        r3.append(r4.frameRate);
    L17:
        if (r4.channelCount == (-1)) goto L20;
        r3.append(", channels=");
        r3.append(r4.channelCount);
    L20:
        if (r4.sampleRate == (-1)) goto L23;
        r3.append(", sample_rate=");
        r3.append(r4.sampleRate);
    L23:
        if (r4.language == null) goto L26;
        r3.append(", language=");
        r3.append(r4.language);
    L26:
        return r3.toString();
    }

    public Format copyWithContainerInfo(@Nullable String r30, @Nullable String r31, @Nullable String r32, int r33, int r34, int r35, int r36, @Nullable String r37) {
        return new Format(r30, this.containerMimeType, r31, r32, r33, this.maxInputSize, r34, r35, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, r36, r37, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, this.drmInitData, this.metadata);
    }

    public Format copyWithDrmInitData(@Nullable DrmInitData r32) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, this.maxInputSize, this.width, this.height, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, this.selectionFlags, this.language, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, r32, this.metadata);
    }

    public Format copyWithGaplessInfo(int r30, int r31) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, this.maxInputSize, this.width, this.height, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, r30, r31, this.selectionFlags, this.language, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, this.drmInitData, this.metadata);
    }

    public Format copyWithManifestFormatInfo(Format r30) {
        if (this != r30) goto L5;
        return this;
    L5:
        String r3 = r30.id;
        String r4 = this.codecs;
        if (r4 != null) goto L8;
        r4 = r30.codecs;
    L8:
        String r5 = r4;
        int r6 = this.bitrate;
        if (r6 != (-1)) goto L11;
        r6 = r30.bitrate;
    L11:
        int r7 = r6;
        float r8 = this.frameRate;
        if (r8 != (-1.0f)) goto L14;
        r8 = r30.frameRate;
    L14:
        float r10 = r8;
        int r21 = this.selectionFlags | r30.selectionFlags;
        String r9 = this.language;
        if (r9 != null) goto L17;
        r9 = r30.language;
    L17:
        String r22 = r9;
        DrmInitData r27 = DrmInitData.createSessionCreationData(r30.drmInitData, this.drmInitData);
        return new Format(r3, this.containerMimeType, this.sampleMimeType, r5, r7, this.maxInputSize, this.width, this.height, r10, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, r21, r22, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, r27, this.metadata);
    }

    public Format copyWithMaxInputSize(int r30) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, r30, this.width, this.height, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, this.selectionFlags, this.language, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, this.drmInitData, this.metadata);
    }

    public Format copyWithMetadata(@Nullable Metadata r32) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, this.maxInputSize, this.width, this.height, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, this.selectionFlags, this.language, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, this.drmInitData, r32);
    }

    public Format copyWithRotationDegrees(int r30) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, this.maxInputSize, this.width, this.height, this.frameRate, r30, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, this.selectionFlags, this.language, this.accessibilityChannel, this.subsampleOffsetUs, this.initializationData, this.drmInitData, this.metadata);
    }

    public Format copyWithSubsampleOffsetUs(long r30) {
        return new Format(this.id, this.containerMimeType, this.sampleMimeType, this.codecs, this.bitrate, this.maxInputSize, this.width, this.height, this.frameRate, this.rotationDegrees, this.pixelWidthHeightRatio, this.projectionData, this.stereoMode, this.colorInfo, this.channelCount, this.sampleRate, this.pcmEncoding, this.encoderDelay, this.encoderPadding, this.selectionFlags, this.language, this.accessibilityChannel, r30, this.initializationData, this.drmInitData, this.metadata);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L63:
        return false;
    L8:
        if (Format.class != r7.getClass()) goto L63;
        Format r8 = (Format) r7;
        if (this.bitrate != r8.bitrate) goto L63;
        if (this.maxInputSize != r8.maxInputSize) goto L63;
        if (this.width != r8.width) goto L63;
        if (this.height != r8.height) goto L63;
        if (this.frameRate != r8.frameRate) goto L63;
        if (this.rotationDegrees != r8.rotationDegrees) goto L63;
        if (this.pixelWidthHeightRatio != r8.pixelWidthHeightRatio) goto L63;
        if (this.stereoMode != r8.stereoMode) goto L63;
        if (this.channelCount != r8.channelCount) goto L63;
        if (this.sampleRate != r8.sampleRate) goto L63;
        if (this.pcmEncoding != r8.pcmEncoding) goto L63;
        if (this.encoderDelay != r8.encoderDelay) goto L63;
        if (this.encoderPadding != r8.encoderPadding) goto L63;
        if (this.subsampleOffsetUs != r8.subsampleOffsetUs) goto L63;
        if (this.selectionFlags != r8.selectionFlags) goto L63;
        if (Util.areEqual(this.id, r8.id) == false) goto L63;
        if (Util.areEqual(this.language, r8.language) == false) goto L63;
        if (this.accessibilityChannel != r8.accessibilityChannel) goto L63;
        if (Util.areEqual(this.containerMimeType, r8.containerMimeType) == false) goto L63;
        if (Util.areEqual(this.sampleMimeType, r8.sampleMimeType) == false) goto L63;
        if (Util.areEqual(this.codecs, r8.codecs) == false) goto L63;
        if (Util.areEqual(this.drmInitData, r8.drmInitData) == false) goto L63;
        if (Util.areEqual(this.metadata, r8.metadata) == false) goto L63;
        if (Util.areEqual(this.colorInfo, r8.colorInfo) == false) goto L63;
        if (Arrays.equals(this.projectionData, r8.projectionData) == false) goto L63;
        if (initializationDataEquals(r8) == false) goto L63;
        return true;
    }

    public int getPixelCount() {
        int r3 = this.width;
        if (r3 == (-1)) goto L9;
        int r4 = this.height;
        if (r4 == (-1)) goto L9;
        return r3 * r4;
    L9:
        return -1;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L34;
        String r3 = this.id;
        int r4 = 0;
        if (r3 != null) goto L7;
        int r5 = 0;
    L8:
        int r6 = (r5 + 527) * 31;
        String r7 = this.containerMimeType;
        if (r7 != null) goto L11;
        int r8 = 0;
    L12:
        int r9 = (r6 + r8) * 31;
        String r10 = this.sampleMimeType;
        if (r10 != null) goto L15;
        int r11 = 0;
    L16:
        int r12 = (r9 + r11) * 31;
        String r13 = this.codecs;
        if (r13 != null) goto L19;
        int r14 = 0;
    L20:
        int r15 = (((((((((((r12 + r14) * 31) + this.bitrate) * 31) + this.width) * 31) + this.height) * 31) + this.channelCount) * 31) + this.sampleRate) * 31;
        String r16 = this.language;
        if (r16 != null) goto L23;
        int r17 = 0;
    L24:
        int r18 = (((r15 + r17) * 31) + this.accessibilityChannel) * 31;
        DrmInitData r19 = this.drmInitData;
        if (r19 != null) goto L27;
        int r20 = 0;
    L28:
        int r21 = (r18 + r20) * 31;
        Metadata r22 = this.metadata;
        if (r22 == null) goto L32;
        r4 = r22.hashCode();
    L32:
        this.hashCode = r21 + r4;
        goto L34
    L27:
        r20 = r19.hashCode();
        goto L28
    L23:
        r17 = r16.hashCode();
        goto L24
    L19:
        r14 = r13.hashCode();
        goto L20
    L15:
        r11 = r10.hashCode();
        goto L16
    L11:
        r8 = r7.hashCode();
        goto L12
    L7:
        r5 = r3.hashCode();
    L34:
        return this.hashCode;
    }

    public boolean initializationDataEquals(Format r5) {
        if (this.initializationData.size() == r5.initializationData.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.initializationData.size()) goto L12;
        if (Arrays.equals(this.initializationData.get(r3), r5.initializationData.get(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public String toString() {
        return "Format(" + this.id + ", " + this.containerMimeType + ", " + this.sampleMimeType + ", " + this.bitrate + ", " + this.language + ", [" + this.width + ", " + this.height + ", " + this.frameRate + "], [" + this.channelCount + ", " + this.sampleRate + "])";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.id);
        r5.writeString(this.containerMimeType);
        r5.writeString(this.sampleMimeType);
        r5.writeString(this.codecs);
        r5.writeInt(this.bitrate);
        r5.writeInt(this.maxInputSize);
        r5.writeInt(this.width);
        r5.writeInt(this.height);
        r5.writeFloat(this.frameRate);
        r5.writeInt(this.rotationDegrees);
        r5.writeFloat(this.pixelWidthHeightRatio);
        if (this.projectionData == null) goto L5;
        boolean r3 = true;
    L6:
        Util.writeBoolean(r5, r3);
        byte[] r4 = this.projectionData;
        if (r4 == null) goto L9;
        r5.writeByteArray(r4);
    L9:
        r5.writeInt(this.stereoMode);
        r5.writeParcelable(this.colorInfo, r6);
        r5.writeInt(this.channelCount);
        r5.writeInt(this.sampleRate);
        r5.writeInt(this.pcmEncoding);
        r5.writeInt(this.encoderDelay);
        r5.writeInt(this.encoderPadding);
        r5.writeInt(this.selectionFlags);
        r5.writeString(this.language);
        r5.writeInt(this.accessibilityChannel);
        r5.writeLong(this.subsampleOffsetUs);
        int r7 = this.initializationData.size();
        r5.writeInt(r7);
        int r8 = 0;
    L10:
        if (r8 >= r7) goto L12;
        r5.writeByteArray(this.initializationData.get(r8));
        r8 = r8 + 1;
        goto L10
    L12:
        r5.writeParcelable(this.drmInitData, 0);
        r5.writeParcelable(this.metadata, 0);
        return;
    L5:
        r3 = false;
        goto L6
    }

    public static Format createAudioSampleFormat(@Nullable String r15, @Nullable String r16, @Nullable String r17, int r18, int r19, int r20, int r21, int r22, List<byte[]> r23, @Nullable DrmInitData r24, int r25, @Nullable String r26) {
        return createAudioSampleFormat(r15, r16, r17, r18, r19, r20, r21, r22, -1, -1, r23, r24, r25, r26, null);
    }

    public static Format createSampleFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, int r31, @Nullable DrmInitData r32) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, r32, null);
    }

    public static Format createTextContainerFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable String r31, int r32, int r33, @Nullable String r34, int r35) {
        return new Format(r28, r29, r30, r31, r32, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r33, r34, r35, Long.MAX_VALUE, null, null, null);
    }

    public static Format createTextSampleFormat(@Nullable String r11, String r12, int r13, @Nullable String r14, @Nullable DrmInitData r15) {
        return createTextSampleFormat(r11, r12, null, -1, r13, r14, -1, r15, Long.MAX_VALUE, Collections.EMPTY_LIST);
    }

    public static Format createVideoSampleFormat(@Nullable String r15, @Nullable String r16, @Nullable String r17, int r18, int r19, int r20, int r21, float r22, List<byte[]> r23, int r24, float r25, @Nullable DrmInitData r26) {
        return createVideoSampleFormat(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, null, -1, null, r26);
    }

    public static Format createAudioSampleFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, int r31, int r32, int r33, int r34, int r35, int r36, int r37, List<byte[]> r38, @Nullable DrmInitData r39, int r40, @Nullable String r41, @Nullable Metadata r42) {
        return new Format(r28, null, r29, r30, r31, r32, -1, -1, -1.0f, -1, -1.0f, null, -1, null, r33, r34, r35, r36, r37, r40, r41, -1, Long.MAX_VALUE, r38, r39, r42);
    }

    public static Format createVideoSampleFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, int r31, int r32, int r33, int r34, float r35, List<byte[]> r36, int r37, float r38, byte[] r39, int r40, @Nullable ColorInfo r41, @Nullable DrmInitData r42) {
        return new Format(r28, null, r29, r30, r31, r32, r33, r34, r35, r37, r38, r39, r40, r41, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, r36, r42, null);
    }

    public static Format createTextSampleFormat(@Nullable String r11, @Nullable String r12, @Nullable String r13, int r14, int r15, @Nullable String r16, int r17, @Nullable DrmInitData r18) {
        return createTextSampleFormat(r11, r12, r13, r14, r15, r16, r17, r18, Long.MAX_VALUE, Collections.EMPTY_LIST);
    }

    public static Format createTextSampleFormat(@Nullable String r11, @Nullable String r12, @Nullable String r13, int r14, int r15, @Nullable String r16, @Nullable DrmInitData r17, long r18) {
        return createTextSampleFormat(r11, r12, r13, r14, r15, r16, -1, r17, r18, Collections.EMPTY_LIST);
    }

    public static Format createTextSampleFormat(@Nullable String r28, @Nullable String r29, @Nullable String r30, int r31, int r32, @Nullable String r33, int r34, @Nullable DrmInitData r35, long r36, List<byte[]> r38) {
        return new Format(r28, null, r29, r30, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, r33, r34, r36, r38, r35, null);
    }

    Format(Parcel r5) {
        this.id = r5.readString();
        this.containerMimeType = r5.readString();
        this.sampleMimeType = r5.readString();
        this.codecs = r5.readString();
        this.bitrate = r5.readInt();
        this.maxInputSize = r5.readInt();
        this.width = r5.readInt();
        this.height = r5.readInt();
        this.frameRate = r5.readFloat();
        this.rotationDegrees = r5.readInt();
        this.pixelWidthHeightRatio = r5.readFloat();
        if (Util.readBoolean(r5) == false) goto L5;
        byte[] r3 = r5.createByteArray();
    L6:
        this.projectionData = r3;
        this.stereoMode = r5.readInt();
        this.colorInfo = (ColorInfo) r5.readParcelable(ColorInfo.class.getClassLoader());
        this.channelCount = r5.readInt();
        this.sampleRate = r5.readInt();
        this.pcmEncoding = r5.readInt();
        this.encoderDelay = r5.readInt();
        this.encoderPadding = r5.readInt();
        this.selectionFlags = r5.readInt();
        this.language = r5.readString();
        this.accessibilityChannel = r5.readInt();
        this.subsampleOffsetUs = r5.readLong();
        int r4 = r5.readInt();
        this.initializationData = new ArrayList(r4);
        int r6 = 0;
    L7:
        if (r6 >= r4) goto L9;
        this.initializationData.add(r5.createByteArray());
        r6 = r6 + 1;
        goto L7
    L9:
        this.drmInitData = (DrmInitData) r5.readParcelable(DrmInitData.class.getClassLoader());
        this.metadata = (Metadata) r5.readParcelable(Metadata.class.getClassLoader());
        return;
    L5:
        r3 = null;
        goto L6
    }
}
