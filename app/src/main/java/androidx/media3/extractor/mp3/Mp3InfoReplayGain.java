package androidx.media3.extractor.mp3;

import androidx.annotation.Nullable;
import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Mp3InfoReplayGain implements Metadata.Entry {

    @Nullable
    public GainField field1;

    @Nullable
    public GainField field2;
    public final float peak;

    public static final class GainField {
        public static final int NAME_AUDIOPHILE = 2;
        public static final int NAME_RADIO = 1;
        public static final int ORIGINATOR_ARTIST = 1;
        public static final int ORIGINATOR_REPLAYGAIN = 3;
        public static final int ORIGINATOR_SIMPLE_RMS = 4;
        public static final int ORIGINATOR_UNSET = 0;
        public static final int ORIGINATOR_USER = 2;
        public final float gain;
        public final int name;
        public final int originator;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Name {
        }

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Originator {
        }

        private GainField(int r3, int r4, float r5) {
            this.name = r3;
            this.originator = r4;
            this.gain = r5;
        }

        static /* synthetic */ GainField access$000(int r3) {
            return parse(r3);
        }

        @Nullable
        private static GainField parse(int r3) {
            int r4 = (r3 >> 13) & 7;
            if (r4 != 0) goto L6;
            return null;
        L6:
            int r5 = (r3 >> 10) & 7;
            int r6 = r3 & FrameMetricsAggregator.EVERY_DURATION;
            if ((r3 & 512) == 0) goto L9;
            int r7 = -1;
        L11:
            return new GainField(r4, r5, (r6 * r7) / 10.0f);
        L9:
            r7 = 1;
            goto L11
        }

        public boolean equals(@Nullable Object r4) {
            if ((r4 instanceof GainField) == true) goto L5;
            return false;
        L5:
            GainField r5 = (GainField) r4;
            if (this.name == r5.name) goto L8;
        L13:
            return false;
        L8:
            if (this.originator != r5.originator) goto L13;
            if (Float.compare(this.gain, r5.gain) != 0) goto L13;
            return true;
        }

        public int hashCode() {
            return (((this.name * 31) + this.originator) * 31) + Float.hashCode(this.gain);
        }

        public String toString() {
            return "GainField{name=" + this.name + ", originator=" + this.originator + ", gain=" + this.gain + '}';
        }
    }

    private Mp3InfoReplayGain(float r3, @Nullable GainField r4, @Nullable GainField r5) {
        this.peak = r3;
        this.field1 = r4;
        this.field2 = r5;
    }

    @Nullable
    public static Mp3InfoReplayGain parse(float r3, int r4, int r5) {
        GainField r6 = GainField.access$000(r4);
        GainField r7 = GainField.access$000(r5);
        if (r3 > 0.0f) goto L9;
        if (r6 != null) goto L9;
        if (r7 != null) goto L9;
        return null;
    L9:
        return new Mp3InfoReplayGain(r3, r6, r7);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof Mp3InfoReplayGain) == true) goto L5;
        return false;
    L5:
        Mp3InfoReplayGain r5 = (Mp3InfoReplayGain) r4;
        if (Float.compare(this.peak, r5.peak) == 0) goto L8;
    L13:
        return false;
    L8:
        if (Objects.equals(this.field1, r5.field1) == false) goto L13;
        if (Objects.equals(this.field2, r5.field2) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r3 = Float.hashCode(this.peak) * 31;
        GainField r4 = this.field1;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        GainField r8 = this.field2;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return r7 + r5;
    L5:
        r6 = 0;
        goto L6
    }

    public String toString() {
        return "ReplayGain Xing/Info: peak=" + this.peak + ", field 1=" + this.field1 + ", field 2=" + this.field2;
    }
}
