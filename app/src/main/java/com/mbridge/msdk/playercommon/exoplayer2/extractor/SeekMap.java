package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public interface SeekMap {

    public static final class SeekPoints {
        public final SeekPoint first;
        public final SeekPoint second;

        public SeekPoints(SeekPoint r3) {
            this(r3, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L15:
            return false;
        L8:
            if (SeekPoints.class != r5.getClass()) goto L15;
            SeekPoints r6 = (SeekPoints) r5;
            if (this.first.equals(r6.first) == false) goto L15;
            if (this.second.equals(r6.second) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public String toString() {
            StringBuilder r3 = new StringBuilder();
            r3.append("[");
            r3.append(this.first);
            if (this.first.equals(this.second) == false) goto L5;
            String r4 = "";
        L6:
            r3.append(r4);
            r3.append("]");
            return r3.toString();
        L5:
            r4 = ", " + this.second;
            goto L6
        }

        public SeekPoints(SeekPoint r3, SeekPoint r4) {
            this.first = (SeekPoint) Assertions.checkNotNull(r3);
            this.second = (SeekPoint) Assertions.checkNotNull(r4);
        }
    }

    public static final class Unseekable implements SeekMap {
        private final long durationUs;
        private final SeekPoints startSeekPoints;

        public Unseekable(long r3) {
            this(r3, 0);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return this.durationUs;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public SeekPoints getSeekPoints(long r3) {
            return this.startSeekPoints;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return false;
        }

        public Unseekable(long r3, long r5) {
            this.durationUs = r3;
            if (r5 != 0) goto L5;
            SeekPoint r4 = SeekPoint.START;
        L6:
            this.startSeekPoints = new SeekPoints(r4);
            return;
        L5:
            r4 = new SeekPoint(0, r5);
            goto L6
        }
    }

    long getDurationUs();

    SeekPoints getSeekPoints(long r3);

    boolean isSeekable();
}
