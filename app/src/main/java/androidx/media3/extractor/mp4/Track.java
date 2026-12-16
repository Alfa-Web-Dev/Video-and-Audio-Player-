package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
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
    public final long mediaDurationUs;
    public final long movieTimescale;
    public final int nalUnitLengthFieldLength;

    @Nullable
    private final TrackEncryptionBox[] sampleDescriptionEncryptionBoxes;
    public final int sampleTransformation;
    public final long timescale;
    public final int type;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int r3, int r4, long r5, long r6, long r7, long r9, Format r11, int r12, @Nullable TrackEncryptionBox[] r13, int r14, @Nullable long[] r15, @Nullable long[] r16) {
        this.id = r3;
        this.type = r4;
        this.timescale = r5;
        this.movieTimescale = r6;
        this.durationUs = r7;
        this.mediaDurationUs = r9;
        this.format = r11;
        this.sampleTransformation = r12;
        this.sampleDescriptionEncryptionBoxes = r13;
        this.nalUnitLengthFieldLength = r14;
        this.editListDurations = r15;
        this.editListMediaTimes = r16;
    }

    public Track copyWithFormat(Format r19) {
        return new Track(this.id, this.type, this.timescale, this.movieTimescale, this.durationUs, this.mediaDurationUs, r19, this.sampleTransformation, this.sampleDescriptionEncryptionBoxes, this.nalUnitLengthFieldLength, this.editListDurations, this.editListMediaTimes);
    }

    public Track copyWithoutEditLists() {
        return new Track(this.id, this.type, this.timescale, this.movieTimescale, this.durationUs, this.mediaDurationUs, this.format, this.sampleTransformation, this.sampleDescriptionEncryptionBoxes, this.nalUnitLengthFieldLength, null, null);
    }

    @Nullable
    public TrackEncryptionBox getSampleDescriptionEncryptionBox(int r3) {
        TrackEncryptionBox[] r4 = this.sampleDescriptionEncryptionBoxes;
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4[r3];
    }
}
