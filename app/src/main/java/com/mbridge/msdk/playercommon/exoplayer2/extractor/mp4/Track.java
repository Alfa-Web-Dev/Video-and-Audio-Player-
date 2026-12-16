package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class Track {
    public static final int TRANSFORMATION_CEA608_CDAT = 1;
    public static final int TRANSFORMATION_NONE = 0;
    public final long durationUs;

    @Nullable
    public final long[] editListDurations;

    @Nullable
    public final long[] editListMediaTimes;
    public final Format format;
    public final int id;
    public final long movieTimescale;
    public final int nalUnitLengthFieldLength;

    @Nullable
    private final TrackEncryptionBox[] sampleDescriptionEncryptionBoxes;
    public final int sampleTransformation;
    public final long timescale;
    public final int type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int r3, int r4, long r5, long r6, long r7, Format r9, int r10, @Nullable TrackEncryptionBox[] r11, int r12, @Nullable long[] r13, @Nullable long[] r14) {
        this.id = r3;
        this.type = r4;
        this.timescale = r5;
        this.movieTimescale = r6;
        this.durationUs = r7;
        this.format = r9;
        this.sampleTransformation = r10;
        this.sampleDescriptionEncryptionBoxes = r11;
        this.nalUnitLengthFieldLength = r12;
        this.editListDurations = r13;
        this.editListMediaTimes = r14;
    }

    public TrackEncryptionBox getSampleDescriptionEncryptionBox(int r3) {
        TrackEncryptionBox[] r4 = this.sampleDescriptionEncryptionBoxes;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4[r3];
    }
}
