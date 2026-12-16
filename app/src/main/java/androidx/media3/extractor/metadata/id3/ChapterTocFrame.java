package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ChapterTocFrame extends Id3Frame {
    public static final String ID = "CTOC";
    public final String[] children;
    public final String elementId;
    public final boolean isOrdered;
    public final boolean isRoot;
    private final Id3Frame[] subFrames;

    public ChapterTocFrame(String r3, boolean r4, boolean r5, String[] r6, Id3Frame[] r7) {
        super("CTOC");
        this.elementId = r3;
        this.isRoot = r4;
        this.isOrdered = r5;
        this.children = r6;
        this.subFrames = r7;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (ChapterTocFrame.class != r5.getClass()) goto L21;
        ChapterTocFrame r6 = (ChapterTocFrame) r5;
        if (this.isRoot != r6.isRoot) goto L21;
        if (this.isOrdered != r6.isOrdered) goto L21;
        if (Objects.equals(this.elementId, r6.elementId) == false) goto L21;
        if (Arrays.equals(this.children, r6.children) == false) goto L21;
        if (Arrays.equals(this.subFrames, r6.subFrames) == false) goto L21;
        return true;
    }

    public Id3Frame getSubFrame(int r3) {
        return this.subFrames[r3];
    }

    public int getSubFrameCount() {
        return this.subFrames.length;
    }

    public int hashCode() {
        int r3 = (((527 + (this.isRoot ? 1 : 0)) * 31) + (this.isOrdered ? 1 : 0)) * 31;
        String r4 = this.elementId;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }
}
