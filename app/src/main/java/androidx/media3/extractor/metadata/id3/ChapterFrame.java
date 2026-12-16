package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ChapterFrame extends Id3Frame {
    public static final String ID = "CHAP";
    public final String chapterId;
    public final long endOffset;
    public final int endTimeMs;
    public final long startOffset;
    public final int startTimeMs;
    private final Id3Frame[] subFrames;

    public ChapterFrame(String r3, int r4, int r5, long r6, long r7, Id3Frame[] r9) {
        super("CHAP");
        this.chapterId = r3;
        this.startTimeMs = r4;
        this.endTimeMs = r5;
        this.startOffset = r6;
        this.endOffset = r7;
        this.subFrames = r9;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (ChapterFrame.class != r7.getClass()) goto L23;
        ChapterFrame r8 = (ChapterFrame) r7;
        if (this.startTimeMs != r8.startTimeMs) goto L23;
        if (this.endTimeMs != r8.endTimeMs) goto L23;
        if (this.startOffset != r8.startOffset) goto L23;
        if (this.endOffset != r8.endOffset) goto L23;
        if (Objects.equals(this.chapterId, r8.chapterId) == false) goto L23;
        if (Arrays.equals(this.subFrames, r8.subFrames) == false) goto L23;
        return true;
    }

    public Id3Frame getSubFrame(int r3) {
        return this.subFrames[r3];
    }

    public int getSubFrameCount() {
        return this.subFrames.length;
    }

    public int hashCode() {
        int r3 = (((((((527 + this.startTimeMs) * 31) + this.endTimeMs) * 31) + ((int) this.startOffset)) * 31) + ((int) this.endOffset)) * 31;
        String r4 = this.chapterId;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }
}
