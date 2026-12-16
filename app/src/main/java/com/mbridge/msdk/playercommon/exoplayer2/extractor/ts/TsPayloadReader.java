package com.mbridge.msdk.playercommon.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface TsPayloadReader {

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
        public final byte[] descriptorBytes;
        public final List<DvbSubtitleInfo> dvbSubtitleInfos;
        public final String language;
        public final int streamType;

        public EsInfo(int r3, String r4, List<DvbSubtitleInfo> r5, byte[] r6) {
            this.streamType = r3;
            this.language = r4;
            if (r5 != null) goto L5;
            List<DvbSubtitleInfo> r7 = Collections.EMPTY_LIST;
        L6:
            this.dvbSubtitleInfos = r7;
            this.descriptorBytes = r6;
            return;
        L5:
            r7 = Collections.unmodifiableList(r5);
            goto L6
        }
    }

    public interface Factory {
        SparseArray<TsPayloadReader> createInitialPayloadReaders();

        TsPayloadReader createPayloadReader(int r3, EsInfo r4);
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

        public TrackIdGenerator(int r3, int r4, int r5) {
            if (r3 == Integer.MIN_VALUE) goto L5;
            String r6 = r3 + "/";
        L6:
            this.formatIdPrefix = r6;
            this.firstTrackId = r4;
            this.trackIdIncrement = r5;
            this.trackId = Integer.MIN_VALUE;
            return;
        L5:
            r6 = "";
            goto L6
        }
    }

    void consume(ParsableByteArray r3, boolean r4) throws ParserException;

    void init(TimestampAdjuster r3, ExtractorOutput r4, TrackIdGenerator r5);

    void seek();
}
