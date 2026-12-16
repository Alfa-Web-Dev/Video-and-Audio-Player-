package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface TsPayloadReader {
    public static final int FLAG_DATA_ALIGNMENT_INDICATOR = 4;
    public static final int FLAG_PAYLOAD_UNIT_START_INDICATOR = 1;
    public static final int FLAG_RANDOM_ACCESS_INDICATOR = 2;

    public static final class DvbSubtitleInfo {
        public final byte[] initializationData;
        public final String language;
        public final int type;

        public DvbSubtitleInfo(String r3, int r4, byte[] r5) {
            this.language = r3;
            this.type = r4;
            this.initializationData = r5;
        }
    }

    public static final class EsInfo {
        public static final int AUDIO_TYPE_CLEAN_EFFECTS = 1;
        public static final int AUDIO_TYPE_HEARING_IMPAIRED = 2;
        public static final int AUDIO_TYPE_UNDEFINED = 0;
        public static final int AUDIO_TYPE_VISUAL_IMPAIRED_COMMENTARY = 3;
        public final int audioType;
        public final byte[] descriptorBytes;
        public final List<DvbSubtitleInfo> dvbSubtitleInfos;

        @Nullable
        public final String language;
        public final int streamType;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioType {
        }

        public EsInfo(int r3, @Nullable String r4, int r5, @Nullable List<DvbSubtitleInfo> r6, byte[] r7) {
            this.streamType = r3;
            this.language = r4;
            this.audioType = r5;
            if (r6 != null) goto L5;
            List<DvbSubtitleInfo> r8 = Collections.EMPTY_LIST;
        L6:
            this.dvbSubtitleInfos = r8;
            this.descriptorBytes = r7;
            return;
        L5:
            r8 = Collections.unmodifiableList(r6);
            goto L6
        }

        public int getRoleFlags() {
            int r3 = this.audioType;
            if (r3 != 2) goto L5;
            return 2048;
        L5:
            if (r3 == 3) goto L8;
            return 0;
        L8:
            return 512;
        }
    }

    public interface Factory {
        SparseArray<TsPayloadReader> createInitialPayloadReaders();

        @Nullable
        TsPayloadReader createPayloadReader(int r3, EsInfo r4);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class TrackIdGenerator {
        private static final int ID_UNSET = Integer.MIN_VALUE;
        private final int firstTrackId;
        private String formatId;
        private final String formatIdPrefix;
        private int trackId;
        private final int trackIdIncrement;

        public TrackIdGenerator(int r3, int r4) {
            this(Integer.MIN_VALUE, r3, r4);
        }

        private void maybeThrowUninitializedError() {
            if (this.trackId == Integer.MIN_VALUE) goto L6;
            return;
        L6:
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        public void generateNewId() {
            int r3 = this.trackId;
            if (r3 != Integer.MIN_VALUE) goto L5;
            int r4 = this.firstTrackId;
        L6:
            this.trackId = r4;
            this.formatId = this.formatIdPrefix + this.trackId;
            return;
        L5:
            r4 = r3 + this.trackIdIncrement;
            goto L6
        }

        public String getFormatId() {
            maybeThrowUninitializedError();
            return this.formatId;
        }

        public int getTrackId() {
            maybeThrowUninitializedError();
            return this.trackId;
        }

        public TrackIdGenerator(int r4, int r5, int r6) {
            if (r4 == Integer.MIN_VALUE) goto L5;
            String r7 = r4 + "/";
        L6:
            this.formatIdPrefix = r7;
            this.firstTrackId = r5;
            this.trackIdIncrement = r6;
            this.trackId = Integer.MIN_VALUE;
            this.formatId = "";
            return;
        L5:
            r7 = "";
            goto L6
        }
    }

    void consume(ParsableByteArray r3, int r4) throws ParserException;

    void init(TimestampAdjuster r3, ExtractorOutput r4, TrackIdGenerator r5);

    void seek();
}
