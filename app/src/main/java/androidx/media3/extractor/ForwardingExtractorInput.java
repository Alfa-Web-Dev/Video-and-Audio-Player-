package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput input;

    public ForwardingExtractorInput(ExtractorInput r3) {
        this.input = r3;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int r3, boolean r4) throws IOException {
        return this.input.advancePeekPosition(r3, r4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.input.getLength();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.input.getPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int peek(byte[] r3, int r4, int r5) throws IOException {
        return this.input.peek(r3, r4, r5);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] r3, int r4, int r5, boolean r6) throws IOException {
        return this.input.peekFully(r3, r4, r5, r6);
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] r3, int r4, int r5) throws IOException {
        return this.input.read(r3, r4, r5);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] r3, int r4, int r5, boolean r6) throws IOException {
        return this.input.readFully(r3, r4, r5, r6);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long r3, E r4) throws Throwable {
        this.input.setRetryPosition(r3, r4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int r3) throws IOException {
        return this.input.skip(r3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean skipFully(int r3, boolean r4) throws IOException {
        return this.input.skipFully(r3, r4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int r3) throws IOException {
        this.input.advancePeekPosition(r3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] r3, int r4, int r5) throws IOException {
        this.input.peekFully(r3, r4, r5);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] r3, int r4, int r5) throws IOException {
        this.input.readFully(r3, r4, r5);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int r3) throws IOException {
        this.input.skipFully(r3);
    }
}
