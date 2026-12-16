package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CommentFrame extends Id3Frame {
    public static final String ID = "COMM";
    public final String description;
    public final String language;
    public final String text;

    public CommentFrame(String r3, String r4, String r5) {
        super("COMM");
        this.language = r3;
        this.description = r4;
        this.text = r5;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (CommentFrame.class != r5.getClass()) goto L17;
        CommentFrame r6 = (CommentFrame) r5;
        if (Objects.equals(this.description, r6.description) == false) goto L17;
        if (Objects.equals(this.language, r6.language) == false) goto L17;
        if (Objects.equals(this.text, r6.text) == false) goto L17;
        return true;
    }

    public int hashCode() {
        String r3 = this.language;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = (527 + r5) * 31;
        String r7 = this.description;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.text;
        if (r10 == null) goto L14;
        r4 = r10.hashCode();
    L14:
        return r9 + r4;
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": language=" + this.language + ", description=" + this.description + ", text=" + this.text;
    }
}
