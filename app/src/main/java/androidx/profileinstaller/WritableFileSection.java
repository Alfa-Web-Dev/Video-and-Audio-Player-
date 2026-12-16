package androidx.profileinstaller;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class WritableFileSection {
    final byte[] mContents;
    final int mExpectedInflateSize;
    final boolean mNeedsCompression;
    final FileSectionType mType;

    WritableFileSection(@NonNull FileSectionType r3, int r4, @NonNull byte[] r5, boolean r6) {
        this.mType = r3;
        this.mExpectedInflateSize = r4;
        this.mContents = r5;
        this.mNeedsCompression = r6;
    }
}
