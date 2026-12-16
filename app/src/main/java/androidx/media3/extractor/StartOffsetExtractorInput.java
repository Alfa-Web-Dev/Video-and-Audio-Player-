package androidx.media3.extractor;

import androidx.annotation.RestrictTo;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StartOffsetExtractorInput extends ForwardingExtractorInput {
    private final long startOffset;

    public StartOffsetExtractorInput(ExtractorInput r3, long r4) {
        super(r3);
        if (r3.getPosition() < r4) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.d(r5);
        this.startOffset = r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return super.getLength() - this.startOffset;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return super.getPeekPosition() - this.startOffset;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return super.getPosition() - this.startOffset;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long r3, E r5) throws Throwable {
        super.setRetryPosition(r3 + this.startOffset, r5);
    }
}
